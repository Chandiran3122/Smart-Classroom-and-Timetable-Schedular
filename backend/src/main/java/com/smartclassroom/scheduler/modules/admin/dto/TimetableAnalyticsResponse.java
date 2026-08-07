package com.smartclassroom.scheduler.modules.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimetableAnalyticsResponse {
    private long generatedTimetablesCount;
    private double averageOptimizationScore;
    private long conflictCount;
    private double conflictResolutionRatePercentage;
    private double averageGenerationDurationSeconds;
    private long regenerationCount;
    private double scheduleStabilityIndex;
}
