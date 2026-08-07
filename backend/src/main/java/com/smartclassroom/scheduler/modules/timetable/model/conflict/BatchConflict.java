package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when a batch has two classes scheduled at the same slot. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BatchConflict {
    private String batchId;
    private String batchCode;
    private String dayOfWeek;
    private String timeSlotId;
    private String entryIdA;
    private String entryIdB;
    private String description;
    private int penaltyScore;
}
