package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import jakarta.validation.constraints.Min;

public class SectionUpdateRequest {

    private String name;

    @Min(value = 1, message = "Maximum capacity must be at least 1")
    private Integer maxCapacity;

    private StructureStatus status;
    private String description;

    public SectionUpdateRequest() {
    }

    public SectionUpdateRequest(String name, Integer maxCapacity, StructureStatus status, String description) {
        this.name = name;
        this.maxCapacity = maxCapacity;
        this.status = status;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
