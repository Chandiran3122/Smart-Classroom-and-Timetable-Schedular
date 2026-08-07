package com.smartclassroom.scheduler.modules.timetable.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ValidationResponse {

    private String timetableId;
    private boolean isValid;
    private int hardViolationCount;
    private int softPenaltyScore;
    private List<String> hardViolationMessages;
    private List<String> softViolationMessages;
    private String summary;
}
