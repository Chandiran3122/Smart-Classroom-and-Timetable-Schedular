package com.smartclassroom.scheduler.modules.timetable.dto;

import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import lombok.Data;

@Data
public class TimetableSearchRequest {
    private String semesterId;
    private String departmentId;
    private String sectionId;
    private TimetableStatus status;
    private int page = 0;
    private int size = 20;
}
