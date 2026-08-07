package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.dto.CourseCreateRequest;
import com.smartclassroom.scheduler.modules.programcourse.dto.CourseResponse;
import com.smartclassroom.scheduler.modules.programcourse.entity.CourseEntity;
import com.smartclassroom.scheduler.modules.programcourse.entity.CourseType;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramCourseStatus;
import com.smartclassroom.scheduler.modules.programcourse.mapper.CourseMapper;
import com.smartclassroom.scheduler.modules.programcourse.repository.CourseRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.programcourse.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @InjectMocks
    private CourseServiceImpl courseService;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ProgramRepository programRepository;

    @Mock
    private CourseMapper courseMapper;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private CourseCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new CourseCreateRequest(
                "dept-1", "prog-1", "CS101", "Data Structures and Algorithms", "DSA", 4, CourseType.CORE, 3, 2, 0, "Core DSA Course", ProgramCourseStatus.ACTIVE
        );
    }

    @Test
    @DisplayName("Should create course when valid")
    void shouldCreateCourse() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(courseRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CS101")).thenReturn(false);

        CourseEntity entity = CourseEntity.builder()
                .id("crs-1")
                .tenantId("tenant-1")
                .departmentId("dept-1")
                .programId("prog-1")
                .code("CS101")
                .name("Data Structures and Algorithms")
                .build();

        when(courseRepository.save(any())).thenReturn(entity);
        when(courseMapper.toDto(any())).thenReturn(new CourseResponse("crs-1", "tenant-1", "dept-1", "Computer Science", "prog-1", "B.Tech CS", "CS101", "Data Structures and Algorithms", "DSA", 4, CourseType.CORE, 3, 2, 0, "Core DSA Course", ProgramCourseStatus.ACTIVE, false, null, null, 0L, null, null));

        CourseResponse response = courseService.createCourse("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("crs-1", response.getId());
        assertEquals("CS101", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when course code already exists")
    void shouldThrowExceptionWhenDuplicateCode() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(courseRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CS101")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> courseService.createCourse("tenant-1", "admin-1", createRequest));
    }
}
