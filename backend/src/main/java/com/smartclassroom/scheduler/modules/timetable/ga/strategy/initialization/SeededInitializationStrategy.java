package com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SeededInitializationStrategy implements PopulationInitializationStrategy {

    private final ConstraintAwareInitializationStrategy constraintStrategy;
    private final GaFitnessEvaluator fitnessEvaluator;

    public SeededInitializationStrategy(ConstraintAwareInitializationStrategy constraintStrategy,
                                         GaFitnessEvaluator fitnessEvaluator) {
        this.constraintStrategy = constraintStrategy;
        this.fitnessEvaluator = fitnessEvaluator;
    }

    @Override
    public InitializationType getType() {
        return InitializationType.SEEDED;
    }

    @Override
    public List<Chromosome> initialize(int populationSize, SchedulingContext context, EvolutionConfig config) {
        EvolutionConfig seededConfig = EvolutionConfig.builder()
                .populationSize(config.getPopulationSize())
                .useDeterministicMode(true)
                .randomSeed(config.getRandomSeed() != null ? config.getRandomSeed() : 42L)
                .build();

        List<Chromosome> population = constraintStrategy.initialize(populationSize, context, seededConfig);
        for (Chromosome c : population) {
            fitnessEvaluator.evaluate(c, context);
        }
        return population;
    }
}
