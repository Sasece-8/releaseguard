package com.releaseguard.review.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReviewPlanTest {

    @Test
    void shouldRejectNonPositiveId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        0,
                        List.of(ReviewAgentType.TEST_REVIEWER),
                        "Review required test results"
                )
        );
    }

    @Test
    void shouldRejectNullAgents() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        184,
                        null,
                        "Review required test results"
                )
        );
    }

    @Test
    void shouldRejectEmptyAgents() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        184,
                        List.of(),
                        "Review required test results"
                )
        );
    }

    @Test
    void shouldRejectNullAgent() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        184,
                        Arrays.asList(ReviewAgentType.TEST_REVIEWER, null),
                        "Review required test results"
                )
        );
    }

    @Test
    void shouldRejectDuplicateAgents() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        184,
                        List.of(ReviewAgentType.TEST_REVIEWER, ReviewAgentType.TEST_REVIEWER),
                        "Review required test results"
                )
        );
    }

    @Test
    void shouldRejectNullReason() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        184,
                        List.of(ReviewAgentType.TEST_REVIEWER),
                        null
                )
        );
    }

    @Test
    void shouldRejectBlankReason() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewPlan(
                        184,
                        List.of(ReviewAgentType.TEST_REVIEWER),
                        " "
                )
        );
    }

    @Test
    void shouldProtectSelectedAgentsFromExternalChanges() {
        List<ReviewAgentType> originalSelectedAgents = new ArrayList<>();
        originalSelectedAgents.add(ReviewAgentType.TEST_REVIEWER);

        ReviewPlan reviewPlan = new ReviewPlan(
                184,
                originalSelectedAgents,
                "Review required test results"
        );

        originalSelectedAgents.add(ReviewAgentType.CHANGE_SUMMARIZER);

        assertEquals(
                List.of(ReviewAgentType.TEST_REVIEWER),
                reviewPlan.selectedAgents()
        );
    }

    @Test
    void shouldReturnUnmodifiableSelectedAgentsFromExternalChanges() {
        List<ReviewAgentType> agents = new ArrayList<>();
        agents.add(ReviewAgentType.TEST_REVIEWER);
        ReviewPlan reviewPlan = new ReviewPlan(
                184,
                agents,
                "Review required test results"
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> reviewPlan.selectedAgents().add(ReviewAgentType.DEPENDENCY_REVIEWER)
        );
    }
}
