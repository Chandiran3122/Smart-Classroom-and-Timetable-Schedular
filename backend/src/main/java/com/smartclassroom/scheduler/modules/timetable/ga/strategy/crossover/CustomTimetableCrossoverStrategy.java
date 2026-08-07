package com.smartclassroom.scheduler.modules.timetable.ga.strategy.crossover;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.CrossoverType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CustomTimetableCrossoverStrategy implements CrossoverStrategy {

    private final RandomProvider randomProvider;

    public CustomTimetableCrossoverStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public CrossoverType getType() {
        return CrossoverType.CUSTOM_TIMETABLE;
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
            Gene g1 = p1Genes.get(i);
            Gene g2 = p2Genes.get(i);

            if (g1.isLabSession()) {
                childGenes.add(g1); // Keep lab block assignments intact from parent 1
            } else {
                childGenes.add(randomProvider.nextDouble(config) < 0.5 ? g1 : g2);
            }
        }

        Chromosome child = parent1.deepCopy();
        child.setGenes(childGenes);
        return child;
    }
}
