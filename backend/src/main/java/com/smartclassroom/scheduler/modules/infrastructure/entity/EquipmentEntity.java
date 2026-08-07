package com.smartclassroom.scheduler.modules.infrastructure.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "equipments", uniqueConstraints = {
        @UniqueConstraint(name = "uk_equip_tenant_asset", columnNames = {"tenant_id", "asset_number"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class EquipmentEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "asset_number", nullable = false, length = 50)
    private String assetNumber;

    @Column(name = "serial_number", length = 100)
    private String serialNumber;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 50)
    private EquipmentCategory category;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(name = "warranty_expiry_date")
    private LocalDate warrantyExpiryDate;

    @Column(name = "last_maintenance_date")
    private LocalDate lastMaintenanceDate;

    @Column(name = "assigned_room_id", length = 36)
    private String assignedRoomId;

    @Enumerated(EnumType.STRING)
    @Column(name = "equipment_status", length = 50)
    @Builder.Default
    private EquipmentStatus equipmentStatus = EquipmentStatus.OPERATIONAL;

    @Column(name = "remarks", length = 255)
    private String remarks;
}
