package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaboratoryUpdateRequest {

    private String laboratoryName;
    private RoomType laboratoryType;
    private Integer capacity;
    private String supervisorFacultyId;
    private String safetyLevel;
    private String operatingHours;
    private String status;
}
