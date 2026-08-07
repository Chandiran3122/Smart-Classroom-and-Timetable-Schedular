package com.smartclassroom.scheduler.service.leave;

import com.smartclassroom.scheduler.modules.leave.dto.LeaveBalanceResponse;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveBalanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.leave.service.LeaveService;
import com.smartclassroom.scheduler.modules.leave.service.impl.LeaveServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LeaveServiceTest {

    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private FacultyLeaveBalanceRepository balanceRepository;
    @Mock private org.springframework.context.ApplicationEventPublisher eventPublisher;

    private LeaveService leaveService;

    @BeforeEach
    void setUp() {
        leaveService = new LeaveServiceImpl(leaveRepository, balanceRepository, eventPublisher);
    }

    @Test
    @DisplayName("Should apply leave successfully when balance is available")
    void applyLeave_Success() {
        LeaveRequestDto request = LeaveRequestDto.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(2))
                .reason("Personal work")
                .build();

        FacultyLeaveBalanceEntity balance = FacultyLeaveBalanceEntity.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .allocatedDays(10)
                .usedDays(2)
                .build();

        FacultyLeaveEntity savedEntity = FacultyLeaveEntity.builder()
                .id("leave-1")
                .tenantId("tenant-1")
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();

        when(balanceRepository.findByFacultyIdAndLeaveType("FAC-1", LeaveType.CASUAL)).thenReturn(Optional.of(balance));
        when(leaveRepository.save(any())).thenReturn(savedEntity);

        LeaveResponseDto response = leaveService.applyLeave("tenant-1", "user-1", request);

        assertNotNull(response);
        assertEquals(LeaveStatus.SUBMITTED, response.getLeaveStatus());
    }

    @Test
    @DisplayName("Should throw exception when balance is insufficient")
    void applyLeave_InsufficientBalance() {
        LeaveRequestDto request = LeaveRequestDto.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(2))
                .build();

        FacultyLeaveBalanceEntity balance = FacultyLeaveBalanceEntity.builder()
                .facultyId("FAC-1")
                .leaveType(LeaveType.CASUAL)
                .allocatedDays(10)
                .usedDays(10) // remaining is 0
                .build();

        when(balanceRepository.findByFacultyIdAndLeaveType("FAC-1", LeaveType.CASUAL)).thenReturn(Optional.of(balance));

        assertThrows(IllegalArgumentException.class, () -> leaveService.applyLeave("tenant-1", "user-1", request));
    }
}
