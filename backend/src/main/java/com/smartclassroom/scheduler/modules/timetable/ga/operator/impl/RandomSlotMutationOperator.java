package com.smartclassroom.scheduler.modules.timetable.ga.operator.impl;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.MutationOperator;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Random;

@Component
public class RandomSlotMutationOperator implements MutationOperator {

    private final Random random = new Random();

    @Override
    public void mutate(Chromosome chromosome, double mutationRate, SchedulingContext context) {
        for (Gene gene : chromosome.getGenes()) {
            if (random.nextDouble() < mutationRate) {
                // Pick a new random Day & Time Slot
                List<DayOfWeek> days = context.getWorkingDays();
                if (days == null || days.isEmpty()) continue;
                DayOfWeek newDay = days.get(random.nextInt(days.size()));

                List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(newDay);
                if (slots == null || slots.isEmpty()) continue;
                TimeSlotEntity newSlot = slots.get(random.nextInt(slots.size()));

                gene.setDayOfWeek(newDay);
                gene.setTimeSlotId(newSlot.getId());

                // Room mutation optional
                if (gene.isLabSession() && context.getAvailableLabIds() != null && !context.getAvailableLabIds().isEmpty()) {
                    gene.setRoomId(context.getAvailableLabIds().get(random.nextInt(context.getAvailableLabIds().size())));
                } else if (!gene.isLabSession() && context.getAvailableRoomIds() != null && !context.getAvailableRoomIds().isEmpty()) {
                    gene.setRoomId(context.getAvailableRoomIds().get(random.nextInt(context.getAvailableRoomIds().size())));
                }
            }
        }
    }
}
