package com.smartclassroom.scheduler.modules.infrastructure.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "subject_room_requirements", uniqueConstraints = {
        @UniqueConstraint(name = "uk_srr_tenant_subj", columnNames = {"tenant_id", "subject_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class SubjectRoomRequirementEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Enumerated(EnumType.STRING)
    @Column(name = "required_room_type", nullable = false, length = 50)
    @Builder.Default
    private RoomType requiredRoomType = RoomType.CLASSROOM;

    @Column(name = "requires_laboratory")
    @Builder.Default
    private Boolean requiresLaboratory = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "required_equipment_category", length = 50)
    private EquipmentCategory requiredEquipmentCategory;

    @Column(name = "min_seating_capacity")
    @Builder.Default
    private Integer minSeatingCapacity = 30;
}
