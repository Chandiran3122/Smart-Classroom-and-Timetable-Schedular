package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveBalanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.service.FacultyLeaveService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class FacultyLeaveServiceImpl implements FacultyLeaveService {

    private final FacultyLeaveRepository leaveRepository;
    private final FacultyLeaveBalanceRepository balanceRepository;

    public FacultyLeaveServiceImpl(FacultyLeaveRepository leaveRepository, FacultyLeaveBalanceRepository balanceRepository) {
        this.leaveRepository = leaveRepository;
        this.balanceRepository = balanceRepository;
    }

    @Override
    @Transactional
    public LeaveResponseDto submitLeaveRequest(String tenantId, String userId, LeaveRequestDto request) {
        if (request.getStartDate() == null || request.getEndDate() == null) {
            throw new IllegalArgumentException("Start date and end date must not be null");
        }
        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before or equal to end date");
        }

        FacultyLeaveEntity entity = FacultyLeaveEntity.builder()
                .tenantId(tenantId)
                .facultyId(request.getFacultyId())
                .leaveType(request.getLeaveType())
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        FacultyLeaveEntity saved = leaveRepository.save(entity);
        return mapToDto(saved);
    }

    @Override
    @Transactional
    public LeaveResponseDto approveLeaveRequest(String leaveRequestId, String approverUserId) {
        FacultyLeaveEntity entity = leaveRepository.findById(leaveRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + leaveRequestId));

        if (entity.getLeaveStatus() != LeaveStatus.SUBMITTED && entity.getLeaveStatus() != LeaveStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Cannot approve leave request in status: " + entity.getLeaveStatus());
        }

        entity.setLeaveStatus(LeaveStatus.APPROVED);
        entity.setApprovedBy(approverUserId);
        entity.setApprovedAt(LocalDateTime.now());
        entity.setUpdatedBy(approverUserId);

        // Deduct from balance
        FacultyLeaveBalanceEntity balance = balanceRepository.findByFacultyIdAndLeaveType(entity.getFacultyId(), entity.getLeaveType())
                .orElseThrow(() -> new IllegalStateException("Leave balance record missing for faculty: " + entity.getFacultyId()));

        long days = ChronoUnit.DAYS.between(entity.getStartDate(), entity.getEndDate()) + 1;
        if (balance.getRemainingDays() < days) {
            throw new IllegalArgumentException("Insufficient remaining leave days. Requested: " + days + ", Remaining: " + balance.getRemainingDays());
        }

        balance.setUsedDays(balance.getUsedDays() + (int) days);
        balanceRepository.save(balance);

        FacultyLeaveEntity saved = leaveRepository.save(entity);
        return mapToDto(saved);
    }

    @Override
    @Transactional
    public LeaveResponseDto rejectLeaveRequest(String leaveRequestId, String approverUserId) {
        FacultyLeaveEntity entity = leaveRepository.findById(leaveRequestId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + leaveRequestId));

        if (entity.getLeaveStatus() != LeaveStatus.SUBMITTED && entity.getLeaveStatus() != LeaveStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Cannot reject leave request in status: " + entity.getLeaveStatus());
        }

        entity.setLeaveStatus(LeaveStatus.REJECTED);
        entity.setApprovedBy(approverUserId);
        entity.setApprovedAt(LocalDateTime.now());
        entity.setUpdatedBy(approverUserId);

        FacultyLeaveEntity saved = leaveRepository.save(entity);
        return mapToDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveResponseDto> getLeavesByFaculty(String facultyId) {
        return leaveRepository.findByFacultyId(facultyId).stream().map(this::mapToDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveResponseDto> getPendingLeaves(String tenantId) {
        return leaveRepository.findByTenantIdAndLeaveStatus(tenantId, LeaveStatus.SUBMITTED).stream().map(this::mapToDto).toList();
    }

    private LeaveResponseDto mapToDto(FacultyLeaveEntity entity) {
        return LeaveResponseDto.builder()
                .id(entity.getId())
                .tenantId(entity.getTenantId())
                .facultyId(entity.getFacultyId())
                .leaveType(entity.getLeaveType())
                .leaveStatus(entity.getLeaveStatus())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .reason(entity.getReason())
                .approvedBy(entity.getApprovedBy())
                .approvedAt(entity.getApprovedAt())
                .comments(entity.getComments())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
