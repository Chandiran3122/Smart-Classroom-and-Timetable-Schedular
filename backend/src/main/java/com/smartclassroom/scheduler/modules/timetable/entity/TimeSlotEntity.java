package com.smartclassroom.scheduler.modules.timetable.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Table(name = "time_slots", uniqueConstraints = {
        @UniqueConstraint(name = "uk_time_slots_tenant_num_day", columnNames = {"tenant_id", "slot_number", "working_day"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TimeSlotEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "slot_number", nullable = false)
    private Integer slotNumber;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "duration_minutes", nullable = false)
    @Builder.Default
    private Integer durationMinutes = 60;

    @Enumerated(EnumType.STRING)
    @Column(name = "working_day", nullable = false, length = 20)
    private DayOfWeek workingDay;

    @Column(name = "is_break_slot")
    @Builder.Default
    private Boolean isBreakSlot = false;

    @Column(name = "is_lunch_slot")
    @Builder.Default
    private Boolean isLunchSlot = false;

    @Column(name = "status", length = 50)
    @Builder.Default
    private String status = "ACTIVE";
}
