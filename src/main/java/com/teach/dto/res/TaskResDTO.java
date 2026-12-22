package com.teach.dto.res;

import com.teach.domain.TaskStatus;

public record TaskResDTO(
        Long id,
        String title,
        String description,
        TaskStatus status
) {
}