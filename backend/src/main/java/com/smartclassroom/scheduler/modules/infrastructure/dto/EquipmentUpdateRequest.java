package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentUpdateRequest {

    private String name;
    private EquipmentCategory category;
    private LocalDate purchaseDate;
    private LocalDate warrantyExpiryDate;
    private LocalDate lastMaintenanceDate;
    private String assignedRoomId;
    private EquipmentStatus equipmentStatus;
    private String remarks;
}
