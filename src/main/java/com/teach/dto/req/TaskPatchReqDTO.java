package com.teach.dto.req;

import com.teach.domain.TaskStatus;

public record TaskPatchReqDTO(
        String title,
        String description,
        TaskStatus status
) {
}