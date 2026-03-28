package com.codepred.codepred_todo.exception;

import java.time.LocalDateTime;

public record ErrorDetails(
        LocalDateTime timestamp,
        String message,
        String details,
        int errorCode
) {
}