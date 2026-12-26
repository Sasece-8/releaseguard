package com.releaseguard.review.controller;

import com.releaseguard.review.dto.ReviewRequest;
import com.releaseguard.review.dto.ReviewResponse;
import com.releaseguard.review.model.PullRequest;
import com.releaseguard.review.model.ReviewResult;
import com.releaseguard.review.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {
    private final ReviewService reviewService;
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> reviewPR(@Valid @RequestBody ReviewRequest request) {
        PullRequest pullRequest = new PullRequest(
                request.id(),
                request.title(),
                request.requiredTests()
        );
        ReviewResult result = reviewService.reviewPR(pullRequest);

        ReviewResponse response = new ReviewResponse(
                result.prId(),
                result.status(),
                result.reason()
        );
        return ResponseEntity.ok(response);
    }
}
