package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.enums.CrossoverType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrossoverStatistics {
    private CrossoverType strategy;
    private int crossoverAttempts;
    private int crossoverSuccesses;
    private long executionTimeMs;
}
