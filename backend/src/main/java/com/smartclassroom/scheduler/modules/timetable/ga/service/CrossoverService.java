package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.CrossoverStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.CrossoverType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface CrossoverService {

    List<Chromosome> createOffspring(List<Chromosome> parents, int targetOffspringCount, CrossoverType type, EvolutionConfig config, SchedulingContext context);

    CrossoverStatistics getLastCrossoverStatistics();
}
