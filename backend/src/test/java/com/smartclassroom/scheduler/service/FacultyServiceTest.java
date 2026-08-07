package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyCreateRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.Designation;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentStatus;
import com.smartclassroom.scheduler.modules.faculty.entity.EmploymentType;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.FacultyMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.*;
import com.smartclassroom.scheduler.modules.faculty.service.impl.FacultyServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FacultyServiceTest {

    @InjectMocks
    private FacultyServiceImpl facultyService;

    @Mock
    private FacultyRepository facultyRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private FacultyWorkloadRepository workloadRepository;

    @Mock
    private FacultyPreferenceRepository preferenceRepository;

    @Mock
    private FacultyAvailabilityRepository availabilityRepository;

    @Mock
    private FacultySubjectRepository subjectRepository;

    @Mock
    private FacultyMapper facultyMapper;

    private FacultyCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new FacultyCreateRequest(
                "EMP101", "Dr. Alan Turing", "MALE", LocalDate.of(1985, 6, 23), "alan.turing@university.edu", "+1234567890", Designation.PROFESSOR, EmploymentType.FULL_TIME, "dept-1", "University CS", LocalDate.of(2015, 8, 1), 10, "PhD CS", "Algorithms & AI", "Machine Learning", "Room 401", "Ext 401", "Mon 10-12", EmploymentStatus.ACTIVE, "http://photo.jpg", "Bio"
        );
    }

    @Test
    @DisplayName("Should create faculty profile when request is valid")
    void shouldCreateFaculty() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(facultyRepository.existsByTenantIdAndEmployeeCodeAndIsDeletedFalse("tenant-1", "EMP101")).thenReturn(false);
        when(facultyRepository.existsByTenantIdAndEmailAndIsDeletedFalse("tenant-1", "alan.turing@university.edu")).thenReturn(false);

        FacultyEntity entity = FacultyEntity.builder()
                .id("fac-1")
                .tenantId("tenant-1")
                .employeeCode("EMP101")
                .fullName("Dr. Alan Turing")
                .email("alan.turing@university.edu")
                .build();

        when(facultyRepository.save(any())).thenReturn(entity);
        when(facultyMapper.toDto(any())).thenReturn(new FacultyResponse("fac-1", "tenant-1", "EMP101", "Dr. Alan Turing", "MALE", LocalDate.of(1985, 6, 23), "alan.turing@university.edu", "+1234567890", Designation.PROFESSOR, EmploymentType.FULL_TIME, "dept-1", "CS Dept", "University CS", LocalDate.of(2015, 8, 1), 10, "PhD CS", "Algorithms", "AI", "401", "401", null, EmploymentStatus.ACTIVE, null, null, false, null, null, 0L, null, null));

        FacultyResponse response = facultyService.createFaculty("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("fac-1", response.getId());
        assertEquals("EMP101", response.getEmployeeCode());
        verify(workloadRepository, times(1)).save(any());
        verify(preferenceRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException when employee code exists")
    void shouldThrowExceptionWhenDuplicateEmployeeCode() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(facultyRepository.existsByTenantIdAndEmployeeCodeAndIsDeletedFalse("tenant-1", "EMP101")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> facultyService.createFaculty("tenant-1", "admin-1", createRequest));
    }

    @Test
    @DisplayName("Should soft-delete faculty profile")
    void shouldSoftDeleteFaculty() {
        FacultyEntity entity = FacultyEntity.builder()
                .id("fac-1")
                .tenantId("tenant-1")
                .employmentStatus(EmploymentStatus.ACTIVE)
                .isDeleted(false)
                .build();

        when(facultyRepository.findById("fac-1")).thenReturn(Optional.of(entity));

        facultyService.softDeleteFaculty("fac-1", "admin-1");

        assertTrue(entity.getIsDeleted());
        assertEquals(EmploymentStatus.TERMINATED, entity.getEmploymentStatus());
    }
}
