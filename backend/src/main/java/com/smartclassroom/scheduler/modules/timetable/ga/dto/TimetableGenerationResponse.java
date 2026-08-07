package com.smartclassroom.scheduler.modules.timetable.ga.dto;

import com.smartclassroom.scheduler.modules.timetable.dto.TimetableEntryResponse;
import com.smartclassroom.scheduler.modules.timetable.dto.TimetableResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TimetableGenerationResponse {
    private TimetableResponse timetable;
    private List<TimetableEntryResponse> entries;
    private FitnessReportResponse fitnessReport;
    private String statusMessage;
}
