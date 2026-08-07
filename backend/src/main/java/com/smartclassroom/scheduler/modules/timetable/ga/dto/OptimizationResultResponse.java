package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.enums.TerminationStrategyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OptimizationResultResponse {
    private String jobId;
    private String timetableId;
    private boolean isFeasible;
    private double finalBestFitness;
    private int totalGenerationsExecuted;
    private TerminationStrategyType terminationReason;
    private long totalDurationMs;
    private FitnessReportResponse fitnessReport;
    private ConstraintReportResponse constraintReport;
    private List<Double> generationFitnessTrend;
}
