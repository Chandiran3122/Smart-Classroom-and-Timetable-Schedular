package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomUpdateRequest {

    private String roomName;
    private Integer floor;
    private RoomType roomType;
    private String departmentId;
    private Integer capacity;
    private RoomStatus currentStatus;
    private Boolean isAirConditioned;
    private Boolean isSmartClassroom;
    private Boolean isProjectorAvailable;
    private Boolean isWhiteboardAvailable;
    private Boolean isInternetAvailable;
    private Boolean isPowerBackup;
    private Boolean isAccessibilitySupport;
    private String description;
}
