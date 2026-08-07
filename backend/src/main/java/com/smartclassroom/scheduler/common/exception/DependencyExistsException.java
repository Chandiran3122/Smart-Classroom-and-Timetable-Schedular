package com.smartclassroom.scheduler.common.exception;

import org.springframework.http.HttpStatus;

public class DependencyExistsException extends BaseException {
    public DependencyExistsException(String message) {
        super(message, HttpStatus.CONFLICT, "DEPENDENCY_EXISTS");
    }
}
