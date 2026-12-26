package com.releaseguard.review.service;

import com.releaseguard.review.model.PullRequest;
import com.releaseguard.review.model.ReviewResult;
import com.releaseguard.review.model.ReviewStatus;
import com.releaseguard.review.model.TestStatus;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

    public ReviewResult reviewPR(PullRequest pr) {
        if(pr == null) {
            throw new IllegalArgumentException("pr cannot be null");
        }

        if(pr.requiredTests().isEmpty()) {
            return new ReviewResult(
                    pr.id(),
                    ReviewStatus.WAITING,
                    "No required test results available"
            );
        }

        if(pr.requiredTests().stream().anyMatch(status -> status == TestStatus.FAILED)) {
            return new ReviewResult(
                    pr.id(),
                    ReviewStatus.BLOCKED,
                    "One or more required tests failed"
            );
        }

        if(pr.requiredTests().stream().anyMatch(status -> status == TestStatus.PENDING)) {
            return new ReviewResult(
                    pr.id(),
                    ReviewStatus.WAITING,
                    "Required tests are still running"
            );
        }

        return new ReviewResult(
                pr.id(),
                ReviewStatus.READY,
                "All required tests passed"
        );

    }
}
