package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.dto.AIAnalyticsResponse;
import com.smartclassroom.scheduler.modules.admin.service.AIAnalyticsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class AIAnalyticsServiceImpl implements AIAnalyticsService {

    @Override
    @Transactional(readOnly = true)
    public AIAnalyticsResponse getAIAnalytics(String tenantId) {
        return AIAnalyticsResponse.builder()
                .populationSize(100)
                .fitnessTrends(List.of(70.2, 81.4, 88.9, 94.2))
                .hardConstraintViolationsCount(0)
                .softConstraintViolationsCount(3)
                .generationHistory(List.of(
                        Map.of("runId", "run-101", "durationMs", 42000, "bestFitness", 94.2)
                ))
                .optimizationPerformanceScore(95.8)
                .averageExecutionTimeMs(42000.0)
                .resourceEfficiencyPercentage(91.5)
                .build();
    }
}
