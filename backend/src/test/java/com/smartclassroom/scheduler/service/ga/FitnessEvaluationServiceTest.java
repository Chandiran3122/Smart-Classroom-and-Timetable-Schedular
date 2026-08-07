package com.smartclassroom.scheduler.service.ga;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.config.RewardConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.FitnessEvaluationService;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.HardConstraintScoringService;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.RewardEngine;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.SoftConstraintScoringService;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl.FitnessEvaluationServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl.HardConstraintScoringServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl.RewardEngineImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl.SoftConstraintScoringServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.FitnessResult;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FitnessEvaluationServiceTest {

    private FitnessEvaluationService fitnessEvaluationService;
    private SchedulingContext context;
    private PenaltyConfig penaltyConfig;
    private RewardConfig rewardConfig;

    @BeforeEach
    void setUp() {
        HardConstraintScoringService hardScoring = new HardConstraintScoringServiceImpl();
        SoftConstraintScoringService softScoring = new SoftConstraintScoringServiceImpl();
        RewardEngine rewardEngine = new RewardEngineImpl();
        TestEventPublisher publisher = new TestEventPublisher();

        fitnessEvaluationService = new FitnessEvaluationServiceImpl(hardScoring, softScoring, rewardEngine, publisher);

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
                .build();

        penaltyConfig = PenaltyConfig.builder().build();
        rewardConfig = RewardConfig.builder().build();
    }

    @Test
    @DisplayName("Feasible chromosome should receive high fitness score and reward bonus")
    void evaluateChromosome_Feasible() {
        Gene g1 = Gene.builder().geneId("g1").subjectId("CS101").facultyId("FAC-1").sectionId("SEC-A").roomId("ROOM-101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();

        Chromosome c = Chromosome.builder().chromosomeId("c1").genes(List.of(g1)).build();
        FitnessResult result = fitnessEvaluationService.evaluateChromosome(c, context, penaltyConfig, rewardConfig);

        assertNotNull(result);
        assertTrue(result.isFeasible());
        assertEquals(0, result.getHardPenaltyScore());
        assertTrue(result.getRewardScore() > 0);
        assertTrue(result.getFitnessScore() > 0.0);
    }

    @Test
    @DisplayName("Conflict chromosome should receive hard penalty")
    void evaluateChromosome_WithConflict() {
        Gene g1 = Gene.builder().geneId("g1").subjectId("CS101").facultyId("FAC-1").sectionId("SEC-A").roomId("ROOM-101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();
        Gene g2 = Gene.builder().geneId("g2").subjectId("CS102").facultyId("FAC-1").sectionId("SEC-A").roomId("ROOM-101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();

        Chromosome c = Chromosome.builder().chromosomeId("c2").genes(List.of(g1, g2)).build();
        FitnessResult result = fitnessEvaluationService.evaluateChromosome(c, context, penaltyConfig, rewardConfig);

        assertNotNull(result);
        assertFalse(result.isFeasible());
        assertTrue(result.getHardPenaltyScore() > 0);
    }

    @Test
    @DisplayName("Parallel population evaluation should score all chromosomes concurrently")
    void evaluatePopulationParallel_Success() {
        Gene g1 = Gene.builder().geneId("g1").subjectId("CS101").facultyId("FAC-1").sectionId("SEC-A").roomId("ROOM-101").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();
        Chromosome c1 = Chromosome.builder().chromosomeId("c1").genes(List.of(g1)).build();
        Chromosome c2 = Chromosome.builder().chromosomeId("c2").genes(List.of(g1)).build();

        List<Chromosome> pop = new ArrayList<>(List.of(c1, c2));
        fitnessEvaluationService.evaluatePopulationParallel(pop, context, penaltyConfig, rewardConfig);

        assertTrue(c1.getFitness() > 0.0);
        assertTrue(c2.getFitness() > 0.0);
    }

    private static class TestEventPublisher implements org.springframework.context.ApplicationEventPublisher {
        @Override
        public void publishEvent(Object event) {}
    }
}
