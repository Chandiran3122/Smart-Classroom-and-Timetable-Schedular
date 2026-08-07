package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
public class EliteSelectionStrategy implements SelectionStrategy {

    @Override
    public SelectionType getType() {
        return SelectionType.ELITE;
    }

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config) {
        List<Chromosome> sorted = new ArrayList<>(population);
        sorted.sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());

        List<Chromosome> selected = new ArrayList<>();
        for (int i = 0; i < selectCount; i++) {
            selected.add(sorted.get(i % sorted.size()));
        }
        return selected;
    }
}
