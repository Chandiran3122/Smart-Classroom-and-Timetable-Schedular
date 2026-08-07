package com.smartclassroom.scheduler.modules.timetable.ga.operator.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.CrossoverOperator;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class UniformCrossoverOperator implements CrossoverOperator {

    private final Random random = new Random();

    @Override
    public Chromosome crossover(Chromosome parent1, Chromosome parent2, double crossoverRate) {
        if (random.nextDouble() > crossoverRate) {
            return parent1.deepCopy();
        }

        Chromosome child = parent1.deepCopy();
        List<Gene> childGenes = new ArrayList<>();
        List<Gene> p1Genes = parent1.getGenes();
        List<Gene> p2Genes = parent2.getGenes();

        int size = Math.min(p1Genes.size(), p2Genes.size());
        for (int i = 0; i < size; i++) {
            if (random.nextBoolean()) {
                childGenes.add(p1Genes.get(i));
            } else {
                childGenes.add(p2Genes.get(i));
            }
        }
        child.setGenes(childGenes);
        return child;
    }
}
