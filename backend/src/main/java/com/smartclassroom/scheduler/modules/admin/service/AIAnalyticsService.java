package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.AIAnalyticsResponse;

public interface AIAnalyticsService {
    AIAnalyticsResponse getAIAnalytics(String tenantId);
}
