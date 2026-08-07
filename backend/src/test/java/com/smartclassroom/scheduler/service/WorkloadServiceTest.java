package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyWorkloadResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.WorkloadMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyWorkloadRepository;
import com.smartclassroom.scheduler.modules.faculty.service.impl.WorkloadServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkloadServiceTest {

    @InjectMocks
    private WorkloadServiceImpl workloadService;

    @Mock
    private FacultyWorkloadRepository workloadRepository;

    @Mock
    private FacultyRepository facultyRepository;

    @Mock
    private WorkloadMapper workloadMapper;

    private FacultyWorkloadEntity workloadEntity;

    @BeforeEach
    void setUp() {
        workloadEntity = FacultyWorkloadEntity.builder()
                .id("wl-1")
                .tenantId("tenant-1")
                .facultyId("fac-1")
                .maxWeeklyHours(20)
                .minWeeklyHours(10)
                .lectureHours(12)
                .labHours(4)
                .tutorialHours(2)
                .adminHours(2)
                .currentAssignedHours(20)
                .remainingCapacity(0)
                .isOverloaded(false)
                .build();
    }

    @Test
    @DisplayName("Should update weekly workload hours breakdown and detect overload")
    void shouldUpdateWorkloadAndDetectOverload() {
        when(workloadRepository.findByFacultyId("fac-1")).thenReturn(Optional.of(workloadEntity));
        when(workloadRepository.save(any())).thenReturn(workloadEntity);
        when(workloadMapper.toDto(any())).thenReturn(new FacultyWorkloadResponse("wl-1", "tenant-1", "fac-1", "Dr. Alan Turing", "term-1", 20, 10, 15, 6, 2, 2, 0, 0, 25, 0, true, null, null));

        FacultyWorkloadResponse response = workloadService.updateWeeklyHoursBreakdown("fac-1", "admin-1", 15, 6, 2, 2, 0, 0);

        assertNotNull(response);
        assertTrue(response.getIsOverloaded());
        assertEquals(25, response.getCurrentAssignedHours());
    }

    @Test
    @DisplayName("Should throw BadRequestException when min weekly hours > max weekly hours")
    void shouldThrowExceptionWhenInvalidBounds() {
        when(workloadRepository.findByFacultyId("fac-1")).thenReturn(Optional.of(workloadEntity));

        assertThrows(BadRequestException.class, () -> workloadService.setWorkloadBounds("fac-1", "admin-1", 25, 20));
    }
}
