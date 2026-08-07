package com.smartclassroom.scheduler.modules.timetable.ga.strategy.repair;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.RepairType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

public interface RepairStrategy {

    RepairType getType();

    int repair(Chromosome chromosome, EvolutionConfig config, SchedulingContext context);
}
