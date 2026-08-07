package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.crossover.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CrossoverStrategyTest {

    private Chromosome p1;
    private Chromosome p2;
    private EvolutionConfig config;
    private RandomProvider randomProvider;

    @BeforeEach
    void setUp() {
        randomProvider = new RandomProvider();
        config = EvolutionConfig.builder().crossoverRate(1.0).build();

        Gene g1 = Gene.builder().geneId("g1").subjectId("CS101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").roomId("R1").build();
        Gene g2 = Gene.builder().geneId("g2").subjectId("CS102").dayOfWeek(DayOfWeek.TUESDAY).timeSlotId("slot-2").roomId("R2").build();

        Gene g3 = Gene.builder().geneId("g3").subjectId("CS101").dayOfWeek(DayOfWeek.WEDNESDAY).timeSlotId("slot-3").roomId("R3").build();
        Gene g4 = Gene.builder().geneId("g4").subjectId("CS102").dayOfWeek(DayOfWeek.THURSDAY).timeSlotId("slot-4").roomId("R4").build();

        p1 = Chromosome.builder().chromosomeId("p1").genes(List.of(g1, g2)).build();
        p2 = Chromosome.builder().chromosomeId("p2").genes(List.of(g3, g4)).build();
    }

    @Test
    @DisplayName("Single point crossover should combine parent genes")
    void singlePointCrossover_Success() {
        SinglePointCrossoverStrategy strategy = new SinglePointCrossoverStrategy(randomProvider);
        Chromosome child = strategy.crossover(p1, p2, config, null);

        assertNotNull(child);
        assertEquals(2, child.getGenes().size());
    }

    @Test
    @DisplayName("Uniform crossover should produce valid offspring")
    void uniformCrossover_Success() {
        UniformCrossoverStrategyImpl strategy = new UniformCrossoverStrategyImpl(randomProvider);
        Chromosome child = strategy.crossover(p1, p2, config, null);

        assertNotNull(child);
        assertEquals(2, child.getGenes().size());
    }
}
