package com.smartclassroom.scheduler.modules.leave.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DynamicRegenerationRequestDto {

    private String timetableId;
    private LocalDate targetDate;
    private boolean autoAssignSubstitutes;
    private boolean autoReassignRooms;
}
