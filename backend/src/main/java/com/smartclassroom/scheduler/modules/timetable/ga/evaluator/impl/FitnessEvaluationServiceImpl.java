package com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.*;
import com.smartclassroom.scheduler.modules.timetable.ga.event.FitnessCalculatedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.FitnessResult;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FitnessEvaluationServiceImpl implements FitnessEvaluationService {

    private final HardConstraintScoringService hardConstraintScoringService;
    private final SoftConstraintScoringService softConstraintScoringService;
    private final RewardEngine rewardEngine;
    private final ApplicationEventPublisher eventPublisher;

    public FitnessEvaluationServiceImpl(HardConstraintScoringService hardConstraintScoringService,
                                        SoftConstraintScoringService softConstraintScoringService,
                                        RewardEngine rewardEngine,
                                        ApplicationEventPublisher eventPublisher) {
        this.hardConstraintScoringService = hardConstraintScoringService;
        this.softConstraintScoringService = softConstraintScoringService;
        this.rewardEngine = rewardEngine;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public FitnessResult evaluateChromosome(Chromosome chromosome, SchedulingContext context, PenaltyConfig penaltyConfig, RewardConfig rewardConfig) {
        List<String> violationDetails = new ArrayList<>();
        List<String> rewardDetails = new ArrayList<>();

        int hardPenalty = hardConstraintScoringService.scoreHardConstraints(chromosome, context, penaltyConfig, violationDetails);
        int softPenalty = softConstraintScoringService.scoreSoftConstraints(chromosome, context, penaltyConfig, violationDetails);
        int rewardScore = rewardEngine.calculateRewards(chromosome, context, rewardConfig, rewardDetails);

        int hardViolationsCount = violationDetails.size();
        boolean isFeasible = hardPenalty == 0;

        // Section 6: Configurable Fitness Formula
        // Fitness = 1.0 / (1.0 + HardPenalty + SoftPenalty - RewardScore)
        double netPenalty = Math.max(0, hardPenalty + softPenalty - rewardScore);
        double fitnessScore = 1.0 / (1.0 + netPenalty);

        chromosome.setHardViolations(hardViolationsCount);
        chromosome.setSoftPenalty(softPenalty);
        chromosome.setFeasible(isFeasible);
        chromosome.setFitness(fitnessScore);

        FitnessResult result = FitnessResult.builder()
                .chromosomeId(chromosome.getChromosomeId())
                .fitnessScore(fitnessScore)
                .hardPenaltyScore(hardPenalty)
                .softPenaltyScore(softPenalty)
                .rewardScore(rewardScore)
                .hardViolationCount(hardViolationsCount)
                .isFeasible(isFeasible)
                .violationDetails(violationDetails)
                .build();

        eventPublisher.publishEvent(new FitnessCalculatedEvent(this, chromosome.getChromosomeId(), result));
        return result;
    }

    @Override
    public void evaluatePopulationParallel(List<Chromosome> population, SchedulingContext context, PenaltyConfig penaltyConfig, RewardConfig rewardConfig) {
        if (population == null || population.isEmpty()) return;
        // Section 11: Parallel chromosome evaluation
        population.parallelStream().forEach(c -> evaluateChromosome(c, context, penaltyConfig, rewardConfig));
    }
}
