package com.smartclassroom.scheduler.modules.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuildingUpdateRequest {

    private String buildingName;
    private String campus;
    private String address;
    private Integer numberOfFloors;
    private String description;
    private String status;
}
