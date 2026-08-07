package com.smartclassroom.scheduler.modules.student.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "announcements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AnnouncementEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "announcement_type", nullable = false, length = 50)
    private String announcementType; // UNIVERSITY, DEPARTMENT, FACULTY, CLASS

    @Column(name = "target_department_id", length = 36)
    private String targetDepartmentId;

    @Column(name = "target_program_id", length = 36)
    private String targetProgramId;

    @Column(name = "target_section_id", length = 36)
    private String targetSectionId;

    @Column(name = "faculty_id", length = 36)
    private String facultyId;

    @Column(name = "is_pinned", nullable = false)
    @Builder.Default
    private Boolean isPinned = false;
}
