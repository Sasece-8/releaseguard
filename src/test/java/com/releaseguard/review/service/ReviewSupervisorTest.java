package com.releaseguard.review.service;

import com.releaseguard.review.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReviewSupervisorTest {
    private final ReviewSupervisor reviewSupervisor = new ReviewSupervisor();

    @Test
    void shouldSelectTestReviewerForCheckTests() {
        PullRequest pr = new PullRequest(
                184L,
                "Update payment retries",
                List.of(TestStatus.PASSED)
        );

        ReviewPlan reviewPlan = reviewSupervisor.createPlan(pr, ReviewTaskType.CHECK_TESTS);

        assertEquals(pr.id(), reviewPlan.prId());

        assertEquals(List.of(ReviewAgentType.TEST_REVIEWER), reviewPlan.selectedAgents());

        assertEquals("Review required test results", reviewPlan.reason());
    }

    @Test
    void shouldSelectChangeSummarizerForSummary() {
        PullRequest pr = new PullRequest(
                184L,
                "Update payment retries",
                List.of(TestStatus.PASSED)
        );

        ReviewPlan reviewPlan = reviewSupervisor.createPlan(pr, ReviewTaskType.SUMMARIZE_CHANGE);

        assertEquals(pr.id(), reviewPlan.prId());

        assertEquals(List.of(ReviewAgentType.CHANGE_SUMMARIZER), reviewPlan.selectedAgents());

        assertEquals("Summarize the change description", reviewPlan.reason());
    }

    @Test
    void shouldSelectBothAgentsForFullReview() {
        PullRequest pr = new PullRequest(
                184L,
                "Update payment retries",
                List.of(TestStatus.PASSED)
        );

        ReviewPlan reviewPlan = reviewSupervisor.createPlan(pr, ReviewTaskType.FULL_REVIEW);

        assertEquals(pr.id(), reviewPlan.prId());

        assertEquals(List.of(ReviewAgentType.TEST_REVIEWER, ReviewAgentType.CHANGE_SUMMARIZER),
                reviewPlan.selectedAgents());

        assertEquals("Review tests and summarize the change", reviewPlan.reason());
    }

    @Test
    void shouldRejectNullPullRequest() {
        PullRequest pr = null;

        assertThrows(
                IllegalArgumentException.class,
                () -> reviewSupervisor.createPlan(pr, ReviewTaskType.FULL_REVIEW)
        );
    }

    @Test
    void shouldRejectNullTaskType() {
        PullRequest pr = new PullRequest(
                184L,
                "Update payment retries",
                List.of(TestStatus.PASSED)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> reviewSupervisor.createPlan(pr, null)
        );
    }
}
