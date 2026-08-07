package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RandomSelectionStrategy implements SelectionStrategy {

    private final RandomProvider randomProvider;

    public RandomSelectionStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public SelectionType getType() {
        return SelectionType.RANDOM;
    }

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config) {
        List<Chromosome> selected = new ArrayList<>();
        for (int i = 0; i < selectCount; i++) {
            selected.add(population.get(randomProvider.nextInt(population.size(), config)));
        }
        return selected;
    }
}
