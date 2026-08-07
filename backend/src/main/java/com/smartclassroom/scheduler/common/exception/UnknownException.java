package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Fallback exception for unclassified runtime failures.
 */
public class UnknownException extends BaseException {
    public UnknownException(String message, Throwable cause) {
        super(message, cause, HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.UNKNOWN_ERROR.name());
    }
}
