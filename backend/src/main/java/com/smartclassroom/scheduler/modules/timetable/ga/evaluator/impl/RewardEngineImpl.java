package com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.RewardEngine;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RewardEngineImpl implements RewardEngine {

    @Override
    public int calculateRewards(Chromosome chromosome, SchedulingContext context, RewardConfig config, List<String> detailsOut) {
        if (config == null) config = new RewardConfig();
        int rewardTotal = 0;

        if (chromosome.getHardViolations() == 0) {
            rewardTotal += config.getBalancedScheduleReward();
            if (detailsOut != null) detailsOut.add("REWARD: Zero hard constraint violations bonus +" + config.getBalancedScheduleReward());
        }

        if (chromosome.getSoftPenalty() == 0) {
            rewardTotal += config.getFacultySatisfactionReward();
            if (detailsOut != null) detailsOut.add("REWARD: Zero soft constraint penalty bonus +" + config.getFacultySatisfactionReward());
        }

        return rewardTotal;
    }
}
