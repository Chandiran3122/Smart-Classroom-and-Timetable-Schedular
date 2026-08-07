package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;

import java.time.LocalDate;

public class SemesterUpdateRequest {

    private String name;
    private Integer duration;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer maxCredits;
    private Integer minCredits;
    private StructureStatus status;
    private Integer displayOrder;
    private String description;

    public SemesterUpdateRequest() {
    }

    public SemesterUpdateRequest(String name, Integer duration, LocalDate startDate, LocalDate endDate, Integer maxCredits, Integer minCredits, StructureStatus status, Integer displayOrder, String description) {
        this.name = name;
        this.duration = duration;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxCredits = maxCredits;
        this.minCredits = minCredits;
        this.status = status;
        this.displayOrder = displayOrder;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getMaxCredits() { return maxCredits; }
    public void setMaxCredits(Integer maxCredits) { this.maxCredits = maxCredits; }

    public Integer getMinCredits() { return minCredits; }
    public void setMinCredits(Integer minCredits) { this.minCredits = minCredits; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
