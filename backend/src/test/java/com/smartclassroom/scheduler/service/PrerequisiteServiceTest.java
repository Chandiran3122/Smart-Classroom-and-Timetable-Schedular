package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteCreateRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.PrerequisiteType;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectPrerequisiteEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.PrerequisiteMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectPrerequisiteRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl.PrerequisiteServiceImpl;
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
class PrerequisiteServiceTest {

    @InjectMocks
    private PrerequisiteServiceImpl prerequisiteService;

    @Mock
    private SubjectPrerequisiteRepository prerequisiteRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private PrerequisiteMapper prerequisiteMapper;

    private PrerequisiteCreateRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = new PrerequisiteCreateRequest(
                "subj-2", "subj-1", PrerequisiteType.PREREQUISITE, "C", true, "DS prerequisite for Advanced Algorithms"
        );
    }

    @Test
    @DisplayName("Should add prerequisite rule when valid")
    void shouldAddPrerequisite() {
        SubjectEntity target = SubjectEntity.builder().id("subj-2").code("CS201").name("Algorithms").build();
        SubjectEntity prereq = SubjectEntity.builder().id("subj-1").code("CS101").name("Data Structures").build();

        when(subjectRepository.findById("subj-2")).thenReturn(Optional.of(target));
        when(subjectRepository.findById("subj-1")).thenReturn(Optional.of(prereq));
        when(prerequisiteRepository.existsBySubjectIdAndPrerequisiteSubjectId("subj-2", "subj-1")).thenReturn(false);
        when(prerequisiteRepository.findByTenantId("tenant-1")).thenReturn(List.of());

        SubjectPrerequisiteEntity saved = SubjectPrerequisiteEntity.builder()
                .id("pre-1")
                .tenantId("tenant-1")
                .subjectId("subj-2")
                .prerequisiteSubjectId("subj-1")
                .build();

        when(prerequisiteRepository.save(any())).thenReturn(saved);
        when(prerequisiteMapper.toDto(any())).thenReturn(new PrerequisiteResponse("pre-1", "tenant-1", "subj-2", "CS201", "Algorithms", "subj-1", "CS101", "Data Structures", PrerequisiteType.PREREQUISITE, "C", true, "Desc", null, null));

        PrerequisiteResponse response = prerequisiteService.addPrerequisite("tenant-1", "admin-1", createRequest);

        assertNotNull(response);
        assertEquals("pre-1", response.getId());
    }

    @Test
    @DisplayName("Should throw BadRequestException when subject is prerequisite of itself")
    void shouldThrowExceptionWhenSelfPrerequisite() {
        PrerequisiteCreateRequest selfReq = new PrerequisiteCreateRequest(
                "subj-1", "subj-1", PrerequisiteType.PREREQUISITE, "C", true, "Self"
        );

        assertThrows(BadRequestException.class, () -> prerequisiteService.addPrerequisite("tenant-1", "admin-1", selfReq));
    }

    @Test
    @DisplayName("Should throw BadRequestException when circular dependency is detected")
    void shouldThrowExceptionWhenCircularDependencyDetected() {
        SubjectEntity target = SubjectEntity.builder().id("subj-1").code("CS101").name("DS").build();
        SubjectEntity prereq = SubjectEntity.builder().id("subj-2").code("CS201").name("Algo").build();

        when(subjectRepository.findById("subj-1")).thenReturn(Optional.of(target));
        when(subjectRepository.findById("subj-2")).thenReturn(Optional.of(prereq));
        when(prerequisiteRepository.existsBySubjectIdAndPrerequisiteSubjectId("subj-1", "subj-2")).thenReturn(false);

        // Existing rule: CS201 depends on CS101 (CS201 -> CS101)
        SubjectPrerequisiteEntity existingRule = SubjectPrerequisiteEntity.builder()
                .id("pre-ex")
                .tenantId("tenant-1")
                .subjectId("subj-2")
                .prerequisiteSubjectId("subj-1")
                .build();

        when(prerequisiteRepository.findByTenantId("tenant-1")).thenReturn(List.of(existingRule));

        // Now trying to add: CS101 depends on CS201 (CS101 -> CS201), creating cycle CS101 -> CS201 -> CS101
        PrerequisiteCreateRequest cycleReq = new PrerequisiteCreateRequest("subj-1", "subj-2", PrerequisiteType.PREREQUISITE, "C", true, "Cycle");

        assertThrows(BadRequestException.class, () -> prerequisiteService.addPrerequisite("tenant-1", "admin-1", cycleReq));
    }
}
