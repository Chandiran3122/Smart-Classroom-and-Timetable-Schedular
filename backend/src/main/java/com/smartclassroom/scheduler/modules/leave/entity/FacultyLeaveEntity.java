package com.smartclassroom.scheduler.modules.leave.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "faculty_leave_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyLeaveEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false)
    private String facultyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "leave_type", nullable = false)
    @Builder.Default
    private LeaveType leaveType = LeaveType.CASUAL;

    @Enumerated(EnumType.STRING)
    @Column(name = "leave_status", nullable = false)
    @Builder.Default
    private LeaveStatus leaveStatus = LeaveStatus.SUBMITTED;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "reason", columnDefinition = "TEXT")
    private String reason;

    @Column(name = "approved_by")
    private String approvedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;
}
