package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.AdminDashboardStatsDto;
import com.smartclassroom.scheduler.modules.admin.dto.SystemHealthDto;

public interface AdminDashboardService {
    AdminDashboardStatsDto getDashboardStats(String tenantId);
    SystemHealthDto getSystemHealth();
}
