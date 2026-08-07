package com.smartclassroom.scheduler.modules.timetable.model.constraint;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintPriority;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Weighted configuration for balancing soft constraint importance
 * in the fitness function calculation of the scheduling engine.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConstraintWeight {

    private ConstraintType constraintType;
    private ConstraintSeverity severity;
    private ConstraintPriority priority;
    @Builder.Default
    private double weight = 1.0;
    @Builder.Default
    private int basePenalty = 10;

    public int getEffectivePenalty() {
        return (int) (basePenalty * weight);
    }
}
