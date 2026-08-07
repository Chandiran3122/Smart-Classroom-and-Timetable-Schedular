package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentResponse {

    private String id;
    private String tenantId;
    private String assetNumber;
    private String serialNumber;
    private String name;
    private EquipmentCategory category;
    private LocalDate purchaseDate;
    private LocalDate warrantyExpiryDate;
    private LocalDate lastMaintenanceDate;
    private String assignedRoomId;
    private String assignedRoomCode;
    private EquipmentStatus equipmentStatus;
    private String remarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
