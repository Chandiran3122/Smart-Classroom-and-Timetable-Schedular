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
public class RoomCapacityMatrix {

    private String buildingId;
    private String buildingName;
    private int totalRooms;
    private int totalCapacity;
    private List<RoomSummary> roomSummaries;
}
