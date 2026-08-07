package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.MaintenanceStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomMaintenanceResponse {

    private String id;
    private String tenantId;
    private String roomId;
    private String roomCode;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private MaintenanceStatus maintenanceStatus;
    private String priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
