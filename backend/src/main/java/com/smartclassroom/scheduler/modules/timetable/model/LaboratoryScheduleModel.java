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
public class LaboratoryScheduleModel {

    private String laboratoryId;
    private String laboratoryCode;
    private String roomId;
    private List<TimetableEntryResponse> entries;
}
