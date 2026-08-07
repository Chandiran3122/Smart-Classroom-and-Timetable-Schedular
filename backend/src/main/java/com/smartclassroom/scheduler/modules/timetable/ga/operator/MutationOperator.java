package com.smartclassroom.scheduler.modules.timetable.ga.operator;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

public interface MutationOperator {
    void mutate(Chromosome chromosome, double mutationRate, SchedulingContext context);
}
