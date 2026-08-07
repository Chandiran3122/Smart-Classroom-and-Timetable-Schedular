package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.entity.TermType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public class AcademicTermCreateRequest {

    @NotBlank(message = "Academic year ID is required")
    private String academicYearId;

    @NotBlank(message = "Term code is required")
    @Pattern(regexp = "^[A-Z0-9_-]+$", message = "Term code must be uppercase alphanumeric")
    private String code;

    @NotBlank(message = "Term name is required")
    private String name;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    private TermType termType = TermType.ODD;
    private Boolean isCurrent = false;
    private StructureStatus status = StructureStatus.ACTIVE;
    private String description;

    public AcademicTermCreateRequest() {
    }

    public AcademicTermCreateRequest(String academicYearId, String code, String name, LocalDate startDate, LocalDate endDate, TermType termType, Boolean isCurrent, StructureStatus status, String description) {
        this.academicYearId = academicYearId;
        this.code = code;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.termType = termType != null ? termType : TermType.ODD;
        this.isCurrent = isCurrent != null ? isCurrent : false;
        this.status = status != null ? status : StructureStatus.ACTIVE;
        this.description = description;
    }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public TermType getTermType() { return termType; }
    public void setTermType(TermType termType) { this.termType = termType; }

    public Boolean getIsCurrent() { return isCurrent; }
    public void setIsCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
