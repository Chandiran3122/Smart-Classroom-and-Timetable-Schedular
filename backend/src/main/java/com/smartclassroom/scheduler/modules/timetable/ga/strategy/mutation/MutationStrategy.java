package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

public interface MutationStrategy {

    MutationType getType();

    int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context);
}
