package com.releaseguard.review.model;

import java.util.HashSet;
import java.util.List;

public record ReviewPlan(long prId, List<ReviewAgentType> selectedAgents, String reason) {

    public ReviewPlan {

        if (prId <= 0) {
            throw new IllegalArgumentException("prId must be positive");
        }

        if (selectedAgents == null || selectedAgents.isEmpty()) {
            throw new IllegalArgumentException("selectedAgents must not be null or empty");
        }

        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("reason must not be null or blank");
        }

        if (selectedAgents.stream().anyMatch(agent -> agent == null)) {
            throw new IllegalArgumentException("selectedAgents must not contain null");
        }

        HashSet<ReviewAgentType> uniqueAgents = new HashSet<>(selectedAgents);
        if (uniqueAgents.size() != selectedAgents.size()) {
            throw new IllegalArgumentException("selectedAgents list must not contain duplicate agents");
        }

        selectedAgents = List.copyOf(selectedAgents);
    }
}
