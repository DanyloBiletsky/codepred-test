package com.codepred.codepred_todo.dto;

import com.codepred.codepred_todo.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TaskRequest(
        @NotBlank(message = "Title cannot be empty")
        String title,

        String description,

        @NotNull(message = "Status is required")
        TaskStatus status
) {
}