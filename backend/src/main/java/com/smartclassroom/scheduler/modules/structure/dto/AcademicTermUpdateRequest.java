package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.entity.TermType;

import java.time.LocalDate;

public class AcademicTermUpdateRequest {

    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private TermType termType;
    private Boolean isCurrent;
    private StructureStatus status;
    private String description;

    public AcademicTermUpdateRequest() {
    }

    public AcademicTermUpdateRequest(String name, LocalDate startDate, LocalDate endDate, TermType termType, Boolean isCurrent, StructureStatus status, String description) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.termType = termType;
        this.isCurrent = isCurrent;
        this.status = status;
        this.description = description;
    }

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
