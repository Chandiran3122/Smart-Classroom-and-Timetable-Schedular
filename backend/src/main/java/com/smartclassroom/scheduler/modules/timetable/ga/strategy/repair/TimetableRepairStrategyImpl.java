package com.smartclassroom.scheduler.modules.timetable.ga.strategy.repair;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.RepairType;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.util.*;

@Component
@Primary
public class TimetableRepairStrategyImpl implements RepairStrategy {

    private final GaFitnessEvaluator fitnessEvaluator;

    public TimetableRepairStrategyImpl(GaFitnessEvaluator fitnessEvaluator) {
        this.fitnessEvaluator = fitnessEvaluator;
    }

    @Override
    public RepairType getType() {
        return RepairType.ALL_CONFLICTS;
    }

    @Override
    public int repair(Chromosome chromosome, EvolutionConfig config, SchedulingContext context) {
        int conflictsFixed = 0;

        Set<String> usedFacultySlots = new HashSet<>();
        Set<String> usedRoomSlots = new HashSet<>();
        Set<String> usedSectionSlots = new HashSet<>();

        for (Gene gene : chromosome.getGenes()) {
            String facKey = gene.getFacultySlotKey();
            String roomKey = gene.getRoomSlotKey();
            String secKey = gene.getSectionSlotKey();

            if (usedFacultySlots.contains(facKey) || usedRoomSlots.contains(roomKey) || usedSectionSlots.contains(secKey)) {
                // Conflict detected — try to find an unallocated slot/room for this gene
                boolean repaired = tryRepairGene(gene, context, usedFacultySlots, usedRoomSlots, usedSectionSlots);
                if (repaired) {
                    conflictsFixed++;
                }
            } else {
                usedFacultySlots.add(facKey);
                usedRoomSlots.add(roomKey);
                usedSectionSlots.add(secKey);
            }
        }

        fitnessEvaluator.evaluate(chromosome, context);
        return conflictsFixed;
    }

    private boolean tryRepairGene(Gene gene, SchedulingContext context,
                                  Set<String> usedFacultySlots, Set<String> usedRoomSlots, Set<String> usedSectionSlots) {
        List<DayOfWeek> days = context.getWorkingDays();
        List<String> rooms = gene.isLabSession() ? context.getAvailableLabIds() : context.getAvailableRoomIds();
        if (rooms == null || rooms.isEmpty()) rooms = List.of("ROOM-DEFAULT");

        for (DayOfWeek day : days) {
            List<TimeSlotEntity> slots = context.getTimeSlotsPerDay().get(day);
            if (slots == null) continue;
            for (TimeSlotEntity slot : slots) {
                String secKey = context.getSectionId() + "|" + day + "|" + slot.getId();
                String facKey = gene.getFacultyId() + "|" + day + "|" + slot.getId();

                if (!usedSectionSlots.contains(secKey) && !usedFacultySlots.contains(facKey)) {
                    for (String room : rooms) {
                        String roomKey = room + "|" + day + "|" + slot.getId();
                        if (!usedRoomSlots.contains(roomKey)) {
                            gene.setDayOfWeek(day);
                            gene.setTimeSlotId(slot.getId());
                            gene.setRoomId(room);

                            usedSectionSlots.add(secKey);
                            usedFacultySlots.add(facKey);
                            usedRoomSlots.add(roomKey);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
