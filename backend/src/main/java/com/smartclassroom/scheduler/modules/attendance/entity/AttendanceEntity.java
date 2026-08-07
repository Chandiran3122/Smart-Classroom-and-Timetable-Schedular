package com.smartclassroom.scheduler.modules.attendance.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceSource;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AttendanceEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "academic_year_id", nullable = false, length = 36)
    private String academicYearId;

    @Column(name = "semester_id", nullable = false, length = 36)
    private String semesterId;

    @Column(name = "department_id", nullable = false, length = 36)
    private String departmentId;

    @Column(name = "program_id", nullable = false, length = 36)
    private String programId;

    @Column(name = "section_id", nullable = false, length = 36)
    private String sectionId;

    @Column(name = "batch_id", length = 36)
    private String batchId;

    @Column(name = "student_id", length = 36)
    private String studentId;

    @Column(name = "faculty_id", length = 36)
    private String facultyId;

    @Column(name = "subject_id", nullable = false, length = 36)
    private String subjectId;

    @Column(name = "room_id", nullable = false, length = 36)
    private String roomId;

    @Column(name = "timetable_entry_id", nullable = false, length = 36)
    private String timetableEntryId;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_type", nullable = false, length = 30)
    private AttendanceType attendanceType;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_status", nullable = false, length = 30)
    private AttendanceStatus attendanceStatus;

    @Column(name = "marked_by", nullable = false, length = 36)
    private String markedBy;

    @Column(name = "marked_time", nullable = false)
    private LocalDateTime markedTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_source", nullable = false, length = 30)
    private AttendanceSource attendanceSource;

    @Column(name = "device_fingerprint")
    private String deviceFingerprint;

    @Column(name = "browser_fingerprint")
    private String browserFingerprint;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "remarks")
    private String remarks;
}
