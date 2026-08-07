package com.smartclassroom.scheduler.modules.timetable.ga.evaluator;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * High-performance constraint evaluator that counts hard violations
 * and soft penalties for a Chromosome.
 */
@Component
public class GaFitnessEvaluator {

    /**
     * Evaluates a chromosome, updating hardViolations, softPenalty, fitness, and feasibility.
     * Fitness formula: 1.0 / (1.0 + (hardViolations * 1000) + softPenalty)
     */
    public void evaluate(Chromosome chromosome, SchedulingContext context) {
        int hardViolations = 0;
        int softPenalty = 0;

        Map<String, Integer> facultySlotMap = new HashMap<>();
        Map<String, Integer> roomSlotMap = new HashMap<>();
        Map<String, Integer> sectionSlotMap = new HashMap<>();

        for (Gene gene : chromosome.getGenes()) {
            // Hard Constraint 1: Faculty Double Booking
            String facKey = gene.getFacultySlotKey();
            facultySlotMap.put(facKey, facultySlotMap.getOrDefault(facKey, 0) + 1);

            // Hard Constraint 2: Room Double Booking
            String roomKey = gene.getRoomSlotKey();
            roomSlotMap.put(roomKey, roomSlotMap.getOrDefault(roomKey, 0) + 1);

            // Hard Constraint 3: Section Double Booking
            String secKey = gene.getSectionSlotKey();
            sectionSlotMap.put(secKey, sectionSlotMap.getOrDefault(secKey, 0) + 1);
        }

        for (int count : facultySlotMap.values()) {
            if (count > 1) hardViolations += (count - 1);
        }
        for (int count : roomSlotMap.values()) {
            if (count > 1) hardViolations += (count - 1);
        }
        for (int count : sectionSlotMap.values()) {
            if (count > 1) hardViolations += (count - 1);
        }

        // Soft Constraints: Basic penalties
        // E.g., SC-001: Preference check / distribution
        chromosome.setHardViolations(hardViolations);
        chromosome.setSoftPenalty(softPenalty);
        chromosome.setFeasible(hardViolations == 0);

        double fitnessScore = 1.0 / (1.0 + (hardViolations * 1000.0) + softPenalty);
        chromosome.setFitness(fitnessScore);
    }
}
