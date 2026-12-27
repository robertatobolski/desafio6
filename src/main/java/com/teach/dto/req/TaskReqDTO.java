package com.teach.dto.req;

import jakarta.validation.constraints.NotBlank;

public record TaskReqDTO(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Description is required")
        String description
) {
}