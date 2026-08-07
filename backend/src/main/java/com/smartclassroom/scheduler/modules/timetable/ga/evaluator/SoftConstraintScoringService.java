package com.smartclassroom.scheduler.modules.timetable.ga.evaluator;

import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface SoftConstraintScoringService {

    int scoreSoftConstraints(Chromosome chromosome, SchedulingContext context, PenaltyConfig config, List<String> detailsOut);
}
