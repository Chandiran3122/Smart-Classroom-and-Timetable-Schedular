package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when a faculty member is assigned to two classes at the same time slot. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyConflict {
    private String facultyId;
    private String facultyName;
    private String dayOfWeek;
    private String timeSlotId;
    private String entryIdA;
    private String entryIdB;
    private String description;
    private int penaltyScore;
}
