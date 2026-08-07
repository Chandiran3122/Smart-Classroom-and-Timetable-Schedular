package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.AnalyticsSummaryResponse;
import com.smartclassroom.scheduler.modules.admin.dto.KPIResponse;

public interface AnalyticsService {
    AnalyticsSummaryResponse getAnalyticsSummary(String tenantId);
    KPIResponse getExecutiveKPIs(String tenantId);
}
