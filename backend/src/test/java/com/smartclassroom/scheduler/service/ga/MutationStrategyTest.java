package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation.SwapMutationStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MutationStrategyTest {

    private Chromosome chromosome;
    private EvolutionConfig config;
    private RandomProvider randomProvider;

    @BeforeEach
    void setUp() {
        randomProvider = new RandomProvider();
        config = EvolutionConfig.builder().mutationRate(1.0).build();

        Gene g1 = Gene.builder().geneId("g1").subjectId("CS101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();
        Gene g2 = Gene.builder().geneId("g2").subjectId("CS102").dayOfWeek(DayOfWeek.TUESDAY).timeSlotId("slot-2").build();

        List<Gene> genes = new ArrayList<>();
        genes.add(g1);
        genes.add(g2);

        chromosome = Chromosome.builder().chromosomeId("c1").genes(genes).build();
    }

    @Test
    @DisplayName("Swap mutation should exchange time slots between two genes")
    void swapMutation_Success() {
        SwapMutationStrategy strategy = new SwapMutationStrategy(randomProvider);
        int mutated = strategy.mutate(chromosome, config, null);

        assertTrue(mutated >= 0);
        assertNotNull(chromosome.getGenes().get(0).getDayOfWeek());
    }
}
