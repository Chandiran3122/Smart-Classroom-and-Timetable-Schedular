package com.smartclassroom.scheduler.modules.timetable.dto;

import com.smartclassroom.scheduler.modules.timetable.entity.EntryType;
import lombok.Data;

import java.time.DayOfWeek;

@Data
public class TimetableEntryResponse {

    private String id;
    private String timetableId;
    private DayOfWeek dayOfWeek;
    private String timeSlotId;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private String facultyId;
    private String facultyName;
    private String sectionId;
    private String sectionName;
    private String batchId;
    private String batchCode;
    private String roomId;
    private String roomCode;
    private String laboratoryId;
    private String laboratoryCode;
    private Integer durationMinutes;
    private EntryType entryType;
    private Integer priority;
}
