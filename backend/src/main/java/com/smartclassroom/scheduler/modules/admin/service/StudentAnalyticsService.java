package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.StudentAnalyticsResponse;

public interface StudentAnalyticsService {
    StudentAnalyticsResponse getStudentAnalytics(String tenantId);
}
