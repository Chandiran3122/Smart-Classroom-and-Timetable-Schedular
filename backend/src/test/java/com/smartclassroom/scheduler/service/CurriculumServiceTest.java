package com.smartclassroom.scheduler.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.CurriculumCreateRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.CurriculumResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.CurriculumStatus;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.CurriculumMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.CurriculumRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.CurriculumSubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl.CurriculumServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CurriculumServiceTest {

    @InjectMocks
    private CurriculumServiceImpl curriculumService;

    @Mock
    private CurriculumRepository curriculumRepository;

    @Mock
    private CurriculumSubjectRepository curriculumSubjectRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ProgramRepository programRepository;

    @Mock
    private SemesterRepository semesterRepository;

    @Mock
    private CurriculumMapper curriculumMapper;

    @Mock
    private ObjectMapper objectMapper;

    private CurriculumCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new CurriculumCreateRequest(
                "dept-1", "prog-1", "CURR-2026-CS", "B.Tech CS 2026 Curriculum", "R26 Regulation", "year-1", LocalDate.of(2026, 8, 1), LocalDate.of(2030, 7, 31), 160, CurriculumStatus.ACTIVE, "2026 CS Curriculum"
        );
    }

    @Test
    @DisplayName("Should create curriculum when request is valid")
    void shouldCreateCurriculum() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(curriculumRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "CURR-2026-CS")).thenReturn(false);

        CurriculumEntity entity = CurriculumEntity.builder()
                .id("curr-1")
                .tenantId("tenant-1")
                .code("CURR-2026-CS")
                .name("B.Tech CS 2026 Curriculum")
                .build();

        when(curriculumRepository.save(any())).thenReturn(entity);
        when(curriculumMapper.toDto(any(), any())).thenReturn(new CurriculumResponse("curr-1", "tenant-1", "dept-1", "CS", "prog-1", "B.Tech CS", "CURR-2026-CS", "B.Tech CS 2026 Curriculum", "R26 Regulation", "year-1", "2026-2027", LocalDate.of(2026, 8, 1), LocalDate.of(2030, 7, 31), 160, CurriculumStatus.ACTIVE, 1, "Desc", List.of(), false, null, null, 0L, null, null));

        CurriculumResponse response = curriculumService.createCurriculum("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("curr-1", response.getId());
        assertEquals("CURR-2026-CS", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when start date is after end date")
    void shouldThrowExceptionWhenInvalidDates() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);

        CurriculumCreateRequest invalidRequest = new CurriculumCreateRequest(
                "dept-1", "prog-1", "CURR-INV", "Invalid Curr", "R26", "year-1", LocalDate.of(2030, 8, 1), LocalDate.of(2026, 7, 31), 160, CurriculumStatus.ACTIVE, "Invalid"
        );

        assertThrows(BadRequestException.class, () -> curriculumService.createCurriculum("tenant-1", "admin-1", invalidRequest));
    }
}
