package com.smartclassroom.scheduler.modules.timetable.model.constraint;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintPriority;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * A HARD constraint that absolutely must not be violated.
 * Violation makes the timetable invalid and unacceptable.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HardConstraint implements Constraint {

    private String constraintId;
    private String constraintName;
    private ConstraintType constraintType;
    private ConstraintPriority priority;
    @Builder.Default
    private boolean enabled = true;

    @Override
    public ConstraintSeverity getSeverity() {
        return ConstraintSeverity.HARD;
    }

    @Override
    public int getPenaltyScore() {
        return Integer.MAX_VALUE;
    }
}
