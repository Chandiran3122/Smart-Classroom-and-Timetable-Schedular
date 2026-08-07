package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.MutationType;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TimeSlotMutationStrategy implements MutationStrategy {

    private final RandomProvider randomProvider;

    public TimeSlotMutationStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public MutationType getType() {
        return MutationType.TIME_SLOT;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        int mutatedCount = 0;
        for (Gene gene : chromosome.getGenes()) {
            if (randomProvider.nextDouble(config) < config.getMutationRate()) {
                List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(gene.getDayOfWeek());
                if (slots != null && !slots.isEmpty()) {
                    gene.setTimeSlotId(slots.get(randomProvider.nextInt(slots.size(), config)).getId());
                    mutatedCount++;
                }
            }
        }
        return mutatedCount;
    }
}
