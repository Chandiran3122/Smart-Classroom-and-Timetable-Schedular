package com.smartclassroom.scheduler.common.response;

import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * Utility helper methods for returning standardized ResponseEntity<ApiResponse<T>> wrappers.
 */
public class ResponseUtil {

    private static String getRequestId() {
        String reqId = MDC.get("X-Request-ID");
        return reqId != null ? reqId : "req-unknown";
    }

    public static <T> ResponseEntity<ApiResponse<T>> success(T data, String message) {
        return ResponseEntity.ok(ApiResponse.success(data, message, getRequestId()));
    }

    public static <T> ResponseEntity<ApiResponse<T>> created(T data, String message) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(data, message, getRequestId()));
    }

    public static <T> ResponseEntity<ApiResponse<T>> error(HttpStatus status, String message, List<ApiErrorDetail> errors) {
        return ResponseEntity.status(status)
                .body(ApiResponse.error(message, errors, getRequestId()));
    }
}
