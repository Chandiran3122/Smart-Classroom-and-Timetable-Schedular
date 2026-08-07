package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIAnalyticsResponse {
    private int populationSize;
    private List<Double> fitnessTrends;
    private long hardConstraintViolationsCount;
    private long softConstraintViolationsCount;
    private List<Map<String, Object>> generationHistory;
    private double optimizationPerformanceScore;
    private double averageExecutionTimeMs;
    private double resourceEfficiencyPercentage;
}
