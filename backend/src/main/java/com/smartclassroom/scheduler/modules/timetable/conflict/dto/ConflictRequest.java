package com.smartclassroom.scheduler.modules.timetable.conflict.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConflictRequest {

    private String timetableId;
    private String entryId;
    private boolean isIncrementalScan;
}
