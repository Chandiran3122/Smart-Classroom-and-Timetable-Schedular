package com.smartclassroom.scheduler.modules.infrastructure.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuildingCreateRequest {

    @NotBlank(message = "Building code is mandatory")
    private String buildingCode;

    @NotBlank(message = "Building name is mandatory")
    private String buildingName;

    private String campus;
    private String address;
    private Integer numberOfFloors;
    private String description;
    private String status;
}
