package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationRequest;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationResponse;
import com.smartclassroom.scheduler.modules.student.entity.ElectiveRegistrationStatus;
import com.smartclassroom.scheduler.modules.student.entity.StudentElectiveRegistrationEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.mapper.ElectiveRegistrationMapper;
import com.smartclassroom.scheduler.modules.student.repository.StudentElectiveRegistrationRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.student.service.impl.ElectiveRegistrationServiceImpl;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.ElectiveGroupEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.ElectiveGroupRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ElectiveRegistrationServiceTest {

    @Mock private StudentElectiveRegistrationRepository electiveRegistrationRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private ElectiveGroupRepository electiveGroupRepository;
    @Mock private SubjectRepository subjectRepository;
    @Mock private ElectiveRegistrationMapper electiveRegistrationMapper;

    @InjectMocks
    private ElectiveRegistrationServiceImpl electiveRegistrationService;

    private StudentEntity student;
    private ElectiveGroupEntity group;
    private ElectiveRegistrationRequest request;
    private StudentElectiveRegistrationEntity entity;
    private ElectiveRegistrationResponse response;

    @BeforeEach
    void setUp() {
        student = StudentEntity.builder()
                .id("stud-1")
                .tenantId("tenant-1")
                .fullName("John Doe")
                .build();

        group = ElectiveGroupEntity.builder()
                .id("eg-1")
                .maximumSelection(2)
                .build();

        request = new ElectiveRegistrationRequest();
        request.setCurriculumId("curr-1");
        request.setElectiveGroupId("eg-1");
        request.setSubjectId("subj-1");

        entity = StudentElectiveRegistrationEntity.builder()
                .id("ser-1")
                .studentId("stud-1")
                .electiveGroupId("eg-1")
                .subjectId("subj-1")
                .registrationStatus(ElectiveRegistrationStatus.APPROVED)
                .build();

        response = new ElectiveRegistrationResponse();
        response.setId("ser-1");
        response.setRegistrationStatus(ElectiveRegistrationStatus.APPROVED);
    }

    @Test
    @DisplayName("Should successfully register elective subject choice")
    void registerElective_Success() {
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(electiveGroupRepository.findById("eg-1")).thenReturn(Optional.of(group));
        when(subjectRepository.existsById("subj-1")).thenReturn(true);
        when(electiveRegistrationRepository.existsByStudentIdAndElectiveGroupIdAndSubjectId("stud-1", "eg-1", "subj-1")).thenReturn(false);
        when(electiveRegistrationRepository.findByStudentId("stud-1")).thenReturn(List.of());

        when(electiveRegistrationRepository.save(any(StudentElectiveRegistrationEntity.class))).thenReturn(entity);
        when(electiveRegistrationMapper.toDto(entity)).thenReturn(response);

        ElectiveRegistrationResponse result = electiveRegistrationService.registerElective("stud-1", "user-1", request);

        assertNotNull(result);
        assertEquals(ElectiveRegistrationStatus.APPROVED, result.getRegistrationStatus());
        verify(electiveRegistrationRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw BadRequestException when registering duplicate elective subject")
    void registerElective_Duplicate_ThrowsException() {
        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(electiveGroupRepository.findById("eg-1")).thenReturn(Optional.of(group));
        when(subjectRepository.existsById("subj-1")).thenReturn(true);
        when(electiveRegistrationRepository.existsByStudentIdAndElectiveGroupIdAndSubjectId("stud-1", "eg-1", "subj-1")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> electiveRegistrationService.registerElective("stud-1", "user-1", request));
    }
}
