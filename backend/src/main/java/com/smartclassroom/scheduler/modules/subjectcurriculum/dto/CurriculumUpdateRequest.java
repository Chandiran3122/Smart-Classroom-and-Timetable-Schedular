package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CurriculumUpdateRequest {

    @Size(min = 2, max = 255)
    private String name;

    @Size(min = 2, max = 100)
    private String academicRegulation;

    private String academicYearId;
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;

    @Min(1)
    private Integer totalCredits;

    private CurriculumStatus status;

    @Size(max = 1000)
    private String description;

    public CurriculumUpdateRequest() {}

    public CurriculumUpdateRequest(String name, String academicRegulation, String academicYearId, LocalDate effectiveFrom, LocalDate effectiveTo, Integer totalCredits, CurriculumStatus status, String description) {
        this.name = name;
        this.academicRegulation = academicRegulation;
        this.academicYearId = academicYearId;
        this.effectiveFrom = effectiveFrom;
        this.effectiveTo = effectiveTo;
        this.totalCredits = totalCredits;
        this.status = status;
        this.description = description;
    }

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
