package com.smartclassroom.scheduler.modules.student.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MentorAssignmentRequest {

    @NotBlank(message = "Faculty ID is mandatory")
    private String facultyId;

    private LocalDate assignedDate;

    private String remarks;
}
