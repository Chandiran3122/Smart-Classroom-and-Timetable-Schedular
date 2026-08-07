package com.smartclassroom.scheduler.modules.infrastructure.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "laboratories", uniqueConstraints = {
        @UniqueConstraint(name = "uk_labs_tenant_code", columnNames = {"tenant_id", "laboratory_code"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class LaboratoryEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "laboratory_code", nullable = false, length = 50)
    private String laboratoryCode;

    @Column(name = "laboratory_name", nullable = false, length = 150)
    private String laboratoryName;

    @Enumerated(EnumType.STRING)
    @Column(name = "laboratory_type", nullable = false, length = 50)
    private RoomType laboratoryType;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "building_id", nullable = false, length = 36)
    private String buildingId;

    @Column(name = "room_id", nullable = false, length = 36)
    private String roomId;

    @Column(name = "capacity")
    @Builder.Default
    private Integer capacity = 30;

    @Column(name = "supervisor_faculty_id", length = 36)
    private String supervisorFacultyId;

    @Column(name = "safety_level", length = 50)
    @Builder.Default
    private String safetyLevel = "STANDARD";

    @Column(name = "operating_hours", length = 100)
    private String operatingHours;

    @Column(name = "status", length = 50)
    @Builder.Default
    private String status = "ACTIVE";

    public void markDeleted(String userId) {
        this.isDeleted = true;
        this.deletedAt = java.time.LocalDateTime.now();
        this.deletedBy = userId;
    }

    public void restore() {
        this.isDeleted = false;
        this.deletedAt = null;
        this.deletedBy = null;
    }
}
