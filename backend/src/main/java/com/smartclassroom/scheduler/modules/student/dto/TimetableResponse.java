package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimetableResponse {
    private String id;
    private String dayOfWeek;
    private String timeSlotId;
    private LocalTime startTime;
    private LocalTime endTime;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private String facultyId;
    private String facultyName;
    private String roomId;
    private String roomCode;
    private String roomType;
    private String sectionId;
    private String batchId;
    private int durationMinutes;
    private String entryType;
}
