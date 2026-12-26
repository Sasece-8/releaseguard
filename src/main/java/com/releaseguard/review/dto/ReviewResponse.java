package com.releaseguard.review.dto;

import com.releaseguard.review.model.ReviewStatus;

public record ReviewResponse(long prId, ReviewStatus status, String reason) {
}
