package com.smartclassroom.scheduler.modules.infrastructure.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "rooms", uniqueConstraints = {
        @UniqueConstraint(name = "uk_rooms_tenant_code", columnNames = {"tenant_id", "room_code"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class RoomEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "building_id", nullable = false, length = 36)
    private String buildingId;

    @Column(name = "room_code", nullable = false, length = 50)
    private String roomCode;

    @Column(name = "room_number", nullable = false, length = 50)
    private String roomNumber;

    @Column(name = "room_name", length = 150)
    private String roomName;

    @Column(name = "floor")
    @Builder.Default
    private Integer floor = 1;

    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false, length = 50)
    @Builder.Default
    private RoomType roomType = RoomType.CLASSROOM;

    @Column(name = "department_id", length = 36)
    private String departmentId;

    @Column(name = "capacity", nullable = false)
    @Builder.Default
    private Integer capacity = 30;

    @Enumerated(EnumType.STRING)
    @Column(name = "current_status", length = 50)
    @Builder.Default
    private RoomStatus currentStatus = RoomStatus.AVAILABLE;

    @Column(name = "is_air_conditioned")
    @Builder.Default
    private Boolean isAirConditioned = false;

    @Column(name = "is_smart_classroom")
    @Builder.Default
    private Boolean isSmartClassroom = false;

    @Column(name = "is_projector_available")
    @Builder.Default
    private Boolean isProjectorAvailable = false;

    @Column(name = "is_whiteboard_available")
    @Builder.Default
    private Boolean isWhiteboardAvailable = true;

    @Column(name = "is_internet_available")
    @Builder.Default
    private Boolean isInternetAvailable = true;

    @Column(name = "is_power_backup")
    @Builder.Default
    private Boolean isPowerBackup = true;

    @Column(name = "is_accessibility_support")
    @Builder.Default
    private Boolean isAccessibilitySupport = false;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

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
