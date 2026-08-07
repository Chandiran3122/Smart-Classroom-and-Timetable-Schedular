package com.smartclassroom.scheduler.modules.attendance.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceSource;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceType;
import com.smartclassroom.scheduler.modules.attendance.event.AttendanceMarkedEvent;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceService;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceValidationService;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final AttendanceValidationService validationService;
    private final AttendanceMapper attendanceMapper;
    private final ApplicationEventPublisher eventPublisher;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository,
                                 StudentRepository studentRepository,
                                 TimetableEntryRepository entryRepository,
                                 TimeSlotRepository timeSlotRepository,
                                 AttendanceValidationService validationService,
                                 AttendanceMapper attendanceMapper,
                                 ApplicationEventPublisher eventPublisher) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.entryRepository = entryRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.validationService = validationService;
        this.attendanceMapper = attendanceMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public AttendanceResponse markStudentAttendance(String tenantId, String studentId, AttendanceRequest request) {
        // 1. Validate check-in constraints
        validationService.validateStudentCheckIn(tenantId, studentId, request);

        // 2. Fetch required info to populate entity
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));

        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        TimeSlotEntity timeSlot = timeSlotRepository.findById(entry.getTimeSlotId())
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found: " + entry.getTimeSlotId()));

        // 3. Late Threshold calculation (Default: 10 minutes)
        LocalDateTime checkInTime = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();
        LocalTime checkInLocalTime = checkInTime.toLocalTime();
        LocalTime lateThreshold = timeSlot.getStartTime().plusMinutes(10);

        AttendanceStatus status = checkInLocalTime.isAfter(lateThreshold) ? AttendanceStatus.LATE : AttendanceStatus.PRESENT;

        // 4. Build Entity
        AttendanceEntity entity = AttendanceEntity.builder()
                .tenantId(tenantId)
                .academicYearId(student.getCurrentAcademicYearId())
                .semesterId(student.getSemesterId())
                .departmentId(student.getDepartmentId())
                .programId(student.getProgramId())
                .sectionId(student.getSectionId())
                .batchId(student.getBatchId())
                .studentId(studentId)
                .subjectId(entry.getSubjectId())
                .roomId(entry.getRoomId())
                .timetableEntryId(entry.getId())
                .attendanceType(AttendanceType.STUDENT)
                .attendanceStatus(status)
                .markedBy(studentId)
                .markedTime(checkInTime)
                .attendanceSource(request.getAttendanceSource())
                .deviceFingerprint(request.getDeviceFingerprint())
                .browserFingerprint(request.getBrowserFingerprint())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .remarks(request.getRemarks() != null ? request.getRemarks() : "QR/App Check-in")
                .createdBy(studentId)
                .updatedBy(studentId)
                .build();

        AttendanceEntity saved = attendanceRepository.save(entity);

        // 5. Publish Event
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, saved));

        return attendanceMapper.toDto(saved);
    }

    @Override
    @Transactional
    public AttendanceResponse markAttendanceManual(String tenantId, String adminOrFacultyUserId, String studentId, AttendanceRequest request) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));

        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        LocalDateTime checkInTime = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();

        // Build Entity with Manual Status
        AttendanceEntity entity = AttendanceEntity.builder()
                .tenantId(tenantId)
                .academicYearId(student.getCurrentAcademicYearId())
                .semesterId(student.getSemesterId())
                .departmentId(student.getDepartmentId())
                .programId(student.getProgramId())
                .sectionId(student.getSectionId())
                .batchId(student.getBatchId())
                .studentId(studentId)
                .subjectId(entry.getSubjectId())
                .roomId(entry.getRoomId())
                .timetableEntryId(entry.getId())
                .attendanceType(AttendanceType.STUDENT)
                .attendanceStatus(AttendanceStatus.PRESENT) // Manual mark is usually present, or custom status
                .markedBy(adminOrFacultyUserId)
                .markedTime(checkInTime)
                .attendanceSource(AttendanceSource.MANUAL)
                .remarks(request.getRemarks() != null ? request.getRemarks() : "Manual Override by Instructor/Admin")
                .createdBy(adminOrFacultyUserId)
                .updatedBy(adminOrFacultyUserId)
                .build();

        AttendanceEntity saved = attendanceRepository.save(entity);
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, saved));

        return attendanceMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getStudentAttendanceHistory(String studentId) {
        List<AttendanceEntity> records = attendanceRepository.findByStudentIdAndIsDeletedFalse(studentId);
        return attendanceMapper.toDtoList(records);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getTimetableEntryAttendance(String timetableEntryId) {
        List<AttendanceEntity> records = attendanceRepository.findByTimetableEntryIdAndIsDeletedFalse(timetableEntryId);
        return attendanceMapper.toDtoList(records);
    }
}
