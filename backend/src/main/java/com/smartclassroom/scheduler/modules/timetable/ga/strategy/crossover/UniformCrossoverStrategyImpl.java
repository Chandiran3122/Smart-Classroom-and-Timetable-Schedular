package com.smartclassroom.scheduler.modules.timetable.ga.strategy.crossover;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.CrossoverType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Primary
public class UniformCrossoverStrategyImpl implements CrossoverStrategy {

    private final RandomProvider randomProvider;

    public UniformCrossoverStrategyImpl(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public CrossoverType getType() {
        return CrossoverType.UNIFORM;
    }

    @Override
    public Chromosome crossover(Chromosome parent1, Chromosome parent2, EvolutionConfig config, SchedulingContext context) {
        if (randomProvider.nextDouble(config) > config.getCrossoverRate()) {
            return parent1.deepCopy();
        }

        List<Gene> p1Genes = parent1.getGenes();
        List<Gene> p2Genes = parent2.getGenes();
        int size = Math.min(p1Genes.size(), p2Genes.size());
        List<Gene> childGenes = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (randomProvider.nextDouble(config) < 0.5) {
                childGenes.add(p1Genes.get(i));
            } else {
                childGenes.add(p2Genes.get(i));
            }
        }

        Chromosome child = parent1.deepCopy();
        child.setGenes(childGenes);
        return child;
    }
}
