package com.smartclassroom.scheduler.modules.admin.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "academic_years")
public class AcademicYearEntity {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String code;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "is_current", nullable = false)
    private Boolean isCurrent = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private AcademicYearStatus status = AcademicYearStatus.PLANNED;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public AcademicYearEntity() {
    }

    public AcademicYearEntity(String id, String tenantId, String name, String code, LocalDate startDate, LocalDate endDate, Boolean isCurrent, AcademicYearStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.tenantId = tenantId;
        this.name = name;
        this.code = code;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isCurrent = isCurrent != null ? isCurrent : false;
        this.status = status != null ? status : AcademicYearStatus.PLANNED;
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

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Boolean getIsCurrent() { return isCurrent; }
    public void setIsCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; }

    public AcademicYearStatus getStatus() { return status; }
    public void setStatus(AcademicYearStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static AcademicYearEntityBuilder builder() {
        return new AcademicYearEntityBuilder();
    }

    public static class AcademicYearEntityBuilder {
        private String id;
        private String tenantId;
        private String name;
        private String code;
        private LocalDate startDate;
        private LocalDate endDate;
        private Boolean isCurrent = false;
        private AcademicYearStatus status = AcademicYearStatus.PLANNED;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public AcademicYearEntityBuilder id(String id) { this.id = id; return this; }
        public AcademicYearEntityBuilder tenantId(String tenantId) { this.tenantId = tenantId; return this; }
        public AcademicYearEntityBuilder name(String name) { this.name = name; return this; }
        public AcademicYearEntityBuilder code(String code) { this.code = code; return this; }
        public AcademicYearEntityBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public AcademicYearEntityBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public AcademicYearEntityBuilder isCurrent(Boolean isCurrent) { this.isCurrent = isCurrent; return this; }
        public AcademicYearEntityBuilder status(AcademicYearStatus status) { this.status = status; return this; }
        public AcademicYearEntityBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public AcademicYearEntityBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public AcademicYearEntity build() {
            return new AcademicYearEntity(id, tenantId, name, code, startDate, endDate, isCurrent, status, createdAt, updatedAt);
        }
    }
}
