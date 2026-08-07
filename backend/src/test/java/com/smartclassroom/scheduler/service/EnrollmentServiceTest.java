package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.EnrollmentResponse;
import com.smartclassroom.scheduler.modules.student.entity.EnrollmentStatus;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEnrollmentEntity;
import com.smartclassroom.scheduler.modules.student.mapper.EnrollmentMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentEnrollmentRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.impl.EnrollmentServiceImpl;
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
class EnrollmentServiceTest {

    @Mock private StudentEnrollmentRepository enrollmentRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private ProgramRepository programRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private EnrollmentMapper enrollmentMapper;

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    private StudentEntity student;
    private EnrollmentRequest request;
    private StudentEnrollmentEntity enrollmentEntity;
    private EnrollmentResponse response;

    @BeforeEach
    void setUp() {
        student = StudentEntity.builder()
                .id("stud-1")
                .tenantId("tenant-1")
                .fullName("John Doe")
                .build();

        request = new EnrollmentRequest();
        request.setProgramId("prog-1");
        request.setSemesterId("sem-1");
        request.setAcademicYearId("ay-1");
        request.setEnrollmentDate(LocalDate.now());

        enrollmentEntity = StudentEnrollmentEntity.builder()
                .id("enroll-1")
                .tenantId("tenant-1")
                .studentId("stud-1")
                .programId("prog-1")
                .semesterId("sem-1")
                .enrollmentStatus(EnrollmentStatus.ENROLLED)
                .build();

        response = new EnrollmentResponse();
        response.setId("enroll-1");
        response.setStudentId("stud-1");
        response.setEnrollmentStatus(EnrollmentStatus.ENROLLED);
    }

    @Test
    @DisplayName("Should successfully enroll student in semester")
    void enrollStudent_Success() {
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(enrollmentRepository.findByStudentIdAndSemesterId("stud-1", "sem-1")).thenReturn(Optional.empty());

        when(enrollmentRepository.save(any(StudentEnrollmentEntity.class))).thenReturn(enrollmentEntity);
        when(enrollmentMapper.toDto(enrollmentEntity)).thenReturn(response);

        EnrollmentResponse result = enrollmentService.enrollStudentInSemester("stud-1", "user-1", request);

        assertNotNull(result);
        assertEquals("enroll-1", result.getId());
        verify(enrollmentRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException if student already enrolled in semester")
    void enrollStudent_AlreadyEnrolled_ThrowsException() {
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(enrollmentRepository.findByStudentIdAndSemesterId("stud-1", "sem-1")).thenReturn(Optional.of(enrollmentEntity));

        assertThrows(BadRequestException.class, () -> enrollmentService.enrollStudentInSemester("stud-1", "user-1", request));
    }
}
