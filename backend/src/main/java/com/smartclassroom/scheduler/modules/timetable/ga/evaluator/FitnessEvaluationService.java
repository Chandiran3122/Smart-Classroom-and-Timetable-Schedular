package com.smartclassroom.scheduler.modules.timetable.ga.evaluator;

import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.FitnessResult;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;

import java.util.List;

public interface FitnessEvaluationService {

    FitnessResult evaluateChromosome(Chromosome chromosome, SchedulingContext context, PenaltyConfig penaltyConfig, RewardConfig rewardConfig);

    void evaluatePopulationParallel(List<Chromosome> population, SchedulingContext context, PenaltyConfig penaltyConfig, RewardConfig rewardConfig);
}
