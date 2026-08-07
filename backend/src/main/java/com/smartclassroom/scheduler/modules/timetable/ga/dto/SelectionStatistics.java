package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SelectionStatistics {
    private SelectionType strategy;
    private int parentsSelectedCount;
    private double avgSelectedFitness;
    private long executionTimeMs;
}
