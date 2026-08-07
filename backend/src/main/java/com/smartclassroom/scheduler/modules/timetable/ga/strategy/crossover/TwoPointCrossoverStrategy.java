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
public class TwoPointCrossoverStrategy implements CrossoverStrategy {

    private final RandomProvider randomProvider;

    public TwoPointCrossoverStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public CrossoverType getType() {
        return CrossoverType.TWO_POINT;
    }

    @Override
    public Chromosome crossover(Chromosome parent1, Chromosome parent2, EvolutionConfig config, SchedulingContext context) {
        if (randomProvider.nextDouble(config) > config.getCrossoverRate()) {
            return parent1.deepCopy();
        }

        List<Gene> p1Genes = parent1.getGenes();
        List<Gene> p2Genes = parent2.getGenes();
        int size = Math.min(p1Genes.size(), p2Genes.size());
        if (size <= 2) return parent1.deepCopy();

        int point1 = randomProvider.nextInt(size - 2, config);
        int point2 = point1 + 1 + randomProvider.nextInt(size - point1 - 1, config);

        List<Gene> childGenes = new ArrayList<>();
        for (int i = 0; i < point1; i++) childGenes.add(p1Genes.get(i));
        for (int i = point1; i < point2; i++) childGenes.add(p2Genes.get(i));
        for (int i = point2; i < size; i++) childGenes.add(p1Genes.get(i));

        Chromosome child = parent1.deepCopy();
        child.setGenes(childGenes);
        return child;
    }
}
