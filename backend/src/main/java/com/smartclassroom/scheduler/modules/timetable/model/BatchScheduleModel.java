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
public class BatchScheduleModel {

    private String batchId;
    private String batchCode;
    private String sectionId;
    private int batchSize;
    private List<TimetableEntryResponse> entries;
}
