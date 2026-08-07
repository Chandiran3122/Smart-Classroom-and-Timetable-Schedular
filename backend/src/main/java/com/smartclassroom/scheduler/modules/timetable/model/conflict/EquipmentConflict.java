package com.smartclassroom.scheduler.modules.timetable.model.conflict;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Detected when a subject requires specific equipment unavailable in the assigned room. */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipmentConflict {
    private String roomId;
    private String roomCode;
    private String subjectId;
    private String subjectCode;
    private String requiredEquipmentCategory;
    private String description;
    private int penaltyScore;
}
