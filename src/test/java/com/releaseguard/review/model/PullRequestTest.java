package com.releaseguard.review.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PullRequestTest {

    @Test
    void shouldRejectNonPositiveId() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PullRequest(
                        0L,
                        "Update payment retries",
                        List.of(TestStatus.PASSED)
                )
        );

    }

    @Test
    void shouldRejectNullTitle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PullRequest(
                        184L,
                        null,
                        List.of(TestStatus.PASSED)
                )
        );
    }

    @Test
    void shouldRejectBlankTitle() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PullRequest(
                        184L,
                        "  ",
                        List.of(TestStatus.PASSED)
                )
        );
    }

    @Test
    void shouldRejectNullRequiredTests() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PullRequest(
                        184L,
                        "Update payment retries",
                        null
                )
        );
    }

    @Test
    void shouldRejectNullTestStatus() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new PullRequest(
                        184L,
                        "Update payment retries",
                        Arrays.asList(TestStatus.PASSED, null)
                )
        );
    }

    @Test
    void shouldProtectRequiredTestsFromExternalChanges() {
        //Arrange
        List<TestStatus> originalTests = new ArrayList<>();
        originalTests.add(TestStatus.PASSED);

        PullRequest pr = new PullRequest(
                184L,
                "Update payment retries",
                originalTests
        );

        originalTests.add(TestStatus.FAILED);

        assertEquals(
                List.of(TestStatus.PASSED),
                pr.requiredTests()
        );
    }

    @Test
    void shouldReturnUnmodifiableRequiredTests() {
        List<TestStatus> tests = new ArrayList<>();
        tests.add(TestStatus.PASSED);
        PullRequest pr = new PullRequest(
                184L,
                "Update payment retries",
                tests
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> pr.requiredTests().add(TestStatus.PASSED)
        );
    }
}
