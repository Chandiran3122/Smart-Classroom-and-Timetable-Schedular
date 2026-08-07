package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.BatchRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.StudentCreateRequest;
import com.smartclassroom.scheduler.modules.student.dto.StudentResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import com.smartclassroom.scheduler.modules.student.mapper.StudentMapper;
import com.smartclassroom.scheduler.modules.student.repository.*;
import com.smartclassroom.scheduler.modules.student.service.impl.StudentServiceImpl;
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
class StudentServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private DepartmentRepository departmentRepository;
    @Mock private ProgramRepository programRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private SectionRepository sectionRepository;
    @Mock private BatchRepository batchRepository;
    @Mock private StudentAcademicHistoryRepository historyRepository;
    @Mock private StudentElectiveRegistrationRepository electiveRepository;
    @Mock private StudentMapper studentMapper;

    @InjectMocks
    private StudentServiceImpl studentService;

    private StudentCreateRequest createRequest;
    private StudentEntity entity;
    private StudentResponse response;

    @BeforeEach
    void setUp() {
        createRequest = new StudentCreateRequest();
        createRequest.setUniversityRegistrationNumber("REG2026001");
        createRequest.setRollNumber("26CSE001");
        createRequest.setAdmissionNumber("ADM2026001");
        createRequest.setFullName("John Doe");
        createRequest.setEmail("john.doe@university.edu");
        createRequest.setAdmissionDate(LocalDate.now());
        createRequest.setDepartmentId("dept-1");
        createRequest.setProgramId("prog-1");

        entity = StudentEntity.builder()
                .id("stud-1")
                .tenantId("tenant-1")
                .universityRegistrationNumber("REG2026001")
                .rollNumber("26CSE001")
                .admissionNumber("ADM2026001")
                .fullName("John Doe")
                .email("john.doe@university.edu")
                .currentStatus(StudentStatus.ACTIVE)
                .isDeleted(false)
                .build();

        response = new StudentResponse();
        response.setId("stud-1");
        response.setUniversityRegistrationNumber("REG2026001");
        response.setRollNumber("26CSE001");
        response.setFullName("John Doe");
        response.setCurrentStatus(StudentStatus.ACTIVE);
    }

    @Test
    @DisplayName("Should successfully admit a new student")
    void createStudent_Success() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(studentRepository.existsByTenantIdAndUniversityRegistrationNumberAndIsDeletedFalse("tenant-1", "REG2026001")).thenReturn(false);
        when(studentRepository.existsByTenantIdAndRollNumberAndIsDeletedFalse("tenant-1", "26CSE001")).thenReturn(false);
        when(studentRepository.existsByTenantIdAndAdmissionNumberAndIsDeletedFalse("tenant-1", "ADM2026001")).thenReturn(false);
        when(studentRepository.existsByTenantIdAndEmailAndIsDeletedFalse("tenant-1", "john.doe@university.edu")).thenReturn(false);

        when(studentRepository.save(any(StudentEntity.class))).thenReturn(entity);
        when(studentMapper.toDto(entity)).thenReturn(response);

        StudentResponse result = studentService.createStudent("tenant-1", "user-1", createRequest);

        assertNotNull(result);
        assertEquals("REG2026001", result.getUniversityRegistrationNumber());
        assertEquals("John Doe", result.getFullName());
        verify(studentRepository, times(1)).save(any(StudentEntity.class));
    }

    @Test
    @DisplayName("Should throw BadRequestException when registration number is duplicated")
    void createStudent_DuplicateRegNumber_ThrowsException() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(studentRepository.existsByTenantIdAndUniversityRegistrationNumberAndIsDeletedFalse("tenant-1", "REG2026001")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> studentService.createStudent("tenant-1", "user-1", createRequest));
        verify(studentRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should retrieve student by ID")
    void getStudentById_Success() {
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(entity));
        when(studentMapper.toDto(entity)).thenReturn(response);

        StudentResponse result = studentService.getStudentById("stud-1");

        assertNotNull(result);
        assertEquals("stud-1", result.getId());
    }
}
