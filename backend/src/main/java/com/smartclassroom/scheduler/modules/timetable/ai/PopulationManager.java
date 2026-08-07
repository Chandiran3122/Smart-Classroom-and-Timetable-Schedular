package com.smartclassroom.scheduler.modules.timetable.ai;

import java.util.List;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Manages the population lifecycle in the Genetic Algorithm.
 * Phase 14 will implement initialization, evolution, and convergence detection.
 */
public interface PopulationManager {

    /** Initializes a random population of chromosomes */
    void initialize(int populationSize, String timetableId);

    /** Returns current population size */
    int getSize();

    /** Evolves population by one generation (selection + crossover + mutation) */
    void evolve();

    /** Returns best chromosome fitness in current population */
    double getBestFitness();

    /** Returns whether the population has converged */
    boolean hasConverged();

    /** Returns IDs of the top-N chromosomes by fitness */
    List<String> getTopChromosomes(int n);
}
