package com.releaseguard.review.service;

import com.releaseguard.review.model.PullRequest;
import com.releaseguard.review.model.ReviewResult;
import com.releaseguard.review.model.ReviewStatus;
import com.releaseguard.review.model.TestStatus;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReviewServiceTest {

    private final ReviewService reviewService = new ReviewService();

    @Test
    void shouldReturnReadyWhenAllRequiredTestsPass() {
        // Arrange
        PullRequest pullRequest = new PullRequest(
                184,
                "Update payment retries",
                List.of(TestStatus.PASSED, TestStatus.PASSED)
        );

        // Act
        ReviewResult result = reviewService.reviewPR(pullRequest);

        // Assert
        assertEquals(184L, result.prId());
        assertEquals(ReviewStatus.READY, result.status());
        assertEquals("All required tests passed", result.reason());
    }

    @Test
    void shouldReturnBlockedWhenRequiredTestFails() {
        // Arrange
        PullRequest pullRequest = new PullRequest(
                185,
                "Fixed minor bugs",
                List.of(TestStatus.PASSED, TestStatus.FAILED, TestStatus.PENDING)
        );

        // Act
        ReviewResult result = reviewService.reviewPR(pullRequest);

        // Assert
        assertEquals(ReviewStatus.BLOCKED, result.status());
        assertEquals("One or more required tests failed", result.reason());
    }

    @Test
    void shouldReturnWaitingWhenRequiredTestsArePending() {
        // Arrange
        PullRequest pullRequest = new PullRequest(
                186,
                "Added more tests",
                List.of(TestStatus.PASSED, TestStatus.PENDING)
        );

        // Act
        ReviewResult result = reviewService.reviewPR(pullRequest);

        // Assert
        assertEquals(ReviewStatus.WAITING, result.status());
        assertEquals("Required tests are still running", result.reason());
    }

    @Test
    void shouldReturnWaitingWhenNoRequiredTestsExist() {
        // Arrange
        PullRequest pullRequest = new PullRequest(
                187,
                "Add feature 2",
                List.of()
        );

        // Act
        ReviewResult result = reviewService.reviewPR(pullRequest);

        // Assert
        assertEquals(ReviewStatus.WAITING, result.status());
        assertEquals("No required test results available", result.reason());
    }

    @Test
    void shouldThrowExceptionWhenPullRequestIsNull() {
        assertThrows(IllegalArgumentException.class, () -> reviewService.reviewPR(null));
    }
}
