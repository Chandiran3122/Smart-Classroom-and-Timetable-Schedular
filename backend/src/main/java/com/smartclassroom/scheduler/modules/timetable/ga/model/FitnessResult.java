package com.smartclassroom.scheduler.modules.timetable.ga.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FitnessResult {
    private String chromosomeId;
    private double fitnessScore;
    private int hardPenaltyScore;
    private int softPenaltyScore;
    private int rewardScore;
    private int hardViolationCount;
    private boolean isFeasible;
    private List<String> violationDetails;
}
