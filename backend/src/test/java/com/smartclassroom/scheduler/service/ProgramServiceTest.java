package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.dto.ProgramCreateRequest;
import com.smartclassroom.scheduler.modules.programcourse.dto.ProgramResponse;
import com.smartclassroom.scheduler.modules.programcourse.entity.DurationUnit;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramEntity;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramLevel;
import com.smartclassroom.scheduler.modules.programcourse.mapper.ProgramMapper;
import com.smartclassroom.scheduler.modules.programcourse.repository.CourseRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.programcourse.service.impl.ProgramServiceImpl;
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
class ProgramServiceTest {

    @InjectMocks
    private ProgramServiceImpl programService;

    @Mock
    private ProgramRepository programRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ProgramMapper programMapper;

    private ProgramCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new ProgramCreateRequest(
                "dept-1", "BTECH-CS", "Bachelor of Technology in Computer Science", "B.Tech CS", "Undergraduate CS Degree", ProgramLevel.UG, 4, DurationUnit.YEARS, 160, "user-1", ProgramCourseStatus.ACTIVE
        );
    }

    @Test
    @DisplayName("Should create program when valid")
    void shouldCreateProgram() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "BTECH-CS")).thenReturn(false);
        when(programRepository.existsByTenantIdAndNameAndIsDeletedFalse("tenant-1", "Bachelor of Technology in Computer Science")).thenReturn(false);

        ProgramEntity entity = ProgramEntity.builder()
                .id("prog-1")
                .tenantId("tenant-1")
                .departmentId("dept-1")
                .code("BTECH-CS")
                .name("Bachelor of Technology in Computer Science")
                .build();

        when(programRepository.save(any())).thenReturn(entity);
        when(programMapper.toDto(any())).thenReturn(new ProgramResponse("prog-1", "tenant-1", "dept-1", "Computer Science", "BTECH-CS", "Bachelor of Technology in Computer Science", "B.Tech CS", "Undergraduate CS Degree", ProgramLevel.UG, 4, DurationUnit.YEARS, 160, "user-1", "John Doe", ProgramCourseStatus.ACTIVE, false, null, null, 0L, null, null));

        ProgramResponse response = programService.createProgram("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("prog-1", response.getId());
        assertEquals("BTECH-CS", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when program code already exists")
    void shouldThrowExceptionWhenDuplicateCode() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "BTECH-CS")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> programService.createProgram("tenant-1", "admin-1", createRequest));
    }
}
