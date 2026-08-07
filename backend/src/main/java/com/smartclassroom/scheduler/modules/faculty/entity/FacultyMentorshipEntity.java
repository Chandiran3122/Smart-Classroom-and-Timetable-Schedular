package com.smartclassroom.scheduler.modules.faculty.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "faculty_mentorships")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyMentorshipEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false, length = 36)
    private String facultyId;

    @Column(name = "batch_id", length = 36)
    private String batchId;

    @Column(name = "section_id", length = 36)
    private String sectionId;

    @Column(name = "max_mentees")
    @Builder.Default
    private Integer maxMentees = 30;

    @Column(name = "current_mentees")
    @Builder.Default
    private Integer currentMentees = 0;

    @Column(name = "status", length = 50)
    @Builder.Default
    private String status = "ACTIVE";
}
