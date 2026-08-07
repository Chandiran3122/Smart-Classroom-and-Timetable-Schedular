package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultySubjectEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.TeachingPriority;
import com.smartclassroom.scheduler.modules.faculty.mapper.FacultySubjectMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultySubjectRepository;
import com.smartclassroom.scheduler.modules.faculty.service.impl.FacultySubjectServiceImpl;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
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
class FacultySubjectServiceTest {

    @InjectMocks
    private FacultySubjectServiceImpl facultySubjectService;

    @Mock
    private FacultySubjectRepository facultySubjectRepository;

    @Mock
    private FacultyRepository facultyRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private FacultySubjectMapper facultySubjectMapper;

    private FacultySubjectRequest request;

    @BeforeEach
    void setUp() {
        request = new FacultySubjectRequest("subj-1", TeachingPriority.PRIMARY, true, true, 16);
    }

    @Test
    @DisplayName("Should map subject to faculty member when request is valid")
    void shouldMapSubjectToFaculty() {
        FacultyEntity faculty = FacultyEntity.builder().id("fac-1").tenantId("tenant-1").build();
        when(facultyRepository.findById("fac-1")).thenReturn(Optional.of(faculty));
        when(subjectRepository.existsById("subj-1")).thenReturn(true);
        when(facultySubjectRepository.existsByFacultyIdAndSubjectId("fac-1", "subj-1")).thenReturn(false);

        FacultySubjectEntity entity = FacultySubjectEntity.builder()
                .id("fsm-1")
                .tenantId("tenant-1")
                .facultyId("fac-1")
                .subjectId("subj-1")
                .teachingPriority(TeachingPriority.PRIMARY)
                .build();

        when(facultySubjectRepository.save(any())).thenReturn(entity);
        when(facultySubjectMapper.toDto(any())).thenReturn(new FacultySubjectResponse("fsm-1", "tenant-1", "fac-1", "Dr. Alan Turing", "subj-1", "CS101", "Data Structures", TeachingPriority.PRIMARY, true, true, 16, null, null));

        FacultySubjectResponse response = facultySubjectService.mapSubjectToFaculty("fac-1", "admin-1", request);

        assertNotNull(response);
        assertEquals("fsm-1", response.getId());
    }

    @Test
    @DisplayName("Should throw BadRequestException when faculty is already mapped to subject")
    void shouldThrowExceptionWhenAlreadyMapped() {
        FacultyEntity faculty = FacultyEntity.builder().id("fac-1").tenantId("tenant-1").build();
        when(facultyRepository.findById("fac-1")).thenReturn(Optional.of(faculty));
        when(subjectRepository.existsById("subj-1")).thenReturn(true);
        when(facultySubjectRepository.existsByFacultyIdAndSubjectId("fac-1", "subj-1")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> facultySubjectService.mapSubjectToFaculty("fac-1", "admin-1", request));
    }
}
