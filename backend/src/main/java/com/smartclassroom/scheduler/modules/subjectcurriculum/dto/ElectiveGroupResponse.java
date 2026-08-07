package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveType;

import java.time.LocalDateTime;
import java.util.List;

public class ElectiveGroupResponse {

    private String id;
    private String tenantId;
    private String curriculumId;
    private String curriculumName;
    private String semesterId;
    private String semesterName;
    private String code;
    private String name;
    private ElectiveType electiveType;
    private Integer minimumSelection;
    private Integer maximumSelection;
    private Integer totalCredits;
    private String description;
    private StructureStatus status;
    private List<SubjectSummary> subjects;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ElectiveGroupResponse() {}

    public ElectiveGroupResponse(String id, String tenantId, String curriculumId, String curriculumName, String semesterId, String semesterName, String code, String name, ElectiveType electiveType, Integer minimumSelection, Integer maximumSelection, Integer totalCredits, String description, StructureStatus status, List<SubjectSummary> subjects, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.curriculumId = curriculumId;
        this.curriculumName = curriculumName;
        this.semesterId = semesterId;
        this.semesterName = semesterName;
        this.code = code;
        this.name = name;
        this.electiveType = electiveType;
        this.minimumSelection = minimumSelection;
        this.maximumSelection = maximumSelection;
        this.totalCredits = totalCredits;
        this.description = description;
        this.status = status;
        this.subjects = subjects;
        this.isDeleted = isDeleted;
        this.deletedAt = deletedAt;
        this.deletedBy = deletedBy;
        this.version = version;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getCurriculumId() { return curriculumId; }
    public void setCurriculumId(String curriculumId) { this.curriculumId = curriculumId; }

    public String getCurriculumName() { return curriculumName; }
    public void setCurriculumName(String curriculumName) { this.curriculumName = curriculumName; }

    public String getSemesterId() { return semesterId; }
    public void setSemesterId(String semesterId) { this.semesterId = semesterId; }

    public String getSemesterName() { return semesterName; }
    public void setSemesterName(String semesterName) { this.semesterName = semesterName; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ElectiveType getElectiveType() { return electiveType; }
    public void setElectiveType(ElectiveType electiveType) { this.electiveType = electiveType; }

    public Integer getMinimumSelection() { return minimumSelection; }
    public void setMinimumSelection(Integer minimumSelection) { this.minimumSelection = minimumSelection; }

    public Integer getMaximumSelection() { return maximumSelection; }
    public void setMaximumSelection(Integer maximumSelection) { this.maximumSelection = maximumSelection; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public StructureStatus getStatus() { return status; }
    public void setStatus(StructureStatus status) { this.status = status; }

    public List<SubjectSummary> getSubjects() { return subjects; }
    public void setSubjects(List<SubjectSummary> subjects) { this.subjects = subjects; }

    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    public String getDeletedBy() { return deletedBy; }
    public void setDeletedBy(String deletedBy) { this.deletedBy = deletedBy; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
