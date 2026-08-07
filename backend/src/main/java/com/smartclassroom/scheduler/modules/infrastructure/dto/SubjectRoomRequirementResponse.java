package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRoomRequirementResponse {

    private String id;
    private String tenantId;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private RoomType requiredRoomType;
    private Boolean requiresLaboratory;
    private EquipmentCategory requiredEquipmentCategory;
    private Integer minSeatingCapacity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
