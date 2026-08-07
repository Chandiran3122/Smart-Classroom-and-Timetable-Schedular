package com.smartclassroom.scheduler.modules.infrastructure.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "room_maintenances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class RoomMaintenanceEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "room_id", nullable = false, length = 36)
    private String roomId;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "maintenance_status", length = 50)
    @Builder.Default
    private MaintenanceStatus maintenanceStatus = MaintenanceStatus.SCHEDULED;

    @Column(name = "priority", length = 20)
    @Builder.Default
    private String priority = "NORMAL";
}
