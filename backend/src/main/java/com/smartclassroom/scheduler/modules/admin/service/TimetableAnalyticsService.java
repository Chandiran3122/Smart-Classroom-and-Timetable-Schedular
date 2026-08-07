package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.TimetableAnalyticsResponse;

public interface TimetableAnalyticsService {
    TimetableAnalyticsResponse getTimetableAnalytics(String tenantId);
}
