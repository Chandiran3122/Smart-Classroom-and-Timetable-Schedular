package com.smartclassroom.scheduler.modules.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentAvailabilityModel {

    private String studentId;
    private List<BlockedSlot> blockedSlots;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BlockedSlot {
        private DayOfWeek dayOfWeek;
        private LocalTime startTime;
        private LocalTime endTime;
        private String reason;
    }
}
