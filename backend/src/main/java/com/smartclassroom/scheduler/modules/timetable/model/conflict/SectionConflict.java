package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when a section has two classes scheduled simultaneously. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SectionConflict {
    private String sectionId;
    private String sectionName;
    private String dayOfWeek;
    private String timeSlotId;
    private String entryIdA;
    private String entryIdB;
    private String description;
    private int penaltyScore;
}
