package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveApprovalDTO;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveBalanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.service.ApprovalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class ApprovalServiceImpl implements ApprovalService {

    private final FacultyLeaveRepository leaveRepository;
    private final FacultyLeaveBalanceRepository balanceRepository;
    private final org.springframework.context.ApplicationEventPublisher eventPublisher;

    public ApprovalServiceImpl(FacultyLeaveRepository leaveRepository, 
                               FacultyLeaveBalanceRepository balanceRepository,
                               org.springframework.context.ApplicationEventPublisher eventPublisher) {
        this.leaveRepository = leaveRepository;
        this.balanceRepository = balanceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public LeaveResponseDto processApproval(String userId, LeaveApprovalDTO approval) {
        FacultyLeaveEntity entity = leaveRepository.findById(approval.getLeaveRequestId())
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + approval.getLeaveRequestId()));

        // Workflow state machine transition checks
        if (entity.getLeaveStatus() != LeaveStatus.SUBMITTED && entity.getLeaveStatus() != LeaveStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Cannot approve/reject leave request in status: " + entity.getLeaveStatus());
        }

        entity.setLeaveStatus(approval.getStatus());
        entity.setApprovedBy(userId);
        entity.setApprovedAt(LocalDateTime.now());
        entity.setComments(approval.getComments());
        entity.setUpdatedBy(userId);

        if (approval.getStatus() == LeaveStatus.APPROVED) {
            // Deduct from balance
            FacultyLeaveBalanceEntity balance = balanceRepository.findByFacultyIdAndLeaveType(entity.getFacultyId(), entity.getLeaveType())
                    .orElseThrow(() -> new IllegalStateException("Leave balance record missing for faculty: " + entity.getFacultyId()));

            long days = ChronoUnit.DAYS.between(entity.getStartDate(), entity.getEndDate()) + 1;
            if (balance.getRemainingDays() < days) {
                throw new IllegalArgumentException("Insufficient remaining leave days. Requested: " + days + ", Remaining: " + balance.getRemainingDays());
            }

            balance.setUsedDays(balance.getUsedDays() + (int) days);
            balanceRepository.save(balance);
        }

        FacultyLeaveEntity saved = leaveRepository.save(entity);
        LeaveResponseDto dto = mapToDto(saved);
        if (saved.getLeaveStatus() == LeaveStatus.APPROVED) {
            eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.LeaveApprovedEvent(saved.getId(), dto));
        } else if (saved.getLeaveStatus() == LeaveStatus.REJECTED) {
            eventPublisher.publishEvent(new com.smartclassroom.scheduler.modules.leave.event.LeaveRejectedEvent(saved.getId(), dto));
        }
        return dto;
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
