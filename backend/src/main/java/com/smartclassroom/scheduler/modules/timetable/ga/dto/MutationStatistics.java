package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MutationStatistics {
    private MutationType strategy;
    private int mutationAttempts;
    private int genesMutatedCount;
    private double effectiveMutationRate;
    private long executionTimeMs;
}
