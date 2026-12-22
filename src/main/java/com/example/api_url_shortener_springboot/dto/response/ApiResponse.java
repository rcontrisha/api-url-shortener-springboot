package com.example.api_url_shortener_springboot.dto.response;

public record ApiResponse<T>(
        boolean success,
        String message,
        T results
) {
    public static <T> ApiResponse<T> success(String message, T results) {
        return new ApiResponse<>(true, message, results);
    }

    public static ApiResponse<Void> success(String message) {
        return new ApiResponse<>(true, message, null);
    }

    public static ApiResponse<Void> error(String message) {
        return new ApiResponse<>(false, message, null);
    }

    public static <T> ApiResponse<T> error(String message, T results) {
        return new ApiResponse<>(false, message, results);
    }
}