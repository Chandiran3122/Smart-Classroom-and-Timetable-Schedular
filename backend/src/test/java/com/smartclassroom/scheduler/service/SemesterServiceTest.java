package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.SemesterCreateRequest;
import com.smartclassroom.scheduler.modules.structure.dto.SemesterResponse;
import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.mapper.SemesterMapper;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.structure.service.impl.SemesterServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SemesterServiceTest {

    @InjectMocks
    private SemesterServiceImpl semesterService;

    @Mock
    private SemesterRepository semesterRepository;

    @Mock
    private ProgramRepository programRepository;

    @Mock
    private AcademicTermRepository academicTermRepository;

    @Mock
    private SemesterMapper semesterMapper;

    @Mock
    private JdbcTemplate jdbcTemplate;

    private SemesterCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new SemesterCreateRequest(
                "prog-1", "term-1", 1, "Semester 1", 16, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 1), 24, 12, StructureStatus.ACTIVE, 1, "First Sem"
        );
    }

    @Test
    @DisplayName("Should create semester when valid")
    void shouldCreateSemester() {
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(academicTermRepository.existsById("term-1")).thenReturn(true);
        when(semesterRepository.existsByProgramIdAndSemesterNumberAndIsDeletedFalse("prog-1", 1)).thenReturn(false);

        SemesterEntity entity = SemesterEntity.builder()
                .id("sem-1")
                .tenantId("tenant-1")
                .programId("prog-1")
                .academicTermId("term-1")
                .semesterNumber(1)
                .name("Semester 1")
                .build();

        when(semesterRepository.save(any())).thenReturn(entity);
        when(semesterMapper.toDto(any())).thenReturn(new SemesterResponse("sem-1", "tenant-1", "prog-1", "B.Tech CS", "term-1", "Fall 2026", 1, "Semester 1", 16, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 1), 24, 12, StructureStatus.ACTIVE, 1, "First Sem", false, null, null, 0L, null, null));

        SemesterResponse response = semesterService.createSemester("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("sem-1", response.getId());
        assertEquals(1, response.getSemesterNumber());
    }

    @Test
    @DisplayName("Should throw BadRequestException when semester number already exists for program")
    void shouldThrowExceptionWhenDuplicateSemesterNumber() {
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(academicTermRepository.existsById("term-1")).thenReturn(true);
        when(semesterRepository.existsByProgramIdAndSemesterNumberAndIsDeletedFalse("prog-1", 1)).thenReturn(true);

        assertThrows(BadRequestException.class, () -> semesterService.createSemester("tenant-1", "admin-1", createRequest));
    }

    @Test
    @DisplayName("Should activate and deactivate semester")
    void shouldActivateAndDeactivateSemester() {
        SemesterEntity entity = SemesterEntity.builder()
                .id("sem-1")
                .tenantId("tenant-1")
                .status(StructureStatus.INACTIVE)
                .isDeleted(false)
                .build();

        when(semesterRepository.findById("sem-1")).thenReturn(java.util.Optional.of(entity));
        when(semesterRepository.save(any())).thenReturn(entity);
        when(semesterMapper.toDto(any())).thenReturn(new SemesterResponse("sem-1", "tenant-1", "prog-1", "B.Tech CS", "term-1", "Fall 2026", 1, "Semester 1", 16, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 1), 24, 12, StructureStatus.ACTIVE, 1, null, false, null, null, 0L, null, null));

        SemesterResponse actRes = semesterService.activateSemester("sem-1", "admin-1");
        assertNotNull(actRes);
        assertEquals(StructureStatus.ACTIVE, entity.getStatus());

        when(semesterMapper.toDto(any())).thenReturn(new SemesterResponse("sem-1", "tenant-1", "prog-1", "B.Tech CS", "term-1", "Fall 2026", 1, "Semester 1", 16, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 12, 1), 24, 12, StructureStatus.INACTIVE, 1, null, false, null, null, 0L, null, null));
        SemesterResponse deactRes = semesterService.deactivateSemester("sem-1", "admin-1");
        assertNotNull(deactRes);
        assertEquals(StructureStatus.INACTIVE, entity.getStatus());
    }

    @Test
    @DisplayName("Should soft delete semester when no active section dependencies exist")
    void shouldSoftDeleteSemester() {
        SemesterEntity entity = SemesterEntity.builder()
                .id("sem-1")
                .tenantId("tenant-1")
                .isDeleted(false)
                .build();

        when(semesterRepository.findById("sem-1")).thenReturn(java.util.Optional.of(entity));
        when(jdbcTemplate.queryForObject(anyString(), eq(Long.class))).thenReturn(0L);
        when(semesterRepository.save(any())).thenReturn(entity);

        semesterService.softDeleteSemester("sem-1", "admin-1");
        assertTrue(entity.getIsDeleted());
        assertEquals(StructureStatus.INACTIVE, entity.getStatus());
    }
}
