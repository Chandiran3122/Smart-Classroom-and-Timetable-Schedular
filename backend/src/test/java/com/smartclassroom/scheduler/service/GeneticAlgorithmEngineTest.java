package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.engine.GeneticAlgorithmEngine;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.impl.RandomSlotMutationOperator;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.impl.TournamentSelectionOperator;
import com.smartclassroom.scheduler.modules.timetable.ga.operator.impl.UniformCrossoverOperator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GeneticAlgorithmEngineTest {

    private GeneticAlgorithmEngine gaEngine;
    private SchedulingContext context;

    @BeforeEach
    void setUp() {
        GaFitnessEvaluator evaluator = new GaFitnessEvaluator();
        TournamentSelectionOperator selection = new TournamentSelectionOperator();
        UniformCrossoverOperator crossover = new UniformCrossoverOperator();
        RandomSlotMutationOperator mutation = new RandomSlotMutationOperator();

        gaEngine = new GeneticAlgorithmEngine(evaluator, selection, crossover, mutation);

        TimeSlotEntity slot1 = TimeSlotEntity.builder().id("slot-1").slotNumber(1).startTime(LocalTime.of(9,0)).endTime(LocalTime.of(10,0)).workingDay(DayOfWeek.MONDAY).build();
        TimeSlotEntity slot2 = TimeSlotEntity.builder().id("slot-2").slotNumber(2).startTime(LocalTime.of(10,0)).endTime(LocalTime.of(11,0)).workingDay(DayOfWeek.MONDAY).build();

        SchedulingContext.SubjectRequirement req1 = SchedulingContext.SubjectRequirement.builder()
                .subjectId("SUB-CS101").subjectCode("CS101").requiredLectureSessions(2).requiredLabSessions(0).defaultFacultyId("FAC-01").build();

        context = SchedulingContext.builder()
                .tenantId("tenant-1")
                .timetableId("tt-1")
                .sectionId("SEC-A")
                .workingDays(List.of(DayOfWeek.MONDAY))
                .timeSlotsPerDay(Map.of(DayOfWeek.MONDAY, List.of(slot1, slot2)))
                .subjectRequirements(List.of(req1))
                .availableRoomIds(List.of("ROOM-101"))
                .subjectFacultyMapping(Map.of("SUB-CS101", List.of("FAC-01")))
                .build();
    }

    @Test
    @DisplayName("Should initialize population with exact chromosome count")
    void initializePopulation_Success() {
        List<Chromosome> pop = gaEngine.initializePopulation(20, context);

        assertNotNull(pop);
        assertEquals(20, pop.size());
        assertEquals(2, pop.get(0).getGenes().size());
        assertTrue(pop.get(0).getFitness() > 0.0);
    }

    @Test
    @DisplayName("Should evolve population across generations improving or preserving fitness")
    void evolveGeneration_Success() {
        List<Chromosome> pop = gaEngine.initializePopulation(20, context);
        double initialBest = pop.stream().mapToDouble(Chromosome::getFitness).max().orElse(0.0);

        List<Chromosome> evolved = gaEngine.evolveGeneration(pop, 0.8, 0.1, 2, context);
        double evolvedBest = evolved.stream().mapToDouble(Chromosome::getFitness).max().orElse(0.0);

        assertEquals(20, evolved.size());
        assertTrue(evolvedBest >= initialBest, "Elitism should preserve or improve best fitness");
    }
}
