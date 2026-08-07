package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RouletteWheelSelectionStrategy implements SelectionStrategy {

    private final RandomProvider randomProvider;

    public RouletteWheelSelectionStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public SelectionType getType() {
        return SelectionType.ROULETTE_WHEEL;
    }

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config) {
        List<Chromosome> selected = new ArrayList<>();
        double totalFitness = population.stream().mapToDouble(Chromosome::getFitness).sum();

        for (int i = 0; i < selectCount; i++) {
            double value = randomProvider.nextDouble(config) * totalFitness;
            double cumulative = 0.0;
            Chromosome chosen = population.get(0);
            for (Chromosome c : population) {
                cumulative += c.getFitness();
                if (cumulative >= value) {
                    chosen = c;
                    break;
                }
            }
            selected.add(chosen);
        }
        return selected;
    }
}
