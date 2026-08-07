package com.smartclassroom.scheduler.modules.timetable.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "timetables")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TimetableEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "academic_year_id", nullable = false, length = 36)
    private String academicYearId;

    @Column(name = "academic_term_id", nullable = false, length = 36)
    private String academicTermId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "semester_id", nullable = false, length = 36)
    private String semesterId;

    @Column(name = "section_id", length = 36)
    private String sectionId;

    @Column(name = "batch_id", length = 36)
    private String batchId;

    @Column(name = "version_number")
    @Builder.Default
    private Integer versionNumber = 1;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 50)
    @Builder.Default
    private TimetableStatus status = TimetableStatus.DRAFT;

    @Column(name = "generation_date", nullable = false)
    @Builder.Default
    private LocalDateTime generationDate = LocalDateTime.now();

    @Column(name = "generated_by", length = 36)
    private String generatedBy;

    @Column(name = "is_published")
    @Builder.Default
    private Boolean isPublished = false;

    @Column(name = "is_locked")
    @Builder.Default
    private Boolean isLocked = false;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    public void markDeleted(String userId) {
        this.isDeleted = true;
        this.deletedAt = LocalDateTime.now();
        this.deletedBy = userId;
    }

    public void restore() {
        this.isDeleted = false;
        this.deletedAt = null;
        this.deletedBy = null;
    }
}
