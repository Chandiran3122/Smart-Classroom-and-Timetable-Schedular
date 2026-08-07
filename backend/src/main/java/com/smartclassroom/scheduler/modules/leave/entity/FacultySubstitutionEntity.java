package com.smartclassroom.scheduler.modules.leave.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import com.smartclassroom.scheduler.modules.leave.enums.SubstitutionStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "faculty_substitutions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultySubstitutionEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "leave_request_id", nullable = false)
    private String leaveRequestId;

    @Column(name = "timetable_entry_id", nullable = false)
    private String timetableEntryId;

    @Column(name = "original_faculty_id", nullable = false)
    private String originalFacultyId;

    @Column(name = "substitute_faculty_id", nullable = false)
    private String substituteFacultyId;

    @Column(name = "substitution_date", nullable = false)
    private LocalDate substitutionDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private SubstitutionStatus status = SubstitutionStatus.PROPOSED;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
