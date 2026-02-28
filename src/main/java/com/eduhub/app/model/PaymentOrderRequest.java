package com.eduhub.app.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record PaymentOrderRequest(@NotBlank String courseId, @Min(1) int amountInr, @NotBlank String provider) {
}
