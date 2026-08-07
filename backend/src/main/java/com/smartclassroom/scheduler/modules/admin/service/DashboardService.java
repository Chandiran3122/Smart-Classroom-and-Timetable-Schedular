package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.AdminDashboardResponse;

public interface DashboardService {
    AdminDashboardResponse getAdminDashboard(String tenantId, String userId);
}
