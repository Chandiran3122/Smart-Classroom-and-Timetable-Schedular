package com.smartclassroom.scheduler.modules.faculty.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyTimetableResponse {
    private String id;
    private String dayOfWeek;
    private String timeSlotId;
    private LocalTime startTime;
    private LocalTime endTime;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private String roomId;
    private String roomCode;
    private String roomType;
    private String sectionId;
    private String sectionCode;
    private String batchId;
    private int durationMinutes;
    private String entryType;
    private boolean attendanceMarked;
}
