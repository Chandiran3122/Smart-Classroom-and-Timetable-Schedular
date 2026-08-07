package com.smartclassroom.scheduler.modules.faculty.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "faculty_preferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyPreferenceEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false, unique = true, length = 36)
    private String facultyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "preferred_shift", length = 50)
    @Builder.Default
    private TimeSlotPreference preferredShift = TimeSlotPreference.FLEXIBLE;

    @Column(name = "max_consecutive_classes")
    @Builder.Default
    private Integer maxConsecutiveClasses = 3;

    @Column(name = "max_daily_classes")
    @Builder.Default
    private Integer maxDailyClasses = 4;

    @Column(name = "max_continuous_hours")
    @Builder.Default
    private Integer maxContinuousHours = 4;

    @Column(name = "preferred_break_time_json", length = 255)
    private String preferredBreakTimeJson;

    @Column(name = "preferred_classroom_types_json", columnDefinition = "TEXT")
    private String preferredClassroomTypesJson;

    @Column(name = "preferred_laboratory_types_json", columnDefinition = "TEXT")
    private String preferredLaboratoryTypesJson;
}
