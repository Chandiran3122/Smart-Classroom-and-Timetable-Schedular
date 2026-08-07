package com.smartclassroom.scheduler.modules.timetable.model.constraint;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintPriority;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * A SOFT constraint that should ideally be satisfied but may be violated
 * with an associated penalty score that degrades overall timetable quality.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SoftConstraint implements Constraint {

    private String constraintId;
    private String constraintName;
    private ConstraintType constraintType;
    private ConstraintPriority priority;
    @Builder.Default
    private int penaltyScore = 10;
    @Builder.Default
    private boolean enabled = true;

    @Override
    public ConstraintSeverity getSeverity() {
        return ConstraintSeverity.SOFT;
    }
}
