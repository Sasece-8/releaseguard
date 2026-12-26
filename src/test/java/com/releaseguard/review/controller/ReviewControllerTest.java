package com.releaseguard.review.controller;

import com.releaseguard.review.model.PullRequest;
import com.releaseguard.review.model.ReviewResult;
import com.releaseguard.review.model.ReviewStatus;
import com.releaseguard.review.model.TestStatus;
import com.releaseguard.review.service.ReviewService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReviewController.class)
class ReviewControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReviewService reviewService;

    @Test
    void shouldReturnBlockedReview() throws Exception {
        when(reviewService.reviewPR(any(PullRequest.class)))
                .thenReturn(new ReviewResult(
                        184L,
                        ReviewStatus.BLOCKED,
                        "One or more required tests failed"
                ));

        String requestBody = """
        {
          "id": 184,
          "title": "Update payment retries",
          "requiredTests": ["PASSED", "FAILED"]
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prId").value(184))
                .andExpect(jsonPath("$.status").value("BLOCKED"))
                .andExpect(jsonPath("$.reason").value("One or more required tests failed"));

        verify(reviewService).reviewPR(
                new PullRequest(
                        184L,
                        "Update payment retries",
                        List.of(TestStatus.PASSED, TestStatus.FAILED)
                )
        );
    }

    @Test
    void shouldReturnBadRequestWhenIdIsInvalid() throws Exception {

        String requestBody = """
        {
           "id": -1,
           "title": "Update payment retries",
           "requiredTests": ["PASSED"]
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);
    }

    @Test
    void shouldReturnBadRequestWhenTitleIsBlank() throws Exception {

        String requestBody = """
        {
            "id": 188,
            "title": "  ",
            "requiredTests": ["PASSED"]
        }
        """;
        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);

    }

    @Test
    void shouldReturnBadRequestWhenRequiredTestsAreNull() throws Exception {
        String requestBody = """
        {
            "id": 188,
            "title": "Update payment retries",
            "requiredTests": null
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);
    }

    @Test
    void shouldReturnBadRequestWhenTestStatusIsNull() throws Exception {
        String requestBody = """
        {
            "id": 188,
            "title": "Update payment retries",
            "requiredTests": ["PASSED", null]    
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);

    }

    @Test
    void shouldReturnBadRequestWhenTestStatusIsInvalid() throws Exception {
        String requestBody = """
        {
            "id": 188,
            "title": "Update payment retries",
            "requiredTests": ["UNKNOWN"]
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);

    }

    @Test
    void shouldReturnBadRequestWhenRequiredTestsAreMissing() throws Exception {
        String requestBody = """
        {
            "id": 188,
            "title": "Update payment retries"
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);
    }

    @Test
    void shouldReturnBadRequestWhenRequestBodyIsMissing() throws Exception {

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);
    }

    @Test
    void shouldReturnBadRequestWhenJsonIsMalformed() throws Exception {
        String requestBody = """
        {
            "id": 188,
            "title":
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(reviewService);
    }

    @Test
    void shouldReturnReadyReview() throws Exception {

        when(reviewService.reviewPR(any(PullRequest.class)))
                .thenReturn(new ReviewResult(
                        194L,
                        ReviewStatus.READY,
                        "All required tests passed"
                ));

        String requestBody = """
        {
            "id": 194,
            "title": "Add pagination",
            "requiredTests": ["PASSED", "PASSED"]
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prId").value(194))
                .andExpect(jsonPath("$.status").value("READY"))
                .andExpect(jsonPath("$.reason").value("All required tests passed"));
    }


    @Test
    void shouldReturnWaitingReview() throws Exception {

        when(reviewService.reviewPR(any(PullRequest.class)))
                .thenReturn(new ReviewResult(
                        195L,
                        ReviewStatus.WAITING,
                        "Required tests are still running"
                ));

        String requestBody = """
        {
            "id": 195,
            "title": "Update payment retries",
            "requiredTests": ["PASSED", "PENDING"]
        }
        """;

        mockMvc.perform(post("/api/v1/reviews")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prId").value(195))
                .andExpect(jsonPath("$.status").value("WAITING"))
                .andExpect(jsonPath("$.reason").value("Required tests are still running"));
    }

}
