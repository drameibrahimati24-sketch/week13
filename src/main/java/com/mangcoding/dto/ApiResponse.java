package com.mangcoding.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Generic API response wrapper for consistent response structure.
 *
 * @param <T> the type of the data payload
 */
public class ApiResponse<T> {

    public boolean success;
    public String message;
    public T data;
    public LocalDateTime timestamp;
    public Map<String, List<String>> errors;

    private ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    // ── Factory methods ────────────────────────────────────────────────────

    public static <T> ApiResponse<T> success(T data, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.success = true;
        response.message = message;
        response.data = data;
        return response;
    }

    public static <T> ApiResponse<T> success(T data) {
        return success(data, "Operation successful");
    }

    public static <T> ApiResponse<T> error(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.success = false;
        response.message = message;
        return response;
    }

    public static <T> ApiResponse<T> error(String message, Map<String, List<String>> errors) {
        ApiResponse<T> response = new ApiResponse<>();
        response.success = false;
        response.message = message;
        response.errors = errors;
        return response;
    }
}
