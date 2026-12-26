package com.releaseguard.review.model;

public record ReviewResult(long prId, ReviewStatus status, String reason) {

    public ReviewResult {
        if (prId <= 0) {
            throw new IllegalArgumentException("Pull request ID must be greater than zero");
        }

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Reason cannot be null or empty");
        }

        if (status == null) {
            throw new IllegalArgumentException("status cannot be null");
        }
    }
}
