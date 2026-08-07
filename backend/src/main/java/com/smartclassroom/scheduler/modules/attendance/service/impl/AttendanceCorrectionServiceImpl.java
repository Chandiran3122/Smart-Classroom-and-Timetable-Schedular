package com.smartclassroom.scheduler.modules.attendance.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceCorrectionRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceCorrectionEntity;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.CorrectionStatus;
import com.smartclassroom.scheduler.modules.attendance.event.AttendanceApprovedEvent;
import com.smartclassroom.scheduler.modules.attendance.event.AttendanceCorrectedEvent;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceCorrectionRepository;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceCorrectionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AttendanceCorrectionServiceImpl implements AttendanceCorrectionService {

    private final AttendanceCorrectionRepository correctionRepository;
    private final AttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;
    private final ApplicationEventPublisher eventPublisher;

    public AttendanceCorrectionServiceImpl(AttendanceCorrectionRepository correctionRepository,
                                           AttendanceRepository attendanceRepository,
                                           AttendanceMapper attendanceMapper,
                                           ApplicationEventPublisher eventPublisher) {
        this.correctionRepository = correctionRepository;
        this.attendanceRepository = attendanceRepository;
        this.attendanceMapper = attendanceMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public AttendanceResponse submitCorrectionRequest(String tenantId, String userId, AttendanceCorrectionRequest request) {
        AttendanceEntity attendance = attendanceRepository.findById(request.getAttendanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found: " + request.getAttendanceId()));

        AttendanceCorrectionEntity entity = AttendanceCorrectionEntity.builder()
                .tenantId(tenantId)
                .attendanceId(request.getAttendanceId())
                .requestedStatus(request.getRequestedStatus())
                .reason(request.getReason())
                .status(CorrectionStatus.PENDING_FACULTY)
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        AttendanceCorrectionEntity saved = correctionRepository.save(entity);
        eventPublisher.publishEvent(new AttendanceCorrectedEvent(this, saved));

        return attendanceMapper.toDto(attendance);
    }

    @Override
    @Transactional
    public AttendanceResponse approveCorrectionByFaculty(String tenantId, String facultyUserId, String correctionId, String comments) {
        AttendanceCorrectionEntity correction = correctionRepository.findById(correctionId)
                .orElseThrow(() -> new ResourceNotFoundException("Correction request not found: " + correctionId));

        if (correction.getStatus() != CorrectionStatus.PENDING_FACULTY) {
            throw new IllegalStateException("Correction request is not pending faculty approval.");
        }

        correction.setStatus(CorrectionStatus.PENDING_HOD);
        correction.setFacultyComments(comments);
        correction.setUpdatedBy(facultyUserId);
        correctionRepository.save(correction);

        AttendanceEntity attendance = attendanceRepository.findById(correction.getAttendanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found."));

        return attendanceMapper.toDto(attendance);
    }

    @Override
    @Transactional
    public AttendanceResponse approveCorrectionByHOD(String tenantId, String hodUserId, String correctionId, String comments) {
        AttendanceCorrectionEntity correction = correctionRepository.findById(correctionId)
                .orElseThrow(() -> new ResourceNotFoundException("Correction request not found: " + correctionId));

        if (correction.getStatus() != CorrectionStatus.PENDING_HOD) {
            throw new IllegalStateException("Correction request is not pending HOD approval.");
        }

        correction.setStatus(CorrectionStatus.APPROVED);
        correction.setHodComments(comments);
        correction.setUpdatedBy(hodUserId);
        correctionRepository.save(correction);

        // Update target attendance status
        AttendanceEntity attendance = attendanceRepository.findById(correction.getAttendanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found."));
        attendance.setAttendanceStatus(correction.getRequestedStatus());
        attendance.setUpdatedBy(hodUserId);
        attendanceRepository.save(attendance);

        eventPublisher.publishEvent(new AttendanceApprovedEvent(this, correction));

        return attendanceMapper.toDto(attendance);
    }

    @Override
    @Transactional
    public AttendanceResponse rejectCorrection(String tenantId, String userId, String correctionId, String comments) {
        AttendanceCorrectionEntity correction = correctionRepository.findById(correctionId)
                .orElseThrow(() -> new ResourceNotFoundException("Correction request not found: " + correctionId));

        correction.setStatus(CorrectionStatus.REJECTED);
        correction.setHodComments(comments);
        correction.setUpdatedBy(userId);
        correctionRepository.save(correction);

        AttendanceEntity attendance = attendanceRepository.findById(correction.getAttendanceId())
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found."));

        return attendanceMapper.toDto(attendance);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getPendingCorrections(String tenantId, CorrectionStatus status) {
        List<AttendanceCorrectionEntity> list = correctionRepository.findByTenantIdAndStatusAndIsDeletedFalse(tenantId, status);
        List<String> attendanceIds = list.stream().map(AttendanceCorrectionEntity::getAttendanceId).toList();
        List<AttendanceEntity> attendances = attendanceRepository.findAllById(attendanceIds);
        return attendanceMapper.toDtoList(attendances);
    }
}
