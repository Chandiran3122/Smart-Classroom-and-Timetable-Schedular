package com.smartclassroom.scheduler.modules.timetable.ga.operator.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.SelectionOperator;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class TournamentSelectionOperator implements SelectionOperator {

    private final Random random = new Random();
    private static final int TOURNAMENT_SIZE = 5;

    @Override
    public List<Chromosome> select(List<Chromosome> population, int selectCount) {
        List<Chromosome> selected = new ArrayList<>();
        for (int i = 0; i < selectCount; i++) {
            selected.add(tournamentSelect(population));
        }
        return selected;
    }

    private Chromosome tournamentSelect(List<Chromosome> population) {
        Chromosome best = null;
        for (int i = 0; i < TOURNAMENT_SIZE; i++) {
            Chromosome candidate = population.get(random.nextInt(population.size()));
            if (best == null || candidate.getFitness() > best.getFitness()) {
                best = candidate;
            }
        }
        return best;
    }
}
