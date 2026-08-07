package com.smartclassroom.scheduler.modules.timetable.ga.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;

/**
 * A single scheduling assignment gene:
 * (Subject, Faculty, Room, Section, Batch, Day, TimeSlot)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gene {

    private String geneId;

    /** The subject to be scheduled */
    private String subjectId;

    /** Faculty assigned to teach this subject in this slot */
    private String facultyId;

    /** Classroom or laboratory assigned */
    private String roomId;

    /** Section this entry belongs to */
    private String sectionId;

    /** Batch (optional — for lab sessions) */
    private String batchId;

    /** Day of the week */
    private DayOfWeek dayOfWeek;

    /** Time slot ID (links to TimeSlotEntity) */
    private String timeSlotId;

    /** Whether this gene is a laboratory session */
    @Builder.Default
    private boolean isLabSession = false;

    /**
     * Returns a unique collision key for conflict detection:
     * faculty|day|slot
     */
    public String getFacultySlotKey() {
        return facultyId + "|" + dayOfWeek + "|" + timeSlotId;
    }

    /**
     * Returns a unique collision key for room conflict detection:
     * room|day|slot
     */
    public String getRoomSlotKey() {
        return roomId + "|" + dayOfWeek + "|" + timeSlotId;
    }

    /**
     * Returns a unique collision key for section conflict detection:
     * section|day|slot
     */
    public String getSectionSlotKey() {
        return sectionId + "|" + dayOfWeek + "|" + timeSlotId;
    }
}
