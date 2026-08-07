package com.smartclassroom.scheduler.modules.timetable.ai;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Defines the crossover strategy for combining parent chromosomes.
 * Phase 14 will implement one-point crossover and uniform crossover.
 */
public interface CrossoverStrategy {

    /**
     * Combines two parent chromosomes to produce an offspring.
     * Returns the ID of the child chromosome.
     */
    String crossover(ChromosomeModel parent1, ChromosomeModel parent2, double crossoverRate);
}
