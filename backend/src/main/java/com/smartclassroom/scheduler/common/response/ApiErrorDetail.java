package com.smartclassroom.scheduler.common.response;

/**
 * Granular Field Error Detail for validation and business rule failures.
 */
public class ApiErrorDetail {
    private String field;
    private String code;
    private String message;

    public ApiErrorDetail() {
    }

    public ApiErrorDetail(String field, String code, String message) {
        this.field = field;
        this.code = code;
        this.message = message;
    }

    public String getField() { return field; }
    public void setField(String field) { this.field = field; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public static ApiErrorDetailBuilder builder() {
        return new ApiErrorDetailBuilder();
    }

    public static class ApiErrorDetailBuilder {
        private String field;
        private String code;
        private String message;

        public ApiErrorDetailBuilder field(String field) { this.field = field; return this; }
        public ApiErrorDetailBuilder code(String code) { this.code = code; return this; }
        public ApiErrorDetailBuilder message(String message) { this.message = message; return this; }

        public ApiErrorDetail build() {
            return new ApiErrorDetail(field, code, message);
        }
    }
}
