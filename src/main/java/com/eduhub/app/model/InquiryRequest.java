package com.eduhub.app.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record InquiryRequest(
        @NotBlank String studentName,
        @NotBlank String classSegment,
        @NotBlank String course,
        @Email @NotBlank String email) {
}
