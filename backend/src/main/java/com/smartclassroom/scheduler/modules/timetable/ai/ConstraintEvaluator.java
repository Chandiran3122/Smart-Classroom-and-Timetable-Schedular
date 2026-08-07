package com.smartclassroom.scheduler.modules.timetable.ai;

import com.smartclassroom.scheduler.modules.timetable.model.constraint.Constraint;
import com.smartclassroom.scheduler.modules.timetable.model.constraint.ConstraintViolation;

import java.util.List;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Evaluates a timetable against a set of constraints.
 * Phase 14 implementation will iterate each chromosome gene.
 */
public interface ConstraintEvaluator {

    /** Evaluates all constraints and returns violations */
    List<ConstraintViolation> evaluate(String timetableId, List<Constraint> constraints);

    /** Returns hard violation count */
    int countHardViolations(String timetableId);

    /** Returns total weighted soft penalty */
    int totalSoftPenalty(String timetableId);
}
