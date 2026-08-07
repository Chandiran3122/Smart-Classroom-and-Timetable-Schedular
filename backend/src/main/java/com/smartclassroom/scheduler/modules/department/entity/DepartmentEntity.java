package com.smartclassroom.scheduler.modules.department.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "departments")
public class DepartmentEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "short_name", length = 50)
    private String shortName;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "department_type", nullable = false, length = 50)
    private DepartmentType departmentType = DepartmentType.ACADEMIC;

    @Column(name = "school_name", length = 100)
    private String schoolName;

    @Column(name = "hod_user_id", length = 36)
    private String hodUserId;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "contact_phone", length = 50)
    private String contactPhone;

    @Column(name = "office_location")
    private String officeLocation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DepartmentStatus status = DepartmentStatus.ACTIVE;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @Column(name = "deleted_by", length = 36)
    private String deletedBy;

    @Column(name = "created_by", length = 36)
    private String createdBy;

    @Column(name = "updated_by", length = 36)
    private String updatedBy;

    @Version
    @Column(nullable = false)
    private Long version = 0L;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public DepartmentEntity() {
    }

    public DepartmentEntity(String id, String tenantId, String code, String name, String shortName, String description, DepartmentType departmentType, String schoolName, String hodUserId, String contactEmail, String contactPhone, String officeLocation, DepartmentStatus status, Boolean isDeleted, LocalDateTime deletedAt, String deletedBy, String createdBy, String updatedBy, Long version, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.code = code;
        this.name = name;
        this.shortName = shortName;
        this.description = description;
        this.departmentType = departmentType != null ? departmentType : DepartmentType.ACADEMIC;
        this.schoolName = schoolName;
        this.hodUserId = hodUserId;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.officeLocation = officeLocation;
        this.status = status != null ? status : DepartmentStatus.ACTIVE;
        this.isDeleted = isDeleted != null ? isDeleted : false;
        this.deletedAt = deletedAt;
        this.deletedBy = deletedBy;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
        this.version = version != null ? version : 0L;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public DepartmentType getDepartmentType() { return departmentType; }
    public void setDepartmentType(DepartmentType departmentType) { this.departmentType = departmentType; }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    public String getHodUserId() { return hodUserId; }
    public void setHodUserId(String hodUserId) { this.hodUserId = hodUserId; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public String getOfficeLocation() { return officeLocation; }
    public void setOfficeLocation(String officeLocation) { this.officeLocation = officeLocation; }

    public DepartmentStatus getStatus() { return status; }
    public void setStatus(DepartmentStatus status) { this.status = status; }

    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }

    public LocalDateTime getDeletedAt() { return deletedAt; }
    public void setDeletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; }

    public String getDeletedBy() { return deletedBy; }
    public void setDeletedBy(String deletedBy) { this.deletedBy = deletedBy; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public void markDeleted(String userId) {
        this.isDeleted = true;
        this.deletedAt = LocalDateTime.now();
        this.deletedBy = userId;
    }

    public void restore() {
        this.isDeleted = false;
        this.deletedAt = null;
        this.deletedBy = null;
    }

    public static DepartmentEntityBuilder builder() {
        return new DepartmentEntityBuilder();
    }

    public static class DepartmentEntityBuilder {
        private String id;
        private String tenantId;
        private String code;
        private String name;
        private String shortName;
        private String description;
        private DepartmentType departmentType = DepartmentType.ACADEMIC;
        private String schoolName;
        private String hodUserId;
        private String contactEmail;
        private String contactPhone;
        private String officeLocation;
        private DepartmentStatus status = DepartmentStatus.ACTIVE;
        private Boolean isDeleted = false;
        private LocalDateTime deletedAt;
        private String deletedBy;
        private String createdBy;
        private String updatedBy;
        private Long version = 0L;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public DepartmentEntityBuilder id(String id) { this.id = id; return this; }
        public DepartmentEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public DepartmentEntityBuilder code(String code) { this.code = code; return this; }
        public DepartmentEntityBuilder name(String name) { this.name = name; return this; }
        public DepartmentEntityBuilder shortName(String shortName) { this.shortName = shortName; return this; }
        public DepartmentEntityBuilder description(String description) { this.description = description; return this; }
        public DepartmentEntityBuilder departmentType(DepartmentType departmentType) { this.departmentType = departmentType; return this; }
        public DepartmentEntityBuilder schoolName(String schoolName) { this.schoolName = schoolName; return this; }
        public DepartmentEntityBuilder hodUserId(String hodUserId) { this.hodUserId = hodUserId; return this; }
        public DepartmentEntityBuilder contactEmail(String contactEmail) { this.contactEmail = contactEmail; return this; }
        public DepartmentEntityBuilder contactPhone(String contactPhone) { this.contactPhone = contactPhone; return this; }
        public DepartmentEntityBuilder officeLocation(String officeLocation) { this.officeLocation = officeLocation; return this; }
        public DepartmentEntityBuilder status(DepartmentStatus status) { this.status = status; return this; }
        public DepartmentEntityBuilder isDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; return this; }
        public DepartmentEntityBuilder deletedAt(LocalDateTime deletedAt) { this.deletedAt = deletedAt; return this; }
        public DepartmentEntityBuilder deletedBy(String deletedBy) { this.deletedBy = deletedBy; return this; }
        public DepartmentEntityBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public DepartmentEntityBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public DepartmentEntityBuilder version(Long version) { this.version = version; return this; }
        public DepartmentEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DepartmentEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public DepartmentEntity build() {
            return new DepartmentEntity(id, tenantId, code, name, shortName, description, departmentType, schoolName, hodUserId, contactEmail, contactPhone, officeLocation, status, isDeleted, deletedAt, deletedBy, createdBy, updatedBy, version, createdAt, updatedAt);
        }
    }
}
