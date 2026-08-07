package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PopulationStatisticsResponse {
    private int populationSize;
    private double bestFitness;
    private double avgFitness;
    private double worstFitness;
    private int minHardViolations;
    private int avgHardViolations;
    private int minSoftPenalty;
    private int avgSoftPenalty;
    private int feasibleCount;
    private double diversityScore; // Diversity metric 0.0 to 1.0
}
