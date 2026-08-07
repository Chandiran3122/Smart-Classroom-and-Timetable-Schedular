package com.smartclassroom.scheduler.modules.infrastructure.dto;

import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRoomRequirementRequest {

    @NotBlank(message = "Subject ID is mandatory")
    private String subjectId;

    @NotNull(message = "Required room type is mandatory")
    private RoomType requiredRoomType;

    private Boolean requiresLaboratory;
    private EquipmentCategory requiredEquipmentCategory;
    private Integer minSeatingCapacity;
}
