package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when subject weekly hours allocation exceeds or falls short of the curriculum requirement. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectConflict {
    private String subjectId;
    private String subjectCode;
    private int assignedHoursPerWeek;
    private int requiredHoursPerWeek;
    private String description;
    private int penaltyScore;
}
