package com.teach.dto.req;

import jakarta.validation.constraints.NotBlank;

public record RegisterReqDTO(
        @NotBlank(message = "Username is required")
        String username,

        @NotBlank(message = "Password is required")
        String password
) {
}