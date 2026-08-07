package com.smartclassroom.scheduler.service.leave;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveApprovalDTO;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveBalanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.service.ApprovalService;
import com.smartclassroom.scheduler.modules.leave.service.impl.ApprovalServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ApprovalServiceTest {

    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private FacultyLeaveBalanceRepository balanceRepository;
    @Mock private org.springframework.context.ApplicationEventPublisher eventPublisher;

    private ApprovalService approvalService;

    @BeforeEach
    void setUp() {
        approvalService = new ApprovalServiceImpl(leaveRepository, balanceRepository, eventPublisher);
    }

    @Test
    @DisplayName("Should approve leave and deduct allocated days from balance")
    void processApproval_Approve_Success() {
        FacultyLeaveEntity leave = FacultyLeaveEntity.builder()
                .id("leave-1")
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(LocalDate.of(2026, 7, 24))
                .endDate(LocalDate.of(2026, 7, 24)) // 1 day
                .build();

        FacultyLeaveBalanceEntity balance = FacultyLeaveBalanceEntity.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .allocatedDays(10)
                .usedDays(0)
                .build();

        when(leaveRepository.findById("leave-1")).thenReturn(Optional.of(leave));
        when(balanceRepository.findByFacultyIdAndLeaveType("FAC-1", LeaveType.CASUAL)).thenReturn(Optional.of(balance));
        when(leaveRepository.save(any())).thenReturn(leave);

        LeaveApprovalDTO approval = LeaveApprovalDTO.builder()
                .leaveRequestId("leave-1")
                .status(LeaveStatus.APPROVED)
                .comments("Approved")
                .build();

        LeaveResponseDto result = approvalService.processApproval("approver-1", approval);

        assertNotNull(result);
        assertEquals(LeaveStatus.APPROVED, result.getLeaveStatus());
        assertEquals(1, balance.getUsedDays());
    }
}
