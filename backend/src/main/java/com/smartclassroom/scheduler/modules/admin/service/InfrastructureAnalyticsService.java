package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.InfrastructureAnalyticsResponse;

public interface InfrastructureAnalyticsService {
    InfrastructureAnalyticsResponse getInfrastructureAnalytics(String tenantId);
}
