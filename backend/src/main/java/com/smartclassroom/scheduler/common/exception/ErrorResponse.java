package com.smartclassroom.scheduler.common.exception;

import java.time.Instant;

/**
 * Canonical error payload returned by the global exception handler.
 */
public class ErrorResponse {
    private final String code;
    private final String message;
    private final String timestamp;

    public ErrorResponse(String code, String message, String timestamp) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    public String getTimestamp() { return timestamp; }

    public static ErrorResponseBuilder builder() {
        return new ErrorResponseBuilder();
    }

    public static ErrorResponse of(ErrorCode code, String message) {
        return ErrorResponse.builder()
                .code(code.name())
                .message(message)
                .timestamp(Instant.now().toString())
                .build();
    }

    public static class ErrorResponseBuilder {
        private String code;
        private String message;
        private String timestamp;

        public ErrorResponseBuilder code(String code) { this.code = code; return this; }
        public ErrorResponseBuilder message(String message) { this.message = message; return this; }
        public ErrorResponseBuilder timestamp(String timestamp) { this.timestamp = timestamp; return this; }

        public ErrorResponse build() {
            return new ErrorResponse(code, message, timestamp);
        }
    }
}
