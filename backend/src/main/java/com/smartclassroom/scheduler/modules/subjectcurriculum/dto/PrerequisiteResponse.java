package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.PrerequisiteType;

import java.time.LocalDateTime;

public class PrerequisiteResponse {

    private String id;
    private String tenantId;
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private String prerequisiteSubjectId;
    private String prerequisiteSubjectCode;
    private String prerequisiteSubjectName;
    private PrerequisiteType prerequisiteType;
    private String minimumGrade;
    private Boolean isMandatory;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PrerequisiteResponse() {}

    public PrerequisiteResponse(String id, String tenantId, String subjectId, String subjectCode, String subjectName, String prerequisiteSubjectId, String prerequisiteSubjectCode, String prerequisiteSubjectName, PrerequisiteType prerequisiteType, String minimumGrade, Boolean isMandatory, String description, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.subjectId = subjectId;
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.prerequisiteSubjectId = prerequisiteSubjectId;
        this.prerequisiteSubjectCode = prerequisiteSubjectCode;
        this.prerequisiteSubjectName = prerequisiteSubjectName;
        this.prerequisiteType = prerequisiteType;
        this.minimumGrade = minimumGrade;
        this.isMandatory = isMandatory;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getSubjectId() { return subjectId; }
    public void setSubjectId(String subjectId) { this.subjectId = subjectId; }

    public String getSubjectCode() { return subjectCode; }
    public void setSubjectCode(String subjectCode) { this.subjectCode = subjectCode; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public String getPrerequisiteSubjectId() { return prerequisiteSubjectId; }
    public void setPrerequisiteSubjectId(String prerequisiteSubjectId) { this.prerequisiteSubjectId = prerequisiteSubjectId; }

    public String getPrerequisiteSubjectCode() { return prerequisiteSubjectCode; }
    public void setPrerequisiteSubjectCode(String prerequisiteSubjectCode) { this.prerequisiteSubjectCode = prerequisiteSubjectCode; }

    public String getPrerequisiteSubjectName() { return prerequisiteSubjectName; }
    public void setPrerequisiteSubjectName(String prerequisiteSubjectName) { this.prerequisiteSubjectName = prerequisiteSubjectName; }

    public PrerequisiteType getPrerequisiteType() { return prerequisiteType; }
    public void setPrerequisiteType(PrerequisiteType prerequisiteType) { this.prerequisiteType = prerequisiteType; }

    public String getMinimumGrade() { return minimumGrade; }
    public void setMinimumGrade(String minimumGrade) { this.minimumGrade = minimumGrade; }

    public Boolean getIsMandatory() { return isMandatory; }
    public void setIsMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
