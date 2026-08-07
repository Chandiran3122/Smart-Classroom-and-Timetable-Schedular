package com.smartclassroom.scheduler.common.exception;

import com.smartclassroom.scheduler.common.response.ApiErrorDetail;
import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.common.response.ResponseUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiResponse<Object>> handleBaseException(BaseException ex) {
        log.warn("Domain Exception [{}]: {}", ex.getErrorCode(), ex.getMessage());
        return ResponseUtil.error(ex.getStatus(), ex.getMessage(), null);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(ValidationException ex) {
        log.warn("Validation error: {}", ex.getMessage());
        return ResponseUtil.error(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        List<ApiErrorDetail> errors = ex.getBindingResult().getAllErrors().stream()
                .map(error -> {
                    String fieldName = error instanceof FieldError ? ((FieldError) error).getField() : error.getObjectName();
                    return ApiErrorDetail.builder()
                            .field(fieldName)
                            .code(error.getCode())
                            .message(error.getDefaultMessage())
                            .build();
                })
                .collect(Collectors.toList());

        log.warn("Validation Error: {} fields failed validation", errors.size());
        return ResponseUtil.error(HttpStatus.BAD_REQUEST, "Validation failed for request payload", errors);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDenied(AccessDeniedException ex) {
        log.warn("Access denied: {}", ex.getMessage());
        return ResponseUtil.error(HttpStatus.FORBIDDEN, "You do not have sufficient privileges to perform this action", null);
    }

    @ExceptionHandler(AuthenticationCredentialsNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleAuthenticationCredentialsNotFound(AuthenticationCredentialsNotFoundException ex) {
        log.warn("Authentication credentials missing: {}", ex.getMessage());
        return ResponseUtil.error(HttpStatus.UNAUTHORIZED, "Authentication is required to access this resource", null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception ex) {
        log.error("Internal System Error: ", ex);
        return ResponseUtil.error(HttpStatus.INTERNAL_SERVER_ERROR, "An internal server error occurred", null);
    }
}
