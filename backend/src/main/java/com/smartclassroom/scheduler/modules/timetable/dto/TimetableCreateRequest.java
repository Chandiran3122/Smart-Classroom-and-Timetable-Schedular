package com.smartclassroom.scheduler.modules.timetable.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TimetableCreateRequest {

    @NotBlank
    private String academicYearId;

    @NotBlank
    private String academicTermId;

    @NotBlank
    private String departmentId;

    @NotBlank
    private String programId;

    @NotBlank
    private String semesterId;

    private String sectionId;
    private String batchId;
    private String description;
}
