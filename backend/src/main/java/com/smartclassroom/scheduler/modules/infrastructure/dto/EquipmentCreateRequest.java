package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipmentCreateRequest {

    @NotBlank(message = "Asset number is mandatory")
    private String assetNumber;

    private String serialNumber;

    @NotBlank(message = "Equipment name is mandatory")
    private String name;

    @NotNull(message = "Category is mandatory")
    private EquipmentCategory category;

    private LocalDate purchaseDate;
    private LocalDate warrantyExpiryDate;
    private LocalDate lastMaintenanceDate;
    private String assignedRoomId;
    private EquipmentStatus equipmentStatus;
    private String remarks;
}
