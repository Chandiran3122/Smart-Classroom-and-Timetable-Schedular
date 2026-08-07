package com.smartclassroom.scheduler.modules.timetable.model.constraint;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Represents a detected constraint violation found during timetable validation.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConstraintViolation {

    private String constraintId;
    private String constraintName;
    private ConstraintType constraintType;
    private ConstraintSeverity severity;
    private String description;
    private int penaltyScore;
    private List<String> involvedEntityIds;
    private String dayOfWeek;
    private String timeSlotId;
}
