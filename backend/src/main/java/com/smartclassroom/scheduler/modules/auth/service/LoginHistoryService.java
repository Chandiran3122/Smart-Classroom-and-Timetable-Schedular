package com.smartclassroom.scheduler.modules.auth.service;

import jakarta.servlet.http.HttpServletRequest;

public interface LoginHistoryService {
    void recordLoginSuccess(String userId, String tenantId, HttpServletRequest request);
    void recordLoginFailure(String userId, String tenantId, String status, String failureReason, HttpServletRequest request);
    void recordLogout(String userId);
}
