package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConstraintReportResponse {
    private int hardViolationCount;
    private int softPenaltyTotal;
    private double constraintSatisfactionPercentage;
    private List<String> violationDetails;
    private List<String> rewardDetails;
}
