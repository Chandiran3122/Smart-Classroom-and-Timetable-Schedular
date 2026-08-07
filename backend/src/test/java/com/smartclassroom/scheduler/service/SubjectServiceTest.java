package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.SubjectCreateRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.SubjectResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.DifficultyLevel;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectCategory;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectType;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.SubjectMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl.SubjectServiceImpl;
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
class SubjectServiceTest {

    @InjectMocks
    private SubjectServiceImpl subjectService;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository programRepository;

    @Mock
    private com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository semesterRepository;

    @Mock
    private com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository academicTermRepository;

    @Mock
    private SubjectMapper subjectMapper;

    private SubjectCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new SubjectCreateRequest(
                "dept-1", "prog-1", "sem-1", "term-1", "CS101", "Data Structures", "DS", "Core DS Course", 4, 3, 0, 2, SubjectCategory.CORE, SubjectType.THEORY_LAB, DifficultyLevel.INTERMEDIATE, true, "[\"COMPUTER_LAB\"]", StructureStatus.ACTIVE
        );
    }

    @Test
    @DisplayName("Should create subject when request is valid")
    void shouldCreateSubject() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(academicTermRepository.existsById("term-1")).thenReturn(true);
        when(subjectRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CS101")).thenReturn(false);

        SubjectEntity entity = SubjectEntity.builder()
                .id("subj-1")
                .tenantId("tenant-1")
                .code("CS101")
                .name("Data Structures")
                .build();

        when(subjectRepository.save(any())).thenReturn(entity);
        when(subjectMapper.toDto(any())).thenReturn(new SubjectResponse("subj-1", "tenant-1", "dept-1", "Computer Science", "prog-1", "B.Tech CS", "sem-1", "Semester 1", "term-1", "Fall 2026", "CS101", "Data Structures", "DS", "Core DS Course", 4, 3, 0, 2, 5, SubjectCategory.CORE, SubjectType.THEORY_LAB, DifficultyLevel.INTERMEDIATE, true, "[\"COMPUTER_LAB\"]", StructureStatus.ACTIVE, false, null, null, 0L, null, null));

        SubjectResponse response = subjectService.createSubject("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("subj-1", response.getId());
        assertEquals("CS101", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when subject code already exists")
    void shouldThrowExceptionWhenDuplicateCode() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(academicTermRepository.existsById("term-1")).thenReturn(true);
        when(subjectRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CS101")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> subjectService.createSubject("tenant-1", "admin-1", createRequest));
    }

    @Test
    @DisplayName("Should activate and deactivate subject")
    void shouldActivateAndDeactivateSubject() {
        SubjectEntity entity = SubjectEntity.builder()
                .id("subj-1")
                .tenantId("tenant-1")
                .status(StructureStatus.INACTIVE)
                .isDeleted(false)
                .build();

        when(subjectRepository.findById("subj-1")).thenReturn(Optional.of(entity));
        when(subjectRepository.save(any())).thenReturn(entity);
        when(subjectMapper.toDto(any())).thenReturn(new SubjectResponse("subj-1", "tenant-1", "dept-1", "CS", "prog-1", "B.Tech", "sem-1", "Sem 1", "term-1", "Fall", "CS101", "DS", "DS", null, 4, 3, 0, 0, 3, SubjectCategory.CORE, SubjectType.THEORY, DifficultyLevel.INTERMEDIATE, false, null, StructureStatus.ACTIVE, false, null, null, 0L, null, null));

        SubjectResponse response = subjectService.activateSubject("subj-1", "admin-1");
        assertNotNull(response);
        assertEquals(StructureStatus.ACTIVE, entity.getStatus());
    }
}
