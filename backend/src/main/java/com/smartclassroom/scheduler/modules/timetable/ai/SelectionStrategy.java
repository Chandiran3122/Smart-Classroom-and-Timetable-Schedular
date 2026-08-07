package com.smartclassroom.scheduler.modules.timetable.ai;

import java.util.List;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Defines the selection strategy for choosing parents for reproduction.
 * Phase 14 will implement Tournament Selection and Roulette Wheel Selection.
 */
public interface SelectionStrategy {

    /**
     * Selects the best-fit chromosomes from the population for reproduction.
     * Returns the selected chromosomes.
     */
    List<ChromosomeModel> select(List<ChromosomeModel> population, int selectionSize);
}
