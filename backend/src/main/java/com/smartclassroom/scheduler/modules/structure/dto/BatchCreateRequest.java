package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BatchCreateRequest {

    @NotBlank(message = "Department ID is required")
    private String departmentId;

    @NotBlank(message = "Program ID is required")
    private String programId;

    private String semesterId;
    private String sectionId;

    @NotBlank(message = "Batch code is required")
    private String code;

    @NotBlank(message = "Batch name is required")
    private String name;

    @NotNull(message = "Admission year is required")
    private Integer admissionYear;

    @NotNull(message = "Graduation year is required")
    private Integer graduationYear;

    @Min(value = 1, message = "Max strength must be at least 1")
    private Integer maxStrength = 60;

    private StructureStatus status = StructureStatus.ACTIVE;
    private String description;

    public BatchCreateRequest() {
    }

    public BatchCreateRequest(String departmentId, String programId, String semesterId, String sectionId, String code, String name, Integer admissionYear, Integer graduationYear, Integer maxStrength, StructureStatus status, String description) {
        this.departmentId = departmentId;
        this.programId = programId;
        this.semesterId = semesterId;
        this.sectionId = sectionId;
        this.code = code;
        this.name = name;
        this.admissionYear = admissionYear;
        this.graduationYear = graduationYear;
        this.maxStrength = maxStrength != null ? maxStrength : 60;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.description = description;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getSectionId() { return sectionId; }
    public void setSectionId(String sectionId) { this.sectionId = sectionId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAdmissionYear() { return admissionYear; }
    public void setAdmissionYear(Integer admissionYear) { this.admissionYear = admissionYear; }

    public Integer getGraduationYear() { return graduationYear; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }

    public Integer getMaxStrength() { return maxStrength; }
    public void setMaxStrength(Integer maxStrength) { this.maxStrength = maxStrength; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
