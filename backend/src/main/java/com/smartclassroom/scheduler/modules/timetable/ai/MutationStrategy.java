package com.smartclassroom.scheduler.modules.timetable.ai;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Defines the mutation strategy for the Genetic Algorithm.
 * Phase 14 will implement random slot swap, room swap, and faculty swap mutations.
 */
public interface MutationStrategy {

    /**
     * Applies mutation to a chromosome by randomly altering gene assignments.
     * Returns the ID of the mutated chromosome.
     */
    String mutate(ChromosomeModel chromosome, double mutationRate);
}
