package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvolutionStatistics {
    private int generationNumber;
    private int elitePreservedCount;
    private SelectionStatistics selectionStats;
    private CrossoverStatistics crossoverStats;
    private MutationStatistics mutationStats;
    private RepairStatistics repairStats;
    private PopulationStatisticsResponse populationStats;
    private long totalGenerationTimeMs;
}
