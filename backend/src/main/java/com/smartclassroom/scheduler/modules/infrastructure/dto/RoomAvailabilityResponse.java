package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.AvailabilitySlotType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomAvailabilityResponse {

    private String id;
    private String tenantId;
    private String roomId;
    private String roomCode;
    private DayOfWeek dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private AvailabilitySlotType slotType;
    private Boolean isRecurring;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
