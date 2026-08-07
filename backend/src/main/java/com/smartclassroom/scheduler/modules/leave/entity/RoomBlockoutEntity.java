package com.smartclassroom.scheduler.modules.leave.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import com.smartclassroom.scheduler.modules.leave.enums.BlockoutReason;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "room_unavailability_blockouts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class RoomBlockoutEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "room_id")
    private String roomId;

    @Column(name = "laboratory_id")
    private String laboratoryId;

    @Enumerated(EnumType.STRING)
    @Column(name = "blockout_reason", nullable = false)
    @Builder.Default
    private BlockoutReason blockoutReason = BlockoutReason.MAINTENANCE;

    @Column(name = "start_date_time", nullable = false)
    private LocalDateTime startDateTime;

    @Column(name = "end_date_time", nullable = false)
    private LocalDateTime endDateTime;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;
}
