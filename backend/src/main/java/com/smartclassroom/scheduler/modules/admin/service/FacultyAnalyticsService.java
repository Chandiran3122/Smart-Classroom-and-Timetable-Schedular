package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.FacultyAnalyticsResponse;

public interface FacultyAnalyticsService {
    FacultyAnalyticsResponse getFacultyAnalytics(String tenantId);
}
