package com.smartclassroom.scheduler.common.base;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.common.response.ResponseUtil;
import org.springframework.http.ResponseEntity;

/**
 * Base Abstract REST Controller providing helper methods for standardizing API response wrappers.
 */
public abstract class BaseController {

    protected <T> ResponseEntity<ApiResponse<T>> ok(T data, String message) {
        return ResponseUtil.success(data, message);
    }

    protected <T> ResponseEntity<ApiResponse<T>> created(T data, String message) {
        return ResponseUtil.created(data, message);
    }
}
