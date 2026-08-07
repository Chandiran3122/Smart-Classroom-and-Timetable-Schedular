package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception used for infrastructure or unexpected internal failures.
 */
public class InternalServerException extends BaseException {
    public InternalServerException(String message) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_SERVER_ERROR.name());
    }
}
