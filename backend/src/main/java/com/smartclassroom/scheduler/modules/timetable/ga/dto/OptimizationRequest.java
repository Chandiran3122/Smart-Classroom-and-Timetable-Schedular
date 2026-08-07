package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OptimizationRequest {
    private String timetableId;
    private EvolutionConfig evolutionConfig;
    private PenaltyConfig penaltyConfig;
    private RewardConfig rewardConfig;
    @Builder.Default private double targetFitness = 0.99;
    @Builder.Default private int maxIdleGenerations = 50;
    @Builder.Default private long timeLimitSeconds = 300;
}
