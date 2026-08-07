package com.smartclassroom.scheduler.modules.timetable.dto;

import com.smartclassroom.scheduler.modules.timetable.entity.JobStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GaScheduleJobResponse {

    private String id;
    private String tenantId;
    private String timetableId;
    private JobStatus jobStatus;
    private Integer populationSize;
    private Integer maxGenerations;
    private Double crossoverRate;
    private Double mutationRate;
    private Integer eliteCount;
    private Integer currentGeneration;
    private Double bestFitness;
    private Integer hardViolations;
    private Integer softPenalty;
    private Boolean isConverged;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String errorMessage;
}
