package com.smartclassroom.scheduler.modules.faculty.dto;

import com.smartclassroom.scheduler.modules.faculty.entity.TeachingPriority;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacultySubjectRequest {

    @NotBlank(message = "Subject ID is mandatory")
    private String subjectId;

    private TeachingPriority teachingPriority;

    private Boolean isQualified;

    private Boolean minQualificationMet;

    private Integer maxTeachingHoursPerWeek;
}
