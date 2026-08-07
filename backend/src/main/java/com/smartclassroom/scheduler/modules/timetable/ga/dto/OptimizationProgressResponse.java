package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.entity.JobStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OptimizationProgressResponse {
    private String jobId;
    private String timetableId;
    private JobStatus status;
    private int currentGeneration;
    private int maxGenerations;
    private double bestFitness;
    private double avgFitness;
    private int minHardViolations;
    private int feasibleCount;
    private double diversityScore;
    private long elapsedTimeMs;
}
