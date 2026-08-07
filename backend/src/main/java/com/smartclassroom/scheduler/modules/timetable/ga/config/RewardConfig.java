package com.smartclassroom.scheduler.modules.timetable.ga.config;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RewardConfig {
    @Builder.Default private int balancedScheduleReward = 100;
    @Builder.Default private int facultySatisfactionReward = 50;
    @Builder.Default private int studentSatisfactionReward = 50;
    @Builder.Default private int roomUtilizationReward = 50;
}
