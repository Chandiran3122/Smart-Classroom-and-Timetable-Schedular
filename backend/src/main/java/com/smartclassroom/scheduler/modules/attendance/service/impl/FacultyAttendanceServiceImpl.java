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
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceValidationService;
import com.smartclassroom.scheduler.modules.attendance.service.FacultyAttendanceService;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class FacultyAttendanceServiceImpl implements FacultyAttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final SectionRepository sectionRepository;
    private final AttendanceValidationService validationService;
    private final AttendanceMapper attendanceMapper;
    private final ApplicationEventPublisher eventPublisher;

    public FacultyAttendanceServiceImpl(AttendanceRepository attendanceRepository,
                                        TimetableEntryRepository entryRepository,
                                        TimeSlotRepository timeSlotRepository,
                                        SectionRepository sectionRepository,
                                        AttendanceValidationService validationService,
                                        AttendanceMapper attendanceMapper,
                                        ApplicationEventPublisher eventPublisher) {
        this.attendanceRepository = attendanceRepository;
        this.entryRepository = entryRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.sectionRepository = sectionRepository;
        this.validationService = validationService;
        this.attendanceMapper = attendanceMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public AttendanceResponse recordFacultyCheckIn(String tenantId, String facultyId, AttendanceRequest request) {
        request.setRemarks("FACULTY_CHECK_IN");
        validationService.validateFacultyCheckIn(tenantId, facultyId, request);

        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        TimeSlotEntity timeSlot = timeSlotRepository.findById(entry.getTimeSlotId())
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found: " + entry.getTimeSlotId()));

        SectionEntity section = sectionRepository.findById(entry.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found: " + entry.getSectionId()));

        LocalDateTime now = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();
        LocalTime nowTime = now.toLocalTime();
        LocalTime lateLimit = timeSlot.getStartTime().plusMinutes(10); // 10 minutes grace period for faculty check-in

        AttendanceStatus status = nowTime.isAfter(lateLimit) ? AttendanceStatus.LATE : AttendanceStatus.PRESENT;

        AttendanceEntity entity = AttendanceEntity.builder()
                .tenantId(tenantId)
                .academicYearId(section.getAcademicYearId())
                .semesterId(section.getSemesterId())
                .departmentId(section.getDepartmentId())
                .programId(section.getProgramId())
                .sectionId(section.getId())
                .facultyId(facultyId)
                .subjectId(entry.getSubjectId())
                .roomId(entry.getRoomId())
                .timetableEntryId(entry.getId())
                .attendanceType(AttendanceType.FACULTY)
                .attendanceStatus(status)
                .markedBy(facultyId)
                .markedTime(now)
                .attendanceSource(request.getAttendanceSource())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .deviceFingerprint(request.getDeviceFingerprint())
                .browserFingerprint(request.getBrowserFingerprint())
                .remarks("FACULTY_CHECK_IN")
                .createdBy(facultyId)
                .updatedBy(facultyId)
                .build();

        AttendanceEntity saved = attendanceRepository.save(entity);
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, saved));

        return attendanceMapper.toDto(saved);
    }

    @Override
    @Transactional
    public AttendanceResponse recordFacultyCheckOut(String tenantId, String facultyId, AttendanceRequest request) {
        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        SectionEntity section = sectionRepository.findById(entry.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found: " + entry.getSectionId()));

        LocalDateTime now = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();

        AttendanceEntity entity = AttendanceEntity.builder()
                .tenantId(tenantId)
                .academicYearId(section.getAcademicYearId())
                .semesterId(section.getSemesterId())
                .departmentId(section.getDepartmentId())
                .programId(section.getProgramId())
                .sectionId(section.getId())
                .facultyId(facultyId)
                .subjectId(entry.getSubjectId())
                .roomId(entry.getRoomId())
                .timetableEntryId(entry.getId())
                .attendanceType(AttendanceType.FACULTY)
                .attendanceStatus(AttendanceStatus.PRESENT)
                .markedBy(facultyId)
                .markedTime(now)
                .attendanceSource(request.getAttendanceSource())
                .remarks("FACULTY_CHECK_OUT")
                .createdBy(facultyId)
                .updatedBy(facultyId)
                .build();

        AttendanceEntity saved = attendanceRepository.save(entity);
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, saved));

        return attendanceMapper.toDto(saved);
    }

    @Override
    @Transactional
    public AttendanceResponse recordLectureStart(String tenantId, String facultyId, AttendanceRequest request) {
        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        SectionEntity section = sectionRepository.findById(entry.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found: " + entry.getSectionId()));

        LocalDateTime now = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();

        AttendanceEntity entity = AttendanceEntity.builder()
                .tenantId(tenantId)
                .academicYearId(section.getAcademicYearId())
                .semesterId(section.getSemesterId())
                .departmentId(section.getDepartmentId())
                .programId(section.getProgramId())
                .sectionId(section.getId())
                .facultyId(facultyId)
                .subjectId(entry.getSubjectId())
                .roomId(entry.getRoomId())
                .timetableEntryId(entry.getId())
                .attendanceType(AttendanceType.FACULTY)
                .attendanceStatus(AttendanceStatus.PRESENT)
                .markedBy(facultyId)
                .markedTime(now)
                .attendanceSource(request.getAttendanceSource())
                .remarks("LECTURE_START")
                .createdBy(facultyId)
                .updatedBy(facultyId)
                .build();

        AttendanceEntity saved = attendanceRepository.save(entity);
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, saved));

        return attendanceMapper.toDto(saved);
    }

    @Override
    @Transactional
    public AttendanceResponse recordLectureEnd(String tenantId, String facultyId, AttendanceRequest request) {
        TimetableEntryEntity entry = entryRepository.findById(request.getTimetableEntryId())
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + request.getTimetableEntryId()));

        SectionEntity section = sectionRepository.findById(entry.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found: " + entry.getSectionId()));

        LocalDateTime now = request.getMarkedTime() != null ? request.getMarkedTime() : LocalDateTime.now();

        AttendanceEntity entity = AttendanceEntity.builder()
                .tenantId(tenantId)
                .academicYearId(section.getAcademicYearId())
                .semesterId(section.getSemesterId())
                .departmentId(section.getDepartmentId())
                .programId(section.getProgramId())
                .sectionId(section.getId())
                .facultyId(facultyId)
                .subjectId(entry.getSubjectId())
                .roomId(entry.getRoomId())
                .timetableEntryId(entry.getId())
                .attendanceType(AttendanceType.FACULTY)
                .attendanceStatus(AttendanceStatus.PRESENT)
                .markedBy(facultyId)
                .markedTime(now)
                .attendanceSource(request.getAttendanceSource())
                .remarks("LECTURE_END")
                .createdBy(facultyId)
                .updatedBy(facultyId)
                .build();

        AttendanceEntity saved = attendanceRepository.save(entity);
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, saved));

        return attendanceMapper.toDto(saved);
    }
}
