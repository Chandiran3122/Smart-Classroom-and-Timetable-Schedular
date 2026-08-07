package com.smartclassroom.scheduler.modules.admin.dto;

import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearStatus;

import java.time.LocalDate;

public class AcademicYearUpdateRequest {

    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isCurrent;
    private AcademicYearStatus status;

    public AcademicYearUpdateRequest() {
    }

    public AcademicYearUpdateRequest(String name, LocalDate startDate, LocalDate endDate, Boolean isCurrent, AcademicYearStatus status) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCurrent = isCurrent;
        this.status = status;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Boolean getIsCurrent() { return isCurrent; }
    public void setIsCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; }

    public AcademicYearStatus getStatus() { return status; }
    public void setStatus(AcademicYearStatus status) { this.status = status; }
}
