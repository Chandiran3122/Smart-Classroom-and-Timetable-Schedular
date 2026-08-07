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
public class LaboratoryAvailabilityMatrix {

    private String laboratoryId;
    private String laboratoryCode;
    private String roomId;
    private int capacity;
    private List<RoomAvailabilityResponse> availableSlots;
}
