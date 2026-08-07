package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
public class RankSelectionStrategy implements SelectionStrategy {

    private final RandomProvider randomProvider;

    public RankSelectionStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public SelectionType getType() {
        return SelectionType.RANK;
    }

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config) {
        List<Chromosome> sorted = new ArrayList<>(population);
        sorted.sort(Comparator.comparingDouble(Chromosome::getFitness)); // Ascending rank 1..N

        int n = sorted.size();
        int rankSum = n * (n + 1) / 2;

        List<Chromosome> selected = new ArrayList<>();
        for (int i = 0; i < selectCount; i++) {
            int value = randomProvider.nextInt(rankSum, config) + 1;
            int cumulative = 0;
            Chromosome chosen = sorted.get(0);
            for (int r = 1; r <= n; r++) {
                cumulative += r;
                if (cumulative >= value) {
                    chosen = sorted.get(r - 1);
                    break;
                }
            }
            selected.add(chosen);
        }
        return selected;
    }
}
