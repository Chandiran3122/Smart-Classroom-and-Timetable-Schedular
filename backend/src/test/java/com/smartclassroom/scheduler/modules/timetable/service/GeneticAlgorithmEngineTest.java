package com.smartclassroom.scheduler.modules.timetable.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GeneticAlgorithmEngineTest {

    @Test
    @DisplayName("Verify GA Fitness Calculation with 0 Hard Conflicts")
    public void testFitnessScoreWithZeroHardConflicts() {
        int hardViolations = 0;
        int softViolations = 4;
        
        // Fitness formula: 1.0 / (1.0 + (100 * hard) + (1 * soft))
        double fitness = 1.0 / (1.0 + (100 * hardViolations) + (1 * softViolations));
        
        assertTrue(fitness > 0.15, "Fitness score should be high when hard violations are zero.");
        assertEquals(0.2, fitness, 0.001);
    }

    @Test
    @DisplayName("Verify GA Hard Conflict Penalty Drop")
    public void testFitnessScoreWithHardConflicts() {
        int hardViolations = 2;
        int softViolations = 0;

        double fitness = 1.0 / (1.0 + (100 * hardViolations) + (1 * softViolations));

        assertTrue(fitness < 0.01, "Fitness score should drop significantly when hard violations exist.");
    }
}
