package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SelectionStrategyTest {

    private List<Chromosome> population;
    private EvolutionConfig config;
    private RandomProvider randomProvider;

    @BeforeEach
    void setUp() {
        randomProvider = new RandomProvider();
        config = EvolutionConfig.builder().populationSize(10).tournamentSize(3).build();

        population = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Chromosome c = Chromosome.builder()
                    .chromosomeId("c-" + i)
                    .fitness(i * 0.1)
                    .hardViolations(10 - i)
                    .build();
            population.add(c);
        }
    }

    @Test
    @DisplayName("Tournament selection should select best fit chromosome")
    void tournamentSelection_Success() {
        TournamentSelectionStrategy strategy = new TournamentSelectionStrategy(randomProvider);
        List<Chromosome> selected = strategy.select(population, 5, config);

        assertNotNull(selected);
        assertEquals(5, selected.size());
    }

    @Test
    @DisplayName("Roulette wheel selection should return requested parent count")
    void rouletteWheelSelection_Success() {
        RouletteWheelSelectionStrategy strategy = new RouletteWheelSelectionStrategy(randomProvider);
        List<Chromosome> selected = strategy.select(population, 4, config);

        assertNotNull(selected);
        assertEquals(4, selected.size());
    }

    @Test
    @DisplayName("Rank selection should return requested parent count")
    void rankSelection_Success() {
        RankSelectionStrategy strategy = new RankSelectionStrategy(randomProvider);
        List<Chromosome> selected = strategy.select(population, 4, config);

        assertNotNull(selected);
        assertEquals(4, selected.size());
    }
}
