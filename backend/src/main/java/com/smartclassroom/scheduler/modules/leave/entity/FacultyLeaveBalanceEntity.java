package com.smartclassroom.scheduler.modules.leave.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "faculty_leave_balances", uniqueConstraints = {
        @UniqueConstraint(name = "uk_faculty_leave_type", columnNames = {"tenant_id", "faculty_id", "leave_type"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FacultyLeaveBalanceEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "faculty_id", nullable = false)
    private String facultyId;

    @Enumerated(EnumType.STRING)
    @Column(name = "leave_type", nullable = false)
    private LeaveType leaveType;

    @Column(name = "allocated_days", nullable = false)
    @Builder.Default
    private Integer allocatedDays = 0;

    @Column(name = "used_days", nullable = false)
    @Builder.Default
    private Integer usedDays = 0;

    public int getRemainingDays() {
        return Math.max(0, allocatedDays - usedDays);
    }
}
