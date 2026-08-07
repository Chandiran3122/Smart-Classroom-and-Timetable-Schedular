package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception used for persistence constraint violations.
 */
public class ConstraintViolationException extends BaseException {
    public ConstraintViolationException(String message) {
        super(message, HttpStatus.CONFLICT, ErrorCode.CONSTRAINT_VIOLATION.name());
    }
}
