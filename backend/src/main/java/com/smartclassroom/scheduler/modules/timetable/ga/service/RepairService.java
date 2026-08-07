package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.RepairStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.RepairType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface RepairService {

    int repairPopulation(List<Chromosome> population, RepairType type, EvolutionConfig config, SchedulingContext context);

    RepairStatistics getLastRepairStatistics();
}
