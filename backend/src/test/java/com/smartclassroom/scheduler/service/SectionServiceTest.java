package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.dto.SectionCreateRequest;
import com.smartclassroom.scheduler.modules.structure.dto.SectionResponse;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.mapper.SectionMapper;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.structure.service.impl.SectionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SectionServiceTest {

    @InjectMocks
    private SectionServiceImpl sectionService;

    @Mock
    private SectionRepository sectionRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private ProgramRepository programRepository;

    @Mock
    private SemesterRepository semesterRepository;

    @Mock
    private SectionMapper sectionMapper;

    private SectionCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new SectionCreateRequest(
                "dept-1", "prog-1", "sem-1", "year-1", "SEC-A", "Section A", 60, StructureStatus.ACTIVE, "Section A Cohort"
        );
    }

    @Test
    @DisplayName("Should create section when valid")
    void shouldCreateSection() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(sectionRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "SEC-A")).thenReturn(false);

        SectionEntity entity = SectionEntity.builder()
                .id("sec-1")
                .tenantId("tenant-1")
                .code("SEC-A")
                .name("Section A")
                .build();

        when(sectionRepository.save(any())).thenReturn(entity);
        when(sectionMapper.toDto(any())).thenReturn(new SectionResponse("sec-1", "tenant-1", "dept-1", "Computer Science", "prog-1", "B.Tech CS", "sem-1", "Semester 1", "year-1", "SEC-A", "Section A", 60, 0, StructureStatus.ACTIVE, "Section A Cohort", false, null, null, 0L, null, null));

        SectionResponse response = sectionService.createSection("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("sec-1", response.getId());
        assertEquals("SEC-A", response.getCode());
    }

    @Test
    @DisplayName("Should throw BadRequestException when section code already exists")
    void shouldThrowExceptionWhenDuplicateCode() {
        when(departmentRepository.existsById("dept-1")).thenReturn(true);
        when(programRepository.existsById("prog-1")).thenReturn(true);
        when(semesterRepository.existsById("sem-1")).thenReturn(true);
        when(sectionRepository.existsByTenantIdAndCodeAndIsDeletedFalse("tenant-1", "SEC-A")).thenReturn(true);

        assertThrows(BadRequestException.class, () -> sectionService.createSection("tenant-1", "admin-1", createRequest));
    }

    @Test
    @DisplayName("Should throw BadRequestException when soft deleting section with active student capacity")
    void shouldThrowExceptionWhenDeletingSectionWithStudents() {
        SectionEntity entity = SectionEntity.builder()
                .id("sec-1")
                .tenantId("tenant-1")
                .currentCapacity(25)
                .isDeleted(false)
                .build();

        when(sectionRepository.findById("sec-1")).thenReturn(java.util.Optional.of(entity));

        assertThrows(BadRequestException.class, () -> sectionService.softDeleteSection("sec-1", "admin-1"));
    }

    @Test
    @DisplayName("Should update section details when max capacity is valid")
    void shouldUpdateSection() {
        SectionEntity entity = SectionEntity.builder()
                .id("sec-1")
                .tenantId("tenant-1")
                .currentCapacity(30)
                .maxCapacity(60)
                .name("Section A")
                .isDeleted(false)
                .build();

        when(sectionRepository.findById("sec-1")).thenReturn(java.util.Optional.of(entity));
        when(sectionRepository.save(any())).thenReturn(entity);
        when(sectionMapper.toDto(any())).thenReturn(new SectionResponse("sec-1", "tenant-1", "dept-1", "CS", "prog-1", "B.Tech", "sem-1", "Sem 1", "year-1", "SEC-A", "Section A Updated", 80, 30, StructureStatus.ACTIVE, "Desc", false, null, null, 0L, null, null));

        com.smartclassroom.scheduler.modules.structure.dto.SectionUpdateRequest updateReq = new com.smartclassroom.scheduler.modules.structure.dto.SectionUpdateRequest(
                "Section A Updated", 80, StructureStatus.ACTIVE, "Desc"
        );

        SectionResponse response = sectionService.updateSection("sec-1", "admin-1", updateReq);
        assertNotNull(response);
        assertEquals(80, entity.getMaxCapacity());
    }
}
