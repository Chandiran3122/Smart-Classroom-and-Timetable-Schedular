package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.modules.timetable.dto.TimetableCreateRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.TimetableResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableStatus;
import com.smartclassroom.scheduler.modules.timetable.mapper.TimetableMapper;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableRepository;
import com.smartclassroom.scheduler.modules.timetable.service.impl.TimetableServiceImpl;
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
class TimetableServiceTest {

    @Mock private TimetableRepository timetableRepository;
    @Mock private TimetableEntryRepository entryRepository;
    @Mock private TimetableMapper timetableMapper;

    @InjectMocks
    private TimetableServiceImpl timetableService;

    private TimetableCreateRequest createRequest;
    private TimetableEntity entity;
    private TimetableResponse response;

    @BeforeEach
    void setUp() {
        createRequest = new TimetableCreateRequest();
        createRequest.setAcademicYearId("ay-1");
        createRequest.setAcademicTermId("at-1");
        createRequest.setDepartmentId("dept-1");
        createRequest.setProgramId("prog-1");
        createRequest.setSemesterId("sem-1");
        createRequest.setSectionId("sec-1");

        entity = TimetableEntity.builder()
                .id("tt-1")
                .tenantId("tenant-1")
                .semesterId("sem-1")
                .sectionId("sec-1")
                .status(TimetableStatus.DRAFT)
                .versionNumber(1)
                .isPublished(false)
                .isLocked(false)
                .isDeleted(false)
                .build();

        response = new TimetableResponse();
        response.setId("tt-1");
        response.setStatus(TimetableStatus.DRAFT);
        response.setVersionNumber(1);
    }

    @Test
    @DisplayName("Should create a timetable draft successfully")
    void createTimetable_Success() {
        when(timetableRepository.findTopByTenantIdAndSemesterIdAndSectionIdAndIsDeletedFalseOrderByVersionNumberDesc(any(), any(), any()))
                .thenReturn(Optional.empty());
        when(timetableRepository.save(any(TimetableEntity.class))).thenReturn(entity);
        when(timetableMapper.toDto(entity)).thenReturn(response);

        TimetableResponse result = timetableService.createTimetable("tenant-1", "user-1", createRequest);

        assertNotNull(result);
        assertEquals(TimetableStatus.DRAFT, result.getStatus());
        assertEquals(1, result.getVersionNumber());
        verify(timetableRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should auto-increment version number on second timetable")
    void createTimetable_AutoVersionIncrement() {
        when(timetableRepository.findTopByTenantIdAndSemesterIdAndSectionIdAndIsDeletedFalseOrderByVersionNumberDesc(any(), any(), any()))
                .thenReturn(Optional.of(entity));
        TimetableEntity v2entity = TimetableEntity.builder()
                .id("tt-2").tenantId("tenant-1").semesterId("sem-1").sectionId("sec-1")
                .status(TimetableStatus.DRAFT).versionNumber(2).isPublished(false).isLocked(false).isDeleted(false).build();
        when(timetableRepository.save(any())).thenReturn(v2entity);
        TimetableResponse v2response = new TimetableResponse();
        v2response.setVersionNumber(2);
        when(timetableMapper.toDto(v2entity)).thenReturn(v2response);

        TimetableResponse result = timetableService.createTimetable("tenant-1", "user-1", createRequest);
        assertEquals(2, result.getVersionNumber());
    }

    @Test
    @DisplayName("Should publish a DRAFT timetable")
    void publishTimetable_Success() {
        when(timetableRepository.findById("tt-1")).thenReturn(Optional.of(entity));
        TimetableEntity publishedEntity = TimetableEntity.builder()
                .id("tt-1").tenantId("tenant-1").semesterId("sem-1").sectionId("sec-1")
                .status(TimetableStatus.PUBLISHED).versionNumber(1).isPublished(true).isLocked(false).isDeleted(false).build();
        when(timetableRepository.save(any())).thenReturn(publishedEntity);
        TimetableResponse publishedResponse = new TimetableResponse();
        publishedResponse.setStatus(TimetableStatus.PUBLISHED);
        publishedResponse.setIsPublished(true);
        when(timetableMapper.toDto(publishedEntity)).thenReturn(publishedResponse);

        TimetableResponse result = timetableService.publishTimetable("tt-1", "user-1");

        assertNotNull(result);
        assertEquals(TimetableStatus.PUBLISHED, result.getStatus());
        assertTrue(result.getIsPublished());
    }

    @Test
    @DisplayName("Should rollback a published timetable to DRAFT")
    void rollbackTimetable_Success() {
        entity.setStatus(TimetableStatus.PUBLISHED);
        entity.setIsPublished(true);
        when(timetableRepository.findById("tt-1")).thenReturn(Optional.of(entity));
        when(timetableRepository.save(any())).thenReturn(entity);
        when(timetableMapper.toDto(entity)).thenReturn(response);

        TimetableResponse result = timetableService.rollbackTimetable("tt-1", "user-1");
        assertNotNull(result);
    }

    @Test
    @DisplayName("Should get all entries for a timetable ID")
    void getTimetableEntries_Success() {
        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of());

        List<com.smartclassroom.scheduler.modules.timetable.dto.TimetableEntryResponse> entries = timetableService.getTimetableEntries("tt-1");
        assertNotNull(entries);
        assertEquals(0, entries.size());
    }
}
