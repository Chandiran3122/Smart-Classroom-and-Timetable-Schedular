package com.smartclassroom.scheduler.modules.student.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduleSuggestion {
    private int suggestedStudyHours;
    private List<String> suggestedTimeSlots;
    private String rationale;
}
