package com.smartclassroom.scheduler.modules.timetable.model.constraint;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintPriority;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintType;

/**
 * Root interface for all scheduling constraints.
 * Implementations define hard and soft scheduling rules for the timetable engine.
 */
public interface Constraint {

    /** Unique identifier for this constraint rule */
    String getConstraintId();

    /** Human-readable name of the constraint */
    String getConstraintName();

    /** Whether this is a HARD or SOFT constraint */
    ConstraintSeverity getSeverity();

    /** Constraint type category */
    ConstraintType getConstraintType();

    /** Execution priority order */
    ConstraintPriority getPriority();

    /** Penalty score applied per violation (for soft constraints; hard = infinite) */
    int getPenaltyScore();

    /** Whether this constraint is currently active */
    boolean isEnabled();
}
