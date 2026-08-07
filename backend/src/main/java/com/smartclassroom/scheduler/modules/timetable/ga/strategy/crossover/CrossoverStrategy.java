package com.smartclassroom.scheduler.modules.timetable.ga.strategy.crossover;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.CrossoverType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

public interface CrossoverStrategy {

    CrossoverType getType();

    Chromosome crossover(Chromosome parent1, Chromosome parent2, EvolutionConfig config, SchedulingContext context);
}
