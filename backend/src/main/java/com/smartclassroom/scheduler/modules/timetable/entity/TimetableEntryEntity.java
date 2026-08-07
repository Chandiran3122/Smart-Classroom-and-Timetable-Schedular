package com.smartclassroom.scheduler.modules.timetable.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.DayOfWeek;

@Entity
@Table(name = "timetable_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TimetableEntryEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "timetable_id", nullable = false, length = 36)
    private String timetableId;

    @Enumerated(EnumType.STRING)
    @Column(name = "day_of_week", nullable = false, length = 20)
    private DayOfWeek dayOfWeek;

    @Column(name = "time_slot_id", nullable = false, length = 36)
    private String timeSlotId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Column(name = "faculty_id", nullable = false, length = 36)
    private String facultyId;

    @Column(name = "section_id", nullable = false, length = 36)
    private String sectionId;

    @Column(name = "batch_id", length = 36)
    private String batchId;

    @Column(name = "room_id", nullable = false, length = 36)
    private String roomId;

    @Column(name = "laboratory_id", length = 36)
    private String laboratoryId;

    @Column(name = "duration_minutes")
    @Builder.Default
    private Integer durationMinutes = 60;

    @Enumerated(EnumType.STRING)
    @Column(name = "entry_type", length = 50)
    @Builder.Default
    private EntryType entryType = EntryType.LECTURE;

    @Column(name = "priority")
    @Builder.Default
    private Integer priority = 1;
}
