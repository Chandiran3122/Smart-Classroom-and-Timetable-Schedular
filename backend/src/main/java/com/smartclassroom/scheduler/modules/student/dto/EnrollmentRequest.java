package com.smartclassroom.scheduler.modules.student.dto;

import com.smartclassroom.scheduler.modules.student.entity.EnrollmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentRequest {

    @NotBlank(message = "Program ID is mandatory")
    private String programId;

    @NotBlank(message = "Semester ID is mandatory")
    private String semesterId;

    private String sectionId;

    private String batchId;

    @NotBlank(message = "Academic year ID is mandatory")
    private String academicYearId;

    @NotNull(message = "Enrollment date is mandatory")
    private LocalDate enrollmentDate;

    private EnrollmentStatus enrollmentStatus;

    private Integer registeredCredits;

    private String remarks;
}
