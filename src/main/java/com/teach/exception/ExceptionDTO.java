package com.teach.exception;

import java.time.LocalDateTime;

public record ExceptionDTO(
        String message,
        LocalDateTime timestamp
) {
}