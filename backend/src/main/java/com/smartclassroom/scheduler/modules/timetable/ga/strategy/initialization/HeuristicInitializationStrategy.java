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
public class HeuristicInitializationStrategy implements PopulationInitializationStrategy {

    private final ConstraintAwareInitializationStrategy constraintStrategy;
    private final RandomInitializationStrategy randomStrategy;
    private final GaFitnessEvaluator fitnessEvaluator;

    public HeuristicInitializationStrategy(ConstraintAwareInitializationStrategy constraintStrategy,
                                            RandomInitializationStrategy randomStrategy,
                                            GaFitnessEvaluator fitnessEvaluator) {
        this.constraintStrategy = constraintStrategy;
        this.randomStrategy = randomStrategy;
        this.fitnessEvaluator = fitnessEvaluator;
    }

    @Override
    public InitializationType getType() {
        return InitializationType.HEURISTIC;
    }

    @Override
    public List<Chromosome> initialize(int populationSize, SchedulingContext context, EvolutionConfig config) {
        // Heuristic: 80% Constraint-Aware, 20% Random for population diversity
        int constraintCount = (int) Math.round(populationSize * 0.80);
        int randomCount = populationSize - constraintCount;

        List<Chromosome> population = new ArrayList<>();
        population.addAll(constraintStrategy.initialize(constraintCount, context, config));
        population.addAll(randomStrategy.initialize(randomCount, context, config));

        for (Chromosome c : population) {
            fitnessEvaluator.evaluate(c, context);
        }
        return population;
    }
}
