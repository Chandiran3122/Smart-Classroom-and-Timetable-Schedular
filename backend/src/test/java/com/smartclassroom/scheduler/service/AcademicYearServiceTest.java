package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearResponse;
import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearEntity;
import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearStatus;
import com.smartclassroom.scheduler.modules.admin.mapper.AcademicYearMapper;
import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.admin.service.impl.AcademicYearServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AcademicYearServiceTest {

    @InjectMocks
    private AcademicYearServiceImpl academicYearService;

    @Mock
    private AcademicYearRepository academicYearRepository;

    @Mock
    private AcademicYearMapper academicYearMapper;

    private AcademicYearCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new AcademicYearCreateRequest(
                "2026-2027 Academic Year",
                "AY-2026-2027",
                LocalDate.of(2026, 8, 1),
                LocalDate.of(2027, 6, 30),
                true,
                AcademicYearStatus.ACTIVE
        );
    }

    @Test
    @DisplayName("Should create academic year when valid")
    void shouldCreateAcademicYear() {
        when(academicYearRepository.existsByTenantIdAndCode("tenant-1", "AY-2026-2027")).thenReturn(false);
        when(academicYearRepository.findByTenantId("tenant-1")).thenReturn(List.of());

        AcademicYearEntity savedEntity = AcademicYearEntity.builder()
                .id("ay-1")
                .tenantId("tenant-1")
                .name(createRequest.getName())
                .code(createRequest.getCode())
                .startDate(createRequest.getStartDate())
                .endDate(createRequest.getEndDate())
                .isCurrent(true)
                .status(AcademicYearStatus.ACTIVE)
                .build();

        when(academicYearRepository.save(any())).thenReturn(savedEntity);
        when(academicYearMapper.toDto(any())).thenReturn(new AcademicYearResponse("ay-1", "tenant-1", "2026-2027 Academic Year", "AY-2026-2027", LocalDate.of(2026, 8, 1), LocalDate.of(2027, 6, 30), true, AcademicYearStatus.ACTIVE, null));

        AcademicYearResponse response = academicYearService.createAcademicYear("tenant-1", createRequest);

        assertNotNull(response);
        assertEquals("ay-1", response.getId());
        assertEquals("AY-2026-2027", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException if start date is after end date")
    void shouldThrowExceptionWhenStartDateAfterEndDate() {
        AcademicYearCreateRequest invalidRequest = new AcademicYearCreateRequest(
                "Invalid Year", "AY-INV", LocalDate.of(2027, 8, 1), LocalDate.of(2026, 6, 30), false, AcademicYearStatus.PLANNED
        );

        assertThrows(BadRequestException.class, () -> academicYearService.createAcademicYear("tenant-1", invalidRequest));
    }
}
