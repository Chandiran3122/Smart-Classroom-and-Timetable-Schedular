package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenerationResponse {
    private int generationNumber;
    private Chromosome bestChromosome;
    private EvolutionStatistics statistics;
    private List<Chromosome> population;
}
