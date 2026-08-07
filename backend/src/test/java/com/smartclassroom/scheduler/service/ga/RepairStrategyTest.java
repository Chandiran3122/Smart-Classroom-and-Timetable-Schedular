package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.repair.TimetableRepairStrategyImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RepairStrategyTest {

    private TimetableRepairStrategyImpl repairStrategy;
    private SchedulingContext context;
    private EvolutionConfig config;

    @BeforeEach
    void setUp() {
        GaFitnessEvaluator evaluator = new GaFitnessEvaluator();
        repairStrategy = new TimetableRepairStrategyImpl(evaluator);

        TimeSlotEntity slot1 = TimeSlotEntity.builder().id("slot-1").slotNumber(1).startTime(LocalTime.of(9,0)).endTime(LocalTime.of(10,0)).workingDay(DayOfWeek.MONDAY).build();
        TimeSlotEntity slot2 = TimeSlotEntity.builder().id("slot-2").slotNumber(2).startTime(LocalTime.of(10,0)).endTime(LocalTime.of(11,0)).workingDay(DayOfWeek.MONDAY).build();

        context = SchedulingContext.builder()
                .tenantId("tenant-1")
                .timetableId("tt-1")
                .sectionId("SEC-A")
                .workingDays(List.of(DayOfWeek.MONDAY))
                .timeSlotsPerDay(Map.of(DayOfWeek.MONDAY, List.of(slot1, slot2)))
                .availableRoomIds(List.of("ROOM-101", "ROOM-102"))
                .build();

        config = EvolutionConfig.builder().build();
    }

    @Test
    @DisplayName("Repair strategy should resolve faculty double booking conflict")
    void repair_FacultyConflict_Resolved() {
        Gene g1 = Gene.builder().geneId("g1").subjectId("CS101").facultyId("FAC-1").sectionId("SEC-A").roomId("ROOM-101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();
        Gene g2 = Gene.builder().geneId("g2").subjectId("CS102").facultyId("FAC-1").sectionId("SEC-A").roomId("ROOM-101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();

        Chromosome c = Chromosome.builder().chromosomeId("c1").genes(new ArrayList<>(List.of(g1, g2))).build();

        int fixed = repairStrategy.repair(c, config, context);

        assertTrue(fixed >= 1);
        assertNotEquals(g1.getTimeSlotId(), g2.getTimeSlotId());
    }
}
