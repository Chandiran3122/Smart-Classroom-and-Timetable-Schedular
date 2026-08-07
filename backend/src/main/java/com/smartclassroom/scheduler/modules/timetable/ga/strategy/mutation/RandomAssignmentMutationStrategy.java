package com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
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
public class RandomAssignmentMutationStrategy implements MutationStrategy {

    private final RandomProvider randomProvider;

    public RandomAssignmentMutationStrategy(RandomProvider randomProvider) {
        this.randomProvider = randomProvider;
    }

    @Override
    public MutationType getType() {
        return MutationType.RANDOM_ASSIGNMENT;
    }

    @Override
    public int mutate(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        int mutatedCount = 0;
        for (Gene gene : chromosome.getGenes()) {
            if (randomProvider.nextDouble(config) < config.getMutationRate()) {
                List<DayOfWeek> days = context.getWorkingDays();
                if (days != null && !days.isEmpty()) {
                    DayOfWeek day = days.get(randomProvider.nextInt(days.size(), config));
                    List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(day);
                    if (slots != null && !slots.isEmpty()) {
                        gene.setDayOfWeek(day);
                        gene.setTimeSlotId(slots.get(randomProvider.nextInt(slots.size(), config)).getId());
                        mutatedCount++;
                    }
                }
            }
        }
        return mutatedCount;
    }
}
