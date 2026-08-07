package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.dto.DepartmentCreateRequest;
import com.smartclassroom.scheduler.modules.department.dto.DepartmentResponse;
import com.smartclassroom.scheduler.modules.department.dto.DepartmentUpdateRequest;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentEntity;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentStatus;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentType;
import com.smartclassroom.scheduler.modules.department.mapper.DepartmentMapper;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.department.service.impl.DepartmentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private DepartmentMapper departmentMapper;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private DepartmentCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new DepartmentCreateRequest(
                "CS", "Computer Science", "CSE", "Dept of CS", DepartmentType.ACADEMIC, "School of Engineering", "user-1", "cs@school.edu", "1234567890", "Building A - 101", DepartmentStatus.ACTIVE
        );
    }

    @Test
    @DisplayName("Should create department when valid")
    void shouldCreateDepartment() {
        when(departmentRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CS")).thenReturn(false);
        when(departmentRepository.existsByTenantIdAndNameAndIsDeletedFalse("tenant-1", "Computer Science")).thenReturn(false);

        DepartmentEntity entity = DepartmentEntity.builder()
                .id("dept-1")
                .tenantId("tenant-1")
                .code("CS")
                .name("Computer Science")
                .build();

        when(departmentRepository.save(any())).thenReturn(entity);
        when(departmentMapper.toDto(any())).thenReturn(new DepartmentResponse("dept-1", "tenant-1", "CS", "Computer Science", "CSE", "Dept of CS", DepartmentType.ACADEMIC, "School of Engineering", "user-1", "John Doe", "cs@school.edu", "1234567890", "Building A - 101", DepartmentStatus.ACTIVE, false, null, null, 0L, null, null));

        DepartmentResponse response = departmentService.createDepartment("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("dept-1", response.getId());
        assertEquals("CS", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when code already exists")
    void shouldThrowExceptionWhenDuplicateCode() {
        when(departmentRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CS")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> departmentService.createDepartment("tenant-1", "admin-1", createRequest));
    }

    @Test
    @DisplayName("Should soft delete department when requested")
    void shouldSoftDeleteDepartment() {
        DepartmentEntity entity = DepartmentEntity.builder()
                .id("dept-1")
                .tenantId("tenant-1")
                .code("CS")
                .name("Computer Science")
                .isDeleted(false)
                .build();

        when(departmentRepository.findById("dept-1")).thenReturn(Optional.of(entity));

        departmentService.softDeleteDepartment("dept-1", "admin-1");

        assertTrue(entity.getIsDeleted());
        assertEquals(DepartmentStatus.INACTIVE, entity.getStatus());
        verify(departmentRepository, times(1)).save(entity);
    }
}
