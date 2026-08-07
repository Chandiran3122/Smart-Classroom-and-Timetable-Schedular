package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StochasticUniversalSamplingStrategy implements SelectionStrategy {

    private final RandomProvider randomProvider;

    public StochasticUniversalSamplingStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public SelectionType getType() {
        return SelectionType.STOCHASTIC_UNIVERSAL_SAMPLING;
    }

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config) {
        List<Chromosome> selected = new ArrayList<>();
        double totalFitness = population.stream().mapToDouble(Chromosome::getFitness).sum();
        if (totalFitness <= 0 || selectCount <= 0) return new RandomSelectionStrategy(randomProvider).select(population, selectCount, config);

        double distance = totalFitness / selectCount;
        double start = randomProvider.nextDouble(config) * distance;

        int index = 0;
        double cumulative = population.get(0).getFitness();

        for (int i = 0; i < selectCount; i++) {
            double pointer = start + i * distance;
            while (cumulative < pointer && index < population.size() - 1) {
                index++;
                cumulative += population.get(index).getFitness();
            }
            selected.add(population.get(index));
        }
        return selected;
    }
}
