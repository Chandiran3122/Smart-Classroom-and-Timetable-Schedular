package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomStatus;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomCreateRequest {

    @NotBlank(message = "Building ID is mandatory")
    private String buildingId;

    @NotBlank(message = "Room code is mandatory")
    private String roomCode;

    @NotBlank(message = "Room number is mandatory")
    private String roomNumber;

    private String roomName;
    private Integer floor;

    @NotNull(message = "Room type is mandatory")
    private RoomType roomType;

    private String departmentId;

    @NotNull(message = "Capacity is mandatory")
    @Min(value = 1, message = "Capacity must be at least 1")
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
