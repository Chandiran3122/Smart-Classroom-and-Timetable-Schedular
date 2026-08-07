package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.BatchCreateRequest;
import com.smartclassroom.scheduler.modules.structure.dto.BatchResponse;
import com.smartclassroom.scheduler.modules.structure.entity.BatchEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.mapper.BatchMapper;
import com.smartclassroom.scheduler.modules.structure.repository.BatchRepository;
import com.smartclassroom.scheduler.modules.structure.service.impl.BatchServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BatchServiceTest {

    @InjectMocks
    private BatchServiceImpl batchService;

    @Mock
    private BatchRepository batchRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ProgramRepository programRepository;

    @Mock
    private BatchMapper batchMapper;

    private BatchCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new BatchCreateRequest(
                "dept-1", "prog-1", "sem-1", "sec-1", "BATCH-2026", "Batch 2026-2030", 2026, 2030, 60, StructureStatus.ACTIVE, "CS Intake Batch 2026"
        );
    }

    @Test
    @DisplayName("Should create batch when valid")
    void shouldCreateBatch() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(batchRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "BATCH-2026")).thenReturn(false);

        BatchEntity entity = BatchEntity.builder()
                .id("batch-1")
                .tenantId("tenant-1")
                .code("BATCH-2026")
                .name("Batch 2026-2030")
                .build();

        when(batchRepository.save(any())).thenReturn(entity);
        when(batchMapper.toDto(any())).thenReturn(new BatchResponse("batch-1", "tenant-1", "dept-1", "Computer Science", "prog-1", "B.Tech CS", "sem-1", "sec-1", "BATCH-2026", "Batch 2026-2030", 2026, 2030, 0, 60, StructureStatus.ACTIVE, "CS Intake Batch 2026", false, null, null, 0L, null, null));

        BatchResponse response = batchService.createBatch("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("batch-1", response.getId());
        assertEquals("BATCH-2026", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when admission year is >= graduation year")
    void shouldThrowExceptionWhenInvalidYears() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);

        BatchCreateRequest invalidRequest = new BatchCreateRequest(
                "dept-1", "prog-1", "sem-1", "sec-1", "BATCH-INV", "Batch Invalid", 2026, 2025, 60, StructureStatus.ACTIVE, "Invalid"
        );

        assertThrows(BadRequestException.class, () -> batchService.createBatch("tenant-1", "admin-1", invalidRequest));
    }

    @Test
    @DisplayName("Should throw BadRequestException when soft deleting batch with current active students")
    void shouldThrowExceptionWhenDeletingBatchWithStudents() {
        BatchEntity entity = BatchEntity.builder()
                .id("batch-1")
                .tenantId("tenant-1")
                .currentStrength(45)
                .isDeleted(false)
                .build();

        when(batchRepository.findById("batch-1")).thenReturn(java.util.Optional.of(entity));

        assertThrows(BadRequestException.class, () -> batchService.softDeleteBatch("batch-1", "admin-1"));
    }

    @Test
    @DisplayName("Should update batch details when graduation year is valid")
    void shouldUpdateBatch() {
        BatchEntity entity = BatchEntity.builder()
                .id("batch-1")
                .tenantId("tenant-1")
                .admissionYear(2026)
                .graduationYear(2030)
                .currentStrength(30)
                .maxStrength(60)
                .name("Batch 2026")
                .isDeleted(false)
                .build();

        when(batchRepository.findById("batch-1")).thenReturn(java.util.Optional.of(entity));
        when(batchRepository.save(any())).thenReturn(entity);
        when(batchMapper.toDto(any())).thenReturn(new BatchResponse("batch-1", "tenant-1", "dept-1", "CS", "prog-1", "B.Tech", "sem-1", "sec-1", "BATCH-2026", "Batch 2026 Updated", 2026, 2031, 30, 70, StructureStatus.ACTIVE, "Desc", false, null, null, 0L, null, null));

        com.smartclassroom.scheduler.modules.structure.dto.BatchUpdateRequest updateReq = new com.smartclassroom.scheduler.modules.structure.dto.BatchUpdateRequest(
                "Batch 2026 Updated", 2031, 70, StructureStatus.ACTIVE, "Desc"
        );

        BatchResponse response = batchService.updateBatch("batch-1", "admin-1", updateReq);
        assertNotNull(response);
        assertEquals(2031, entity.getGraduationYear());
        assertEquals(70, entity.getMaxStrength());
    }
}
