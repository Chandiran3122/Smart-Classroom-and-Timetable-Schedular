package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.StudentResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentStatus;
import com.smartclassroom.scheduler.modules.student.mapper.StudentMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentAcademicHistoryRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.impl.AcademicProgressServiceImpl;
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
class AcademicProgressServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private StudentAcademicHistoryRepository historyRepository;
    @Mock private StudentMapper studentMapper;

    @InjectMocks
    private AcademicProgressServiceImpl academicProgressService;

    private StudentEntity student;
    private StudentResponse response;

    @BeforeEach
    void setUp() {
        student = StudentEntity.builder()
                .id("stud-1")
                .tenantId("tenant-1")
                .semesterId("sem-1")
                .currentStatus(StudentStatus.ACTIVE)
                .earnedCredits(130)
                .build();

        response = new StudentResponse();
        response.setId("stud-1");
        response.setSemesterId("sem-2");
        response.setCurrentStatus(StudentStatus.PROMOTED);
    }

    @Test
    @DisplayName("Should successfully promote student to target semester")
    void promoteStudent_Success() {
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(semesterRepository.existsById("sem-2")).thenReturn(true);
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(student);
        when(studentMapper.toDto(student)).thenReturn(response);

        StudentResponse result = academicProgressService.promoteStudent("stud-1", "user-1", "sem-2");

        assertNotNull(result);
        assertEquals(StudentStatus.PROMOTED, result.getCurrentStatus());
        verify(studentRepository, times(1)).save(student);
        verify(historyRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException during graduation process if earned credits threshold is not met")
    void processGraduation_InsufficientCredits_ThrowsException() {
        student.setEarnedCredits(90);
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));

        assertThrows(BadRequestException.class, () -> academicProgressService.processGraduation("stud-1", "user-1"));
        verify(studentRepository, never()).save(any());
    }
}
