package com.smartclassroom.scheduler.modules.faculty.dto.ai;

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
    private String recommendedSlotId;
    private String dayOfWeek;
    private String reason; // e.g. "Minimal gaps on this day"
    private List<String> alternativeSlots;
}
