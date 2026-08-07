package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FitnessReportResponse {
    private String chromosomeId;
    private double overallFitnessScore;
    private int hardPenaltyScore;
    private int softPenaltyScore;
    private int rewardScore;
    private boolean isFeasible;
}
