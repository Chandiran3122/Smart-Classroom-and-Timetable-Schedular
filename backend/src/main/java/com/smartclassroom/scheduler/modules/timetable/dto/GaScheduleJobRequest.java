package com.smartclassroom.scheduler.modules.timetable.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GaScheduleJobRequest {

    private String timetableId;
    @Builder.Default
    private Integer populationSize = 100;
    @Builder.Default
    private Integer maxGenerations = 300;
    @Builder.Default
    private Double crossoverRate = 0.80;
    @Builder.Default
    private Double mutationRate = 0.10;
    @Builder.Default
    private Integer eliteCount = 5;
}
