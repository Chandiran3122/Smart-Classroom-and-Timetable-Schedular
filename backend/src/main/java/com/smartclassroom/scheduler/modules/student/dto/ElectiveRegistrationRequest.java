package com.smartclassroom.scheduler.modules.student.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ElectiveRegistrationRequest {

    @NotBlank(message = "Curriculum ID is mandatory")
    private String curriculumId;

    @NotBlank(message = "Elective group ID is mandatory")
    private String electiveGroupId;

    @NotBlank(message = "Subject ID is mandatory")
    private String subjectId;

    private Integer preferencePriority;

    private String remarks;
}
