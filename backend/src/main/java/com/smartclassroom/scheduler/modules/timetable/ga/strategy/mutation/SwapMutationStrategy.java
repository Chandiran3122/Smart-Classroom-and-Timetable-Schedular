package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.util.List;

@Component
public class SwapMutationStrategy implements MutationStrategy {

    private final RandomProvider randomProvider;

    public SwapMutationStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public MutationType getType() {
        return MutationType.SWAP;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        List<Gene> genes = chromosome.getGenes();
        if (genes.size() < 2) return 0;
        if (randomProvider.nextDouble(config) > config.getMutationRate()) return 0;

        int idx1 = randomProvider.nextInt(genes.size(), config);
        int idx2 = randomProvider.nextInt(genes.size(), config);

        Gene g1 = genes.get(idx1);
        Gene g2 = genes.get(idx2);

        DayOfWeek tempDay = g1.getDayOfWeek();
        String tempSlot = g1.getTimeSlotId();

        g1.setDayOfWeek(g2.getDayOfWeek());
        g1.setTimeSlotId(g2.getTimeSlotId());

        g2.setDayOfWeek(tempDay);
        g2.setTimeSlotId(tempSlot);

        return 1;
    }
}
