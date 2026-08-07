package com.smartclassroom.scheduler.modules.timetable.ai;

import java.time.DayOfWeek;

/**
 * Section 21 — AI Engine Interface Placeholder.
 * Represents a single assignment gene in a chromosome:
 * (Subject, Faculty, Room, Section, Batch, Day, TimeSlot).
 */
public interface GeneModel {

    /** Unique gene identifier */
    String getGeneId();

    /** Subject being scheduled */
    String getSubjectId();

    /** Faculty assigned */
    String getFacultyId();

    /** Room assigned */
    String getRoomId();

    /** Section assigned */
    String getSectionId();

    /** Batch assigned (optional) */
    String getBatchId();

    /** Day of week */
    DayOfWeek getDayOfWeek();

    /** Time slot assigned */
    String getTimeSlotId();
}
