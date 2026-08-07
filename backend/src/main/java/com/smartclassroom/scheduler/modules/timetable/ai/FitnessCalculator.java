package com.smartclassroom.scheduler.modules.timetable.ai;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Computes fitness score of a scheduling solution.
 * A higher fitness = fewer violations and more soft preferences satisfied.
 * Phase 14 will implement this for Genetic Algorithm selection.
 */
public interface FitnessCalculator {

    /**
     * Returns a fitness score in range [0.0, 1.0].
     * 1.0 = perfect solution with zero violations.
     */
    double calculate(String timetableId);

    /** Returns the raw hard violation penalty total */
    int hardPenalty(String timetableId);

    /** Returns the raw soft penalty total */
    int softPenalty(String timetableId);
}
