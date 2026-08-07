package com.smartclassroom.scheduler.modules.timetable.dto;

import com.smartclassroom.scheduler.modules.timetable.entity.ConflictType;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ConflictResponse {

    private String id;
    private String timetableId;
    private ConflictType conflictType;
    private ConstraintSeverity severity;
    private String description;
    private int penaltyScore;
    private List<String> entityIds;
    private LocalDateTime detectedAt;
}
