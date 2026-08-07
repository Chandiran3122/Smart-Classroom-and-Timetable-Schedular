package com.smartclassroom.scheduler.service.leave;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveBalanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.service.FacultyLeaveService;
import com.smartclassroom.scheduler.modules.leave.service.impl.FacultyLeaveServiceImpl;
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
class FacultyLeaveServiceTest {

    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private FacultyLeaveBalanceRepository balanceRepository;

    private FacultyLeaveService leaveService;

    @BeforeEach
    void setUp() {
        leaveService = new FacultyLeaveServiceImpl(leaveRepository, balanceRepository);
    }

    @Test
    @DisplayName("Should submit leave request successfully with SUBMITTED status")
    void submitLeaveRequest_Success() {
        LeaveRequestDto req = LeaveRequestDto.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(2))
                .reason("Attending IEEE Conference")
                .build();

        FacultyLeaveEntity entity = FacultyLeaveEntity.builder()
                .id("leave-1")
                .tenantId("tenant-1")
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(req.getStartDate())
                .endDate(req.getEndDate())
                .build();

        when(leaveRepository.save(any())).thenReturn(entity);

        LeaveResponseDto response = leaveService.submitLeaveRequest("tenant-1", "user-1", req);

        assertNotNull(response);
        assertEquals(LeaveStatus.SUBMITTED, response.getLeaveStatus());
    }

    @Test
    @DisplayName("Should approve pending leave request")
    void approveLeaveRequest_Success() {
        FacultyLeaveEntity entity = FacultyLeaveEntity.builder()
                .id("leave-1")
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now())
                .build();

        FacultyLeaveBalanceEntity balance = FacultyLeaveBalanceEntity.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .allocatedDays(10)
                .usedDays(2)
                .build();

        when(leaveRepository.findById("leave-1")).thenReturn(Optional.of(entity));
        when(balanceRepository.findByFacultyIdAndLeaveType("FAC-1", LeaveType.CASUAL)).thenReturn(Optional.of(balance));
        when(leaveRepository.save(any())).thenReturn(entity);

        LeaveResponseDto response = leaveService.approveLeaveRequest("leave-1", "approver-1");

        assertNotNull(response);
        assertEquals(LeaveStatus.APPROVED, response.getLeaveStatus());
    }
}
