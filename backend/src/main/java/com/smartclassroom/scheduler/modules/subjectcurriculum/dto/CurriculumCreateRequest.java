package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CurriculumCreateRequest {

    @NotBlank
    private String departmentId;

    @NotBlank
    private String programId;

    @NotBlank
    @Size(min = 2, max = 50)
    private String code;

    @NotBlank
    @Size(min = 2, max = 255)
    private String name;

    @NotBlank
    @Size(min = 2, max = 100)
    private String academicRegulation;

    private String academicYearId;

    @NotNull
    private LocalDate effectiveFrom;

    private LocalDate effectiveTo;

    @NotNull
    @Min(1)
    private Integer totalCredits = 160;

    private CurriculumStatus status = CurriculumStatus.ACTIVE;

    @Size(max = 1000)
    private String description;

    public CurriculumCreateRequest() {}

    public CurriculumCreateRequest(String departmentId, String programId, String code, String name, String academicRegulation, String academicYearId, LocalDate effectiveFrom, LocalDate effectiveTo, Integer totalCredits, CurriculumStatus status, String description) {
        this.departmentId = departmentId;
        this.programId = programId;
        this.code = code;
        this.name = name;
        this.academicRegulation = academicRegulation;
        this.academicYearId = academicYearId;
        this.effectiveFrom = effectiveFrom;
        this.effectiveTo = effectiveTo;
        this.totalCredits = totalCredits != null ? totalCredits : 160;
        this.status = status != null ? status : CurriculumStatus.ACTIVE;
        this.description = description;
    }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAcademicRegulation() { return academicRegulation; }
    public void setAcademicRegulation(String academicRegulation) { this.academicRegulation = academicRegulation; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public LocalDate getEffectiveFrom() { return effectiveFrom; }
    public void setEffectiveFrom(LocalDate effectiveFrom) { this.effectiveFrom = effectiveFrom; }

    public LocalDate getEffectiveTo() { return effectiveTo; }
    public void setEffectiveTo(LocalDate effectiveTo) { this.effectiveTo = effectiveTo; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public CurriculumStatus getStatus() { return status; }
    public void setStatus(CurriculumStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
