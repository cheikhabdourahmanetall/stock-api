package com.isi.stock_api.util;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ApiResponse<T> {
    private Instant timestamp;
    private String path;
    private String message;
    private T data;

    public static <T> ApiResponse<T> of(T data, String message, String path) {
        return ApiResponse.<T>builder()
                .timestamp(Instant.now())
                .path(path)
                .message(message)
                .data(data)
                .build();
    }
}