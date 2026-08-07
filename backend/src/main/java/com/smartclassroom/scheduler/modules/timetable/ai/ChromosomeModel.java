package com.smartclassroom.scheduler.modules.timetable.ai;

import java.util.List;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Represents a full schedule solution (a candidate in the GA population).
 * Each chromosome contains a list of genes (individual timetable assignments).
 */
public interface ChromosomeModel {

    /** Unique chromosome identifier */
    String getChromosomeId();

    /** Fitness score of this chromosome */
    double getFitness();

    /** Returns all gene assignments */
    List<GeneModel> getGenes();

    /** Returns hard violation count */
    int getHardViolations();

    /** Returns soft penalty score */
    int getSoftPenalty();

    /** Whether this chromosome represents a feasible (hard-constraint-valid) solution */
    boolean isFeasible();
}
