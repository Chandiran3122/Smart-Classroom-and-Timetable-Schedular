package com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.SelectionType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Primary
public class TournamentSelectionStrategy implements SelectionStrategy {

    private final RandomProvider randomProvider;

    public TournamentSelectionStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public SelectionType getType() {
        return SelectionType.TOURNAMENT;
    }

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount, EvolutionConfig config) {
        List<Chromosome> selected = new ArrayList<>();
        int tournamentSize = config != null ? config.getTournamentSize() : 5;
        boolean replacement = config == null || config.isTournamentReplacement();
        double winnerProb = config != null ? config.getTournamentWinnerProbability() : 0.85;

        List<Chromosome> pool = replacement ? population : new ArrayList<>(population);

        for (int i = 0; i < selectCount; i++) {
            if (pool.isEmpty()) break;
            Chromosome winner = tournamentSelect(pool, tournamentSize, winnerProb, config);
            selected.add(winner);
            if (!replacement) {
                pool.remove(winner);
            }
        }
        return selected;
    }

    private Chromosome tournamentSelect(List<Chromosome> pool, int tournamentSize, double winnerProb, EvolutionConfig config) {
        List<Chromosome> tournament = new ArrayList<>();
        int k = Math.min(tournamentSize, pool.size());
        for (int i = 0; i < k; i++) {
            tournament.add(pool.get(randomProvider.nextInt(pool.size(), config)));
        }
        tournament.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));

        if (randomProvider.nextDouble(config) < winnerProb) {
            return tournament.get(0);
        } else {
            return tournament.get(randomProvider.nextInt(tournament.size(), config));
        }
    }
}
