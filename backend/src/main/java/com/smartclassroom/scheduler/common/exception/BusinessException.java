package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception used for domain/business rule violations.
 */
public class BusinessException extends BaseException {
    public BusinessException(String message) {
        super(message, HttpStatus.BAD_REQUEST, ErrorCode.BUSINESS_RULE_VIOLATION.name());
    }
}
