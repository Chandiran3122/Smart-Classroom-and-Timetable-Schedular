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
public class FacultyScheduleModel {

    private String facultyId;
    private String facultyName;
    private int totalAssignedHours;
    private List<TimetableEntryResponse> entries;
}
