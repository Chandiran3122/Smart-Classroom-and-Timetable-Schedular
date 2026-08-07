package com.smartclassroom.scheduler.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

/**
 * Enterprise Unified API Response Envelope for all REST Endpoints.
 * @param <T> Payload Data Type
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private String status;        // SUCCESS, ERROR, WARN
    private String message;       // User-friendly descriptive message
    private T data;               // Result payload
    private String timestamp;     // ISO-8601 UTC timestamp
    private String requestId;     // Tracing request ID
    private List<ApiErrorDetail> errors; // Granular field errors (if any)

    public ApiResponse() {
    }

    public ApiResponse(String status, String message, T data, String timestamp, String requestId, List<ApiErrorDetail> errors) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = timestamp;
        this.requestId = requestId;
        this.errors = errors;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public List<ApiErrorDetail> getErrors() { return errors; }
    public void setErrors(List<ApiErrorDetail> errors) { this.errors = errors; }

    public static <T> ApiResponseBuilder<T> builder() {
        return new ApiResponseBuilder<T>();
    }

    public static <T> ApiResponse<T> success(T data, String message, String requestId) {
        return ApiResponse.<T>builder()
                .status("SUCCESS")
                .message(message)
                .data(data)
                .timestamp(Instant.now().toString())
                .requestId(requestId)
                .build();
    }

    public static <T> ApiResponse<T> error(String message, List<ApiErrorDetail> errors, String requestId) {
        return ApiResponse.<T>builder()
                .status("ERROR")
                .message(message)
                .timestamp(Instant.now().toString())
                .requestId(requestId)
                .errors(errors)
                .build();
    }

    public static class ApiResponseBuilder<T> {
        private String status;
        private String message;
        private T data;
        private String timestamp;
        private String requestId;
        private List<ApiErrorDetail> errors;

        public ApiResponseBuilder<T> status(String status) { this.status = status; return this; }
        public ApiResponseBuilder<T> message(String message) { this.message = message; return this; }
        public ApiResponseBuilder<T> data(T data) { this.data = data; return this; }
        public ApiResponseBuilder<T> timestamp(String timestamp) { this.timestamp = timestamp; return this; }
        public ApiResponseBuilder<T> requestId(String requestId) { this.requestId = requestId; return this; }
        public ApiResponseBuilder<T> errors(List<ApiErrorDetail> errors) { this.errors = errors; return this; }

        public ApiResponse<T> build() {
            return new ApiResponse<T>(status, message, data, timestamp, requestId, errors);
        }
    }
}
