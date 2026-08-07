package com.smartclassroom.scheduler.modules.attendance.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.enums.CorrectionStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "attendance_corrections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AttendanceCorrectionEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "attendance_id", nullable = false, length = 36)
    private String attendanceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_status", nullable = false, length = 30)
    private AttendanceStatus requestedStatus;

    @Column(name = "reason", nullable = false, columnDefinition = "TEXT")
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private CorrectionStatus status;

    @Column(name = "faculty_comments", columnDefinition = "TEXT")
    private String facultyComments;

    @Column(name = "hod_comments", columnDefinition = "TEXT")
    private String hodComments;
}
