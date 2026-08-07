package com.smartclassroom.scheduler.modules.infrastructure.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "buildings", uniqueConstraints = {
        @UniqueConstraint(name = "uk_buildings_tenant_code", columnNames = {"tenant_id", "building_code"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class BuildingEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "building_code", nullable = false, length = 50)
    private String buildingCode;

    @Column(name = "building_name", nullable = false, length = 150)
    private String buildingName;

    @Column(name = "campus", length = 100)
    @Builder.Default
    private String campus = "Main Campus";

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "number_of_floors")
    @Builder.Default
    private Integer numberOfFloors = 1;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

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
