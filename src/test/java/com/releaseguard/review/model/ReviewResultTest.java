package com.releaseguard.review.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ReviewResultTest {

    @Test
    void shouldRejectNonPositiveId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewResult(
                        0,
                        ReviewStatus.READY,
                        "All required tests passed"
                )
        );
    }

    @Test
    void shouldRejectNullStatus() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewResult(
                        184,
                        null,
                        "One or more required tests failed"
                )
        );
    }

    @Test
    void shouldRejectNullReason() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewResult(
                        184,
                        ReviewStatus.WAITING,
                        null
                )
        );
    }

    @Test
    void shouldRejectBlankReason() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ReviewResult(
                        184,
                        ReviewStatus.WAITING,
                        " "
                )
        );
    }
}
