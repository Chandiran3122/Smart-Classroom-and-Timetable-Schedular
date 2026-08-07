package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.AttendanceAnalyticsResponse;

public interface AttendanceAnalyticsService {
    AttendanceAnalyticsResponse getAttendanceAnalytics(String tenantId);
}
