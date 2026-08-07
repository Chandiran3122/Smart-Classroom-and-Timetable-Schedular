package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomSummary {

    private String id;
    private String roomCode;
    private String roomNumber;
    private String buildingId;
    private String buildingName;
    private RoomType roomType;
    private Integer capacity;
    private RoomStatus currentStatus;
}
