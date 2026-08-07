package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.GenerationResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface EvolutionService {

    GenerationResponse evolveNextGeneration(int generationNumber, List<Chromosome> currentPopulation, EvolutionConfig config, SchedulingContext context);
}
