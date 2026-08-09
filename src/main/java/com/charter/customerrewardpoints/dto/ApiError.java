package com.charter.customerrewardpoints.dto;

import java.time.LocalDateTime;

/**
 * Represents a standard API error response.
 */
public record ApiError(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {
}