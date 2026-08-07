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
public class SectionScheduleModel {

    private String sectionId;
    private String sectionName;
    private String semesterId;
    private int studentCount;
    private List<TimetableEntryResponse> entries;
}
