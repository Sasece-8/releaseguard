package com.releaseguard.review.dto;

import com.releaseguard.review.model.TestStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record ReviewRequest(@Positive long id,
                            @NotBlank String title,
                            @NotNull List<@NotNull TestStatus> requiredTests) {


}
