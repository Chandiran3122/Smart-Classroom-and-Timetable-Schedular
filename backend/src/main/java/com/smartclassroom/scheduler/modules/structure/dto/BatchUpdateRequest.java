package com.smartclassroom.scheduler.modules.structure.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;

public class BatchUpdateRequest {

    private String name;
    private Integer graduationYear;
    private Integer maxStrength;
    private StructureStatus status;
    private String description;

    public BatchUpdateRequest() {
    }

    public BatchUpdateRequest(String name, Integer graduationYear, Integer maxStrength, StructureStatus status, String description) {
        this.name = name;
        this.graduationYear = graduationYear;
        this.maxStrength = maxStrength;
        this.status = status;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getGraduationYear() { return graduationYear; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }

    public Integer getMaxStrength() { return maxStrength; }
    public void setMaxStrength(Integer maxStrength) { this.maxStrength = maxStrength; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
