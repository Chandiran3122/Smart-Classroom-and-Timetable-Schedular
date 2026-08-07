package com.smartclassroom.scheduler.modules.ai.tool;

import com.smartclassroom.scheduler.modules.admin.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * AI Tool for fetching executive analytics and KPIs by delegating to AnalyticsService.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class GetAnalyticsTool implements AITool {

    private final AnalyticsService analyticsService;

    @Override
    public String getToolName() {
        return "getAnalytics";
    }

    @Override
    public String getDescription() {
        return "Retrieve executive KPI summary and utilization metrics";
    }

    @Override
    public Object execute(String tenantId, String userId, Map<String, Object> params) {
        log.info("Tool getAnalytics executing for tenantId={}", tenantId);
        return analyticsService.getExecutiveKPIs(tenantId);
    }
}
