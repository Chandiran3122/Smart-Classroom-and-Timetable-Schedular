package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.QualificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultyQualificationRequest {

    @NotNull(message = "Qualification type is mandatory")
    private QualificationType qualificationType;

    @NotBlank(message = "Degree name is mandatory")
    private String degreeName;

    @NotBlank(message = "Institution name is mandatory")
    private String institutionName;

    @NotNull(message = "Year of passing is mandatory")
    private Integer yearOfPassing;

    private String specialization;

    private String gradeOrGpa;

    private String documentUrl;
}
