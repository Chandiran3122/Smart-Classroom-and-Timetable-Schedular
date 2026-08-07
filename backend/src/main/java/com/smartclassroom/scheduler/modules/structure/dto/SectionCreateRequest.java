package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class SectionCreateRequest {

    @NotBlank(message = "Department ID is required")
    private String departmentId;

    @NotBlank(message = "Program ID is required")
    private String programId;

    @NotBlank(message = "Semester ID is required")
    private String semesterId;

    private String academicYearId;

    @NotBlank(message = "Section code is required")
    @Pattern(regexp = "^[A-Z0-9_-]+$", message = "Section code must be uppercase alphanumeric")
    private String code;

    @NotBlank(message = "Section name is required")
    private String name;

    @Min(value = 1, message = "Maximum capacity must be at least 1")
    private Integer maxCapacity = 60;

    private StructureStatus status = StructureStatus.ACTIVE;
    private String description;

    public SectionCreateRequest() {
    }

    public SectionCreateRequest(String departmentId, String programId, String semesterId, String academicYearId, String code, String name, Integer maxCapacity, StructureStatus status, String description) {
        this.departmentId = departmentId;
        this.programId = programId;
        this.semesterId = semesterId;
        this.academicYearId = academicYearId;
        this.code = code;
        this.name = name;
        this.maxCapacity = maxCapacity != null ? maxCapacity : 60;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.description = description;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
