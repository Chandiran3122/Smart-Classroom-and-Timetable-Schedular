package com.smartclassroom.scheduler.modules.programcourse.dto;

import com.smartclassroom.scheduler.modules.programcourse.entity.CourseType;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;

import java.time.LocalDateTime;

public class CourseResponse {
    private String id;
    private String tenantId;
    private String departmentId;
    private String departmentName;
    private String programId;
    private String programName;
    private String code;
    private String name;
    private String shortName;
    private Integer credits;
    private CourseType courseType;
    private Integer theoryHours;
    private Integer practicalHours;
    private Integer tutorialHours;
    private String description;
    private ProgramCourseStatus status;
    private Boolean isDeleted;
    private LocalDateTime deletedAt;
    private String deletedBy;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CourseResponse() {
    }

    public CourseResponse(String id, String tenantId, String departmentId, String departmentName, String programId, String programName, String code, String name, String shortName, Integer credits, CourseType courseType, Integer theoryHours, Integer practicalHours, Integer tutorialHours, String description, ProgramCourseStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.programId = programId;
        this.programName = programName;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.credits = credits;
        this.courseType = courseType;
        this.theoryHours = theoryHours;
        this.practicalHours = practicalHours;
        this.tutorialHours = tutorialHours;
        this.description = description;
        this.status = status;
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

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public CourseType getCourseType() { return courseType; }
    public void setCourseType(CourseType courseType) { this.courseType = courseType; }

    public Integer getTheoryHours() { return theoryHours; }
    public void setTheoryHours(Integer theoryHours) { this.theoryHours = theoryHours; }

    public Integer getPracticalHours() { return practicalHours; }
    public void setPracticalHours(Integer practicalHours) { this.practicalHours = practicalHours; }

    public Integer getTutorialHours() { return tutorialHours; }
    public void setTutorialHours(Integer tutorialHours) { this.tutorialHours = tutorialHours; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ProgramCourseStatus getStatus() { return status; }
    public void setStatus(ProgramCourseStatus status) { this.status = status; }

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
