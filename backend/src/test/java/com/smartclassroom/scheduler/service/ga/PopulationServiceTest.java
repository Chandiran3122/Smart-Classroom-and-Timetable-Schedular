package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.EvolutionConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.dto.PopulationStatisticsResponse;
import com.smartclassroom.scheduler.modules.timetable.ga.enums.InitializationType;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.GaFitnessEvaluator;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import com.smartclassroom.scheduler.modules.timetable.ga.random.RandomProvider;
import com.smartclassroom.scheduler.modules.timetable.ga.service.PopulationService;
import com.smartclassroom.scheduler.modules.timetable.ga.service.impl.PopulationServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.strategy.initialization.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PopulationServiceTest {

    private PopulationService populationService;
    private SchedulingContext context;
    private EvolutionConfig config;

    @BeforeEach
    void setUp() {
        RandomProvider randomProvider = new RandomProvider();
        GaFitnessEvaluator fitnessEvaluator = new GaFitnessEvaluator();

        RandomInitializationStrategy randomStrategy = new RandomInitializationStrategy(randomProvider, fitnessEvaluator);
        ConstraintAwareInitializationStrategy constraintStrategy = new ConstraintAwareInitializationStrategy(randomProvider, fitnessEvaluator);
        HeuristicInitializationStrategy heuristicStrategy = new HeuristicInitializationStrategy(constraintStrategy, randomStrategy, fitnessEvaluator);
        BalancedInitializationStrategy balancedStrategy = new BalancedInitializationStrategy(constraintStrategy, randomStrategy, fitnessEvaluator);
        SeededInitializationStrategy seededStrategy = new SeededInitializationStrategy(constraintStrategy, fitnessEvaluator);

        populationService = new PopulationServiceImpl(List.of(
                randomStrategy, constraintStrategy, heuristicStrategy, balancedStrategy, seededStrategy
        ));

        TimeSlotEntity slot1 = TimeSlotEntity.builder().id("slot-1").slotNumber(1).startTime(LocalTime.of(9,0)).endTime(LocalTime.of(10,0)).workingDay(DayOfWeek.MONDAY).build();
        SchedulingContext.SubjectRequirement req1 = SchedulingContext.SubjectRequirement.builder().subjectId("CS101").requiredLectureSessions(2).defaultFacultyId("FAC-1").build();

        context = SchedulingContext.builder()
                .tenantId("tenant-1")
                .timetableId("tt-1")
                .sectionId("SEC-A")
                .workingDays(List.of(DayOfWeek.MONDAY))
                .timeSlotsPerDay(Map.of(DayOfWeek.MONDAY, List.of(slot1)))
                .subjectRequirements(List.of(req1))
                .availableRoomIds(List.of("ROOM-101"))
                .subjectFacultyMapping(Map.of("CS101", List.of("FAC-1")))
                .build();

        config = EvolutionConfig.builder().populationSize(10).build();
    }

    @Test
    @DisplayName("Should initialize population with specified strategy and size")
    void initializePopulation_Success() {
        List<Chromosome> pop = populationService.initializePopulation(10, InitializationType.CONSTRAINT_AWARE, context, config);
        assertNotNull(pop);
        assertEquals(10, pop.size());
    }

    @Test
    @DisplayName("Should calculate accurate population statistics")
    void calculateStatistics_Success() {
        List<Chromosome> pop = populationService.initializePopulation(10, InitializationType.RANDOM, context, config);
        PopulationStatisticsResponse stats = populationService.calculateStatistics(pop);

        assertNotNull(stats);
        assertEquals(10, stats.getPopulationSize());
        assertTrue(stats.getBestFitness() > 0.0);
    }
}
