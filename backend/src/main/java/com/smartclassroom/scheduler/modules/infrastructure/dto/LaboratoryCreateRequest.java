package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaboratoryCreateRequest {

    @NotBlank(message = "Laboratory code is mandatory")
    private String laboratoryCode;

    @NotBlank(message = "Laboratory name is mandatory")
    private String laboratoryName;

    @NotNull(message = "Laboratory type is mandatory")
    private RoomType laboratoryType;

    @NotBlank(message = "Department ID is mandatory")
    private String departmentId;

    @NotBlank(message = "Building ID is mandatory")
    private String buildingId;

    @NotBlank(message = "Room ID is mandatory")
    private String roomId;

    private Integer capacity;
    private String supervisorFacultyId;
    private String safetyLevel;
    private String operatingHours;
    private String status;
}
