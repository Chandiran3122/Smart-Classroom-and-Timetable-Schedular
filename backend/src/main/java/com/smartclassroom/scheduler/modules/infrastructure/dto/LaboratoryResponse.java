package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaboratoryResponse {

    private String id;
    private String tenantId;
    private String laboratoryCode;
    private String laboratoryName;
    private RoomType laboratoryType;
    private String departmentId;
    private String departmentName;
    private String buildingId;
    private String buildingName;
    private String roomId;
    private String roomCode;
    private Integer capacity;
    private String supervisorFacultyId;
    private String supervisorFacultyName;
    private String safetyLevel;
    private String operatingHours;
    private String status;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
