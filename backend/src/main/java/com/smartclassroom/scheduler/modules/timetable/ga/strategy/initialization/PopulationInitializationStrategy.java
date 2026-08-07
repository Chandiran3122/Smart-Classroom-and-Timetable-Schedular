package com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface PopulationInitializationStrategy {

    InitializationType getType();

    List<Chromosome> initialize(int populationSize, SchedulingContext context, EvolutionConfig config);
}
