package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.GenerationResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import com.smartclassroom.scheduler.modules.timetable.ga.service.*;
import com.smartclassroom.scheduler.modules.timetable.ga.service.impl.*;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.crossover.UniformCrossoverStrategyImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization.ConstraintAwareInitializationStrategy;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization.RandomInitializationStrategy;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation.AdaptiveMutationStrategy;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation.RandomAssignmentMutationStrategy;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.mutation.SwapMutationStrategy;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.repair.TimetableRepairStrategyImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.selection.TournamentSelectionStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class EvolutionServiceTest {

    private EvolutionService evolutionService;
    private PopulationService populationService;
    private SchedulingContext context;
    private EvolutionConfig config;

    @BeforeEach
    void setUp() {
        RandomProvider randomProvider = new RandomProvider();
        GaFitnessEvaluator fitnessEvaluator = new GaFitnessEvaluator();
        TestEventPublisher eventPublisher = new TestEventPublisher();

        RandomInitializationStrategy randomInit = new RandomInitializationStrategy(randomProvider, fitnessEvaluator);
        ConstraintAwareInitializationStrategy constraintInit = new ConstraintAwareInitializationStrategy(randomProvider, fitnessEvaluator);

        populationService = new PopulationServiceImpl(List.of(randomInit, constraintInit));

        SelectionService selectionService = new SelectionServiceImpl(
                List.of(new TournamentSelectionStrategy(randomProvider)), eventPublisher
        );
        CrossoverService crossoverService = new CrossoverServiceImpl(
                List.of(new UniformCrossoverStrategyImpl(randomProvider)), randomProvider, eventPublisher
        );

        SwapMutationStrategy swapMut = new SwapMutationStrategy(randomProvider);
        RandomAssignmentMutationStrategy randMut = new RandomAssignmentMutationStrategy(randomProvider);
        AdaptiveMutationStrategy adaptiveMut = new AdaptiveMutationStrategy(swapMut, randMut);

        MutationService mutationService = new MutationServiceImpl(
                List.of(swapMut, randMut, adaptiveMut), eventPublisher
        );
        RepairService repairService = new RepairServiceImpl(
                List.of(new TimetableRepairStrategyImpl(fitnessEvaluator)), eventPublisher
        );

        evolutionService = new EvolutionServiceImpl(
                populationService, selectionService, crossoverService, mutationService, repairService, fitnessEvaluator, eventPublisher
        );

        TimeSlotEntity slot1 = TimeSlotEntity.builder().id("slot-1").slotNumber(1).startTime(LocalTime.of(9,0)).endTime(LocalTime.of(10,0)).workingDay(DayOfWeek.MONDAY).build();
        TimeSlotEntity slot2 = TimeSlotEntity.builder().id("slot-2").slotNumber(2).startTime(LocalTime.of(10,0)).endTime(LocalTime.of(11,0)).workingDay(DayOfWeek.MONDAY).build();

        SchedulingContext.SubjectRequirement req1 = SchedulingContext.SubjectRequirement.builder().subjectId("CS101").requiredLectureSessions(2).defaultFacultyId("FAC-1").build();

        context = SchedulingContext.builder()
                .tenantId("tenant-1")
                .timetableId("tt-1")
                .sectionId("SEC-A")
                .workingDays(List.of(DayOfWeek.MONDAY))
                .timeSlotsPerDay(Map.of(DayOfWeek.MONDAY, List.of(slot1, slot2)))
                .subjectRequirements(List.of(req1))
                .availableRoomIds(List.of("ROOM-101", "ROOM-102"))
                .subjectFacultyMapping(Map.of("CS101", List.of("FAC-1")))
                .build();

        config = EvolutionConfig.builder().populationSize(10).fixedEliteCount(2).build();
    }

    @Test
    @DisplayName("Evolution pipeline should progress to next generation cleanly")
    void evolveNextGeneration_Success() {
        List<Chromosome> pop = populationService.initializePopulation(10, com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType.CONSTRAINT_AWARE, context, config);
        GenerationResponse response = evolutionService.evolveNextGeneration(1, pop, config, context);

        assertNotNull(response);
        assertEquals(1, response.getGenerationNumber());
        assertNotNull(response.getBestChromosome());
        assertEquals(10, response.getPopulation().size());
        assertNotNull(response.getStatistics());
        assertEquals(2, response.getStatistics().getElitePreservedCount());
    }

    private static class TestEventPublisher implements org.springframework.context.ApplicationEventPublisher {
        @Override
        public void publishEvent(Object event) {}
    }
}
