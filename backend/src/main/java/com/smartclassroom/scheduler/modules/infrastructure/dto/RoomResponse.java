package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {

    private String id;
    private String tenantId;
    private String buildingId;
    private String buildingName;
    private String roomCode;
    private String roomNumber;
    private String roomName;
    private Integer floor;
    private RoomType roomType;
    private String departmentId;
    private String departmentName;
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
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
