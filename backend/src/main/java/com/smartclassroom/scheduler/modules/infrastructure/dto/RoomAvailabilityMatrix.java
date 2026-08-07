package com.smartclassroom.scheduler.modules.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomAvailabilityMatrix {

    private String roomId;
    private String roomCode;
    private List<RoomAvailabilityResponse> availableSlots;
    private List<RoomMaintenanceResponse> scheduledMaintenances;
}
