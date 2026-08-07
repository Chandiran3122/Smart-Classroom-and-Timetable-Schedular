package com.smartclassroom.scheduler.modules.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuildingResponse {

    private String id;
    private String tenantId;
    private String buildingCode;
    private String buildingName;
    private String campus;
    private String address;
    private Integer numberOfFloors;
    private String description;
    private String status;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
