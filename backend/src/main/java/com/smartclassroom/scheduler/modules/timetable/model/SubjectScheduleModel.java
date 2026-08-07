package com.smartclassroom.scheduler.modules.timetable.model;

import com.smartclassroom.scheduler.modules.timetable.dto.TimetableEntryResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectScheduleModel {

    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private int assignedHoursPerWeek;
    private int requiredHoursPerWeek;
    private List<TimetableEntryResponse> entries;
}
