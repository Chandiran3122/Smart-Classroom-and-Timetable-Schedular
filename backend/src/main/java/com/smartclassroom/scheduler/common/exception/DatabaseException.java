package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception used for persistence layer failures.
 */
public class DatabaseException extends BaseException {
    public DatabaseException(String message, Throwable cause) {
        super(message, cause, HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.DATABASE_ERROR.name());
    }
}
