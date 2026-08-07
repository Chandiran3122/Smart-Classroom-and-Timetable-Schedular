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
public class BalancedInitializationStrategy implements PopulationInitializationStrategy {

    private final ConstraintAwareInitializationStrategy constraintStrategy;
    private final RandomInitializationStrategy randomStrategy;
    private final GaFitnessEvaluator fitnessEvaluator;

    public BalancedInitializationStrategy(ConstraintAwareInitializationStrategy constraintStrategy,
                                          RandomInitializationStrategy randomStrategy,
                                          GaFitnessEvaluator fitnessEvaluator) {
        this.constraintStrategy = constraintStrategy;
        this.randomStrategy = randomStrategy;
        this.fitnessEvaluator = fitnessEvaluator;
    }

    @Override
    public InitializationType getType() {
        return InitializationType.BALANCED;
    }

    @Override
    public List<Chromosome> initialize(int populationSize, SchedulingContext context, EvolutionConfig config) {
        // Balanced: 50% Constraint-Aware, 50% Random
        int half = populationSize / 2;
        int rest = populationSize - half;

        List<Chromosome> population = new ArrayList<>();
        population.addAll(constraintStrategy.initialize(half, context, config));
        population.addAll(randomStrategy.initialize(rest, context, config));

        for (Chromosome c : population) {
            fitnessEvaluator.evaluate(c, context);
        }
        return population;
    }
}
