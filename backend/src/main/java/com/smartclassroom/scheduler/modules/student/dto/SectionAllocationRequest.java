package com.smartclassroom.scheduler.modules.student.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SectionAllocationRequest {

    @NotBlank(message = "Section ID is mandatory")
    private String sectionId;

    private String remarks;
}
