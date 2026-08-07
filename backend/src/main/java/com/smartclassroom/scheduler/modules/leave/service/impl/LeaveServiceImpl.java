package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveBalanceResponse;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveBalanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.service.LeaveService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final FacultyLeaveRepository leaveRepository;
    private final FacultyLeaveBalanceRepository balanceRepository;
    private final org.springframework.context.ApplicationEventPublisher eventPublisher;

    public LeaveServiceImpl(FacultyLeaveRepository leaveRepository, 
                            FacultyLeaveBalanceRepository balanceRepository,
                            org.springframework.context.ApplicationEventPublisher eventPublisher) {
        this.leaveRepository = leaveRepository;
        this.balanceRepository = balanceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public LeaveResponseDto applyLeave(String tenantId, String userId, LeaveRequestDto request) {
        if (request.getStartDate() == null || request.getEndDate() == null) {
            throw new IllegalArgumentException("Start date and end date must not be null");
        }

        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new IllegalArgumentException("Start date must be before or equal to end date");
        }

        // Overlap checks
        List<FacultyLeaveEntity> overlappingLeaves = leaveRepository.findByFacultyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                request.getFacultyId(), request.getEndDate(), request.getStartDate());
        boolean hasOverlap = overlappingLeaves.stream()
                .anyMatch(l -> l.getLeaveStatus() != LeaveStatus.REJECTED 
                            && l.getLeaveStatus() != LeaveStatus.CANCELLED 
                            && l.getLeaveStatus() != LeaveStatus.EXPIRED);
        if (hasOverlap) {
            throw new IllegalArgumentException("Faculty already has an active leave request in the specified date range");
        }

        // Validate leave balance
        FacultyLeaveBalanceEntity balance = balanceRepository.findByFacultyIdAndLeaveType(request.getFacultyId(), request.getLeaveType())
                .orElseGet(() -> {
                    // Create default balance if none exists
                    FacultyLeaveBalanceEntity newBalance = FacultyLeaveBalanceEntity.builder()
                            .tenantId(tenantId)
                            .facultyId(request.getFacultyId())
                            .leaveType(request.getLeaveType())
                            .allocatedDays(15)
                            .usedDays(0)
                            .createdBy(userId)
                            .updatedBy(userId)
                            .build();
                    return balanceRepository.save(newBalance);
                });

        if (balance.getRemainingDays() <= 0) {
            throw new IllegalArgumentException("Insufficient leave balance for type: " + request.getLeaveType());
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
        LeaveResponseDto response = mapToDto(saved);
        eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.LeaveSubmittedEvent(saved.getId(), response));
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveBalanceResponse> getLeaveBalances(String facultyId) {
        return balanceRepository.findByFacultyId(facultyId).stream().map(b -> LeaveBalanceResponse.builder()
                .facultyId(b.getFacultyId())
                .leaveType(b.getLeaveType())
                .allocatedDays(b.getAllocatedDays())
                .usedDays(b.getUsedDays())
                .remainingDays(b.getRemainingDays())
                .build()).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LeaveResponseDto getLeaveDetails(String leaveId) {
        FacultyLeaveEntity entity = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + leaveId));
        return mapToDto(entity);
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
