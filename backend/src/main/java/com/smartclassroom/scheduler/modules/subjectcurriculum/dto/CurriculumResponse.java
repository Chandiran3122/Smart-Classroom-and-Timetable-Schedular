package com.smartclassroom.scheduler.modules.subjectcurriculum.dto;

import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class CurriculumResponse {

    private String id;
    private String tenantId;
    private String departmentId;
    private String departmentName;
    private String programId;
    private String programName;
    private String code;
    private String name;
    private String academicRegulation;
    private String academicYearId;
    private String academicYearName;
    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
    private Integer totalCredits;
    private CurriculumStatus status;
    private Integer versionNumber;
    private String description;
    private List<CurriculumSubjectResponse> subjects;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CurriculumResponse() {}

    public CurriculumResponse(String id, String tenantId, String departmentId, String departmentName, String programId, String programName, String code, String name, String academicRegulation, String academicYearId, String academicYearName, LocalDate effectiveFrom, LocalDate effectiveTo, Integer totalCredits, CurriculumStatus status, Integer versionNumber, String description, List<CurriculumSubjectResponse> subjects, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.programId = programId;
        this.programName = programName;
        this.code = code;
        this.name = name;
        this.academicRegulation = academicRegulation;
        this.academicYearId = academicYearId;
        this.academicYearName = academicYearName;
        this.effectiveFrom = effectiveFrom;
        this.effectiveTo = effectiveTo;
        this.totalCredits = totalCredits;
        this.status = status;
        this.versionNumber = versionNumber;
        this.description = description;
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

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getProgramId() { return programId; }
    public void setProgramId(String programId) { this.programId = programId; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAcademicRegulation() { return academicRegulation; }
    public void setAcademicRegulation(String academicRegulation) { this.academicRegulation = academicRegulation; }

    public String getAcademicYearId() { return academicYearId; }
    public void setAcademicYearId(String academicYearId) { this.academicYearId = academicYearId; }

    public String getAcademicYearName() { return academicYearName; }
    public void setAcademicYearName(String academicYearName) { this.academicYearName = academicYearName; }

    public LocalDate getEffectiveFrom() { return effectiveFrom; }
    public void setEffectiveFrom(LocalDate effectiveFrom) { this.effectiveFrom = effectiveFrom; }

    public LocalDate getEffectiveTo() { return effectiveTo; }
    public void setEffectiveTo(LocalDate effectiveTo) { this.effectiveTo = effectiveTo; }

    public Integer getTotalCredits() { return totalCredits; }
    public void setTotalCredits(Integer totalCredits) { this.totalCredits = totalCredits; }

    public CurriculumStatus getStatus() { return status; }
    public void setStatus(CurriculumStatus status) { this.status = status; }

    public Integer getVersionNumber() { return versionNumber; }
    public void setVersionNumber(Integer versionNumber) { this.versionNumber = versionNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<CurriculumSubjectResponse> getSubjects() { return subjects; }
    public void setSubjects(List<CurriculumSubjectResponse> subjects) { this.subjects = subjects; }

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
