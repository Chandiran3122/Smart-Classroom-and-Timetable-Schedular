package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.structure.dto.AcademicTermCreateRequest;
import com.smartclassroom.scheduler.modules.structure.dto.AcademicTermResponse;
import com.smartclassroom.scheduler.modules.structure.entity.AcademicTermEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.entity.TermType;
import com.smartclassroom.scheduler.modules.structure.mapper.AcademicTermMapper;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository;
import com.smartclassroom.scheduler.modules.structure.service.impl.AcademicTermServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AcademicTermServiceTest {

    @InjectMocks
    private AcademicTermServiceImpl academicTermService;

    @Mock
    private AcademicTermRepository academicTermRepository;

    @Mock
    private AcademicYearRepository academicYearRepository;

    @Mock
    private AcademicTermMapper academicTermMapper;

    private AcademicTermCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new AcademicTermCreateRequest(
                "year-1", "TERM-ODD-2026", "Fall 2026 Term", LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 20), TermType.ODD, true, StructureStatus.ACTIVE, "Odd Term"
        );
    }

    @Test
    @DisplayName("Should create academic term when valid")
    void shouldCreateAcademicTerm() {
        when(academicYearRepository.existsById("year-1")).thenReturn(true);
        when(academicTermRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "TERM-ODD-2026")).thenReturn(false);

        AcademicTermEntity entity = AcademicTermEntity.builder()
                .id("term-1")
                .tenantId("tenant-1")
                .academicYearId("year-1")
                .code("TERM-ODD-2026")
                .name("Fall 2026 Term")
                .build();

        when(academicTermRepository.save(any())).thenReturn(entity);
        when(academicTermMapper.toDto(any())).thenReturn(new AcademicTermResponse("term-1", "tenant-1", "year-1", "2026-2027 Year", "TERM-ODD-2026", "Fall 2026 Term", LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 20), TermType.ODD, true, StructureStatus.ACTIVE, "Odd Term", false, null, null, 0L, null, null));

        AcademicTermResponse response = academicTermService.createAcademicTerm("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("term-1", response.getId());
        assertEquals("TERM-ODD-2026", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when start date is after end date")
    void shouldThrowExceptionWhenStartDateAfterEndDate() {
        when(academicYearRepository.existsById("year-1")).thenReturn(true);

        AcademicTermCreateRequest invalidRequest = new AcademicTermCreateRequest(
                "year-1", "TERM-INV", "Invalid Term", LocalDate.of(2026, 12, 20), LocalDate.of(2026, 8, 1), TermType.ODD, false, StructureStatus.ACTIVE, "Invalid"
        );

        assertThrows(BadRequestException.class, () -> academicTermService.createAcademicTerm("tenant-1", "admin-1", invalidRequest));
    }

    @Test
    @DisplayName("Should update academic term when valid")
    void shouldUpdateAcademicTerm() {
        AcademicTermEntity entity = AcademicTermEntity.builder()
                .id("term-1")
                .tenantId("tenant-1")
                .code("TERM-1")
                .name("Old Term")
                .startDate(LocalDate.of(2026, 8, 1))
                .endDate(LocalDate.of(2026, 12, 20))
                .isDeleted(false)
                .build();

        when(academicTermRepository.findById("term-1")).thenReturn(java.util.Optional.of(entity));
        when(academicTermRepository.save(any())).thenReturn(entity);
        when(academicTermMapper.toDto(any())).thenReturn(new AcademicTermResponse("term-1", "tenant-1", "year-1", "2026-2027", "TERM-1", "Updated Term", LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 20), TermType.ODD, true, StructureStatus.ACTIVE, "Updated", false, null, null, 0L, null, null));

        com.smartclassroom.scheduler.modules.structure.dto.AcademicTermUpdateRequest updateReq = new com.smartclassroom.scheduler.modules.structure.dto.AcademicTermUpdateRequest(
                "Updated Term", LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 20), TermType.ODD, true, StructureStatus.ACTIVE, "Updated"
        );

        AcademicTermResponse response = academicTermService.updateAcademicTerm("term-1", "admin-1", updateReq);
        assertNotNull(response);
        assertEquals("Updated Term", response.getName());
    }

    @Test
    @DisplayName("Should soft delete and restore academic term")
    void shouldSoftDeleteAndRestoreAcademicTerm() {
        AcademicTermEntity entity = AcademicTermEntity.builder()
                .id("term-1")
                .tenantId("tenant-1")
                .isDeleted(false)
                .build();

        when(academicTermRepository.findById("term-1")).thenReturn(java.util.Optional.of(entity));
        when(academicTermRepository.save(any())).thenReturn(entity);

        academicTermService.softDeleteAcademicTerm("term-1", "admin-1");
        assertTrue(entity.getIsDeleted());
        assertEquals(StructureStatus.INACTIVE, entity.getStatus());

        when(academicTermMapper.toDto(any())).thenReturn(new AcademicTermResponse("term-1", "tenant-1", "year-1", "2026-2027", "TERM-1", "Term 1", LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 20), TermType.ODD, false, StructureStatus.ACTIVE, null, false, null, null, 0L, null, null));
        AcademicTermResponse restored = academicTermService.restoreAcademicTerm("term-1", "admin-1");
        assertNotNull(restored);
        assertFalse(entity.getIsDeleted());
    }

    @Test
    @DisplayName("Should set current academic term")
    void shouldSetCurrentAcademicTerm() {
        AcademicTermEntity entity1 = AcademicTermEntity.builder().id("term-1").tenantId("tenant-1").isCurrent(true).isDeleted(false).build();
        AcademicTermEntity entity2 = AcademicTermEntity.builder().id("term-2").tenantId("tenant-1").isCurrent(false).isDeleted(false).build();

        when(academicTermRepository.findByTenantIdAndIsDeletedFalse("tenant-1")).thenReturn(java.util.Arrays.asList(entity1, entity2));
        when(academicTermRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        when(academicTermMapper.toDto(any())).thenReturn(new AcademicTermResponse("term-2", "tenant-1", "year-1", "2026-2027", "TERM-2", "Term 2", LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 20), TermType.EVEN, true, StructureStatus.ACTIVE, null, false, null, null, 0L, null, null));

        AcademicTermResponse response = academicTermService.setCurrentAcademicTerm("tenant-1", "term-2", "admin-1");
        assertNotNull(response);
        assertTrue(entity2.getIsCurrent());
        assertFalse(entity1.getIsCurrent());
    }
}
