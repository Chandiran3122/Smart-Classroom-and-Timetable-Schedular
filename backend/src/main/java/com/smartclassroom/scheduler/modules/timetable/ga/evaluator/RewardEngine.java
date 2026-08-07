package com.smartclassroom.scheduler.modules.timetable.ga.evaluator;

import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface RewardEngine {

    int calculateRewards(Chromosome chromosome, SchedulingContext context, RewardConfig config, List<String> detailsOut);
}
