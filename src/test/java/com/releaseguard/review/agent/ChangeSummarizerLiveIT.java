package com.releaseguard.review.agent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("gemini")
@EnabledIfEnvironmentVariable(
        named = "RUN_GEMINI_TESTS",
        matches = "true"
)
public class ChangeSummarizerLiveIT {

    @Autowired
    private ChangeSummarizer changeSummarizer;

    @Test
    void shouldSummarizePaymentRetryChange() {
        String summary = changeSummarizer.summarize(
                "Payment retries are limited to three attempts. " +
                        "The delay doubles after each failed attempt."
        );

        assertNotNull(summary);
        assertFalse(summary.isBlank());

        System.out.println(summary);
    }
}
