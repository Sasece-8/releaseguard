package com.releaseguard.review.service;

import com.releaseguard.review.model.PullRequest;
import com.releaseguard.review.model.ReviewAgentType;
import com.releaseguard.review.model.ReviewPlan;
import com.releaseguard.review.model.ReviewTaskType;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewSupervisor {

    public ReviewPlan createPlan(PullRequest pr, ReviewTaskType taskType) {
        if (pr == null) {
            throw new IllegalArgumentException("Pull request cannot be null");
        }

        if (taskType == null) {
            throw new IllegalArgumentException("ReviewTaskType cannot be null");
        }

        return switch (taskType) {
            case ReviewTaskType.CHECK_TESTS ->
                new ReviewPlan(
                        pr.id(),
                        List.of(ReviewAgentType.TEST_REVIEWER),
                        "Review required test results"
                );

            case ReviewTaskType.SUMMARIZE_CHANGE ->
                new ReviewPlan(
                        pr.id(),
                        List.of(ReviewAgentType.CHANGE_SUMMARIZER),
                        "Summarize the change description"
                );

            case ReviewTaskType.FULL_REVIEW ->
                new ReviewPlan(
                        pr.id(),
                        List.of(ReviewAgentType.TEST_REVIEWER,
                                ReviewAgentType.CHANGE_SUMMARIZER),
                        "Review tests and summarize the change"
                );
        };
    }
}
