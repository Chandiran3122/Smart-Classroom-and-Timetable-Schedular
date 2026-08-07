package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.PopulationStatisticsResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface PopulationService {

    List<Chromosome> initializePopulation(int populationSize, InitializationType type, SchedulingContext context, EvolutionConfig config);

    List<Chromosome> removeDuplicates(List<Chromosome> population);

    List<Chromosome> resizePopulation(List<Chromosome> population, int targetSize);

    double calculateDiversityScore(List<Chromosome> population);

    PopulationStatisticsResponse calculateStatistics(List<Chromosome> population);
}
