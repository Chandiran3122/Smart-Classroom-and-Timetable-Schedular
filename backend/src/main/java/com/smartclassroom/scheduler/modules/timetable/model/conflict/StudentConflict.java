package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when a student is enrolled in two subjects scheduled at the same slot. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentConflict {
    private String studentId;
    private String rollNumber;
    private String dayOfWeek;
    private String timeSlotId;
    private String subjectIdA;
    private String subjectIdB;
    private String description;
    private int penaltyScore;
}
