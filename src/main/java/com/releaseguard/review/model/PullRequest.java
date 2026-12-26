package com.releaseguard.review.model;

import java.util.List;

public record PullRequest(long id, String title, List<TestStatus> requiredTests) {

    public PullRequest {
        if (id <= 0) {
            throw new IllegalArgumentException("Pull request ID must be greater than zero");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Pull request title cannot be null or blank");
        }

        if (requiredTests == null) {
            throw new IllegalArgumentException("Required tests cannot be null");
        }

        if (requiredTests.stream().anyMatch(status -> status == null)) {
            throw new IllegalArgumentException("Test status cannot be null");
        }

        requiredTests = List.copyOf(requiredTests);
    }
}
