package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception used for request validation failures.
 */
public class ValidationException extends BaseException {
    public ValidationException(String message) {
        super(message, HttpStatus.BAD_REQUEST, ErrorCode.VALIDATION_FAILED.name());
    }
}
