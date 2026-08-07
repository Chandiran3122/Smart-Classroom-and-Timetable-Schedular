package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.modules.timetable.dto.ConflictResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableConflictEntity;
import com.smartclassroom.scheduler.modules.timetable.mapper.ConflictMapper;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableConflictRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableRepository;
import com.smartclassroom.scheduler.modules.timetable.service.impl.ConflictServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConflictServiceTest {

    @Mock private TimetableConflictRepository conflictRepository;
    @Mock private TimetableEntryRepository entryRepository;
    @Mock private TimetableRepository timetableRepository;
    @Mock private ConflictMapper conflictMapper;

    @InjectMocks
    private ConflictServiceImpl conflictService;

    @BeforeEach
    void setUp() {}

    @Test
    @DisplayName("Should return empty conflicts list when no entries exist")
    void detectConflicts_NoEntries_ReturnsEmpty() {
        when(timetableRepository.existsById("tt-1")).thenReturn(true);
        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of());
        when(conflictMapper.toDtoList(any())).thenReturn(List.of());

        List<ConflictResponse> result = conflictService.detectConflicts("tt-1");

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(conflictRepository, times(1)).deleteByTimetableId("tt-1");
    }

    @Test
    @DisplayName("Should retrieve hard conflicts from repository")
    void getHardConflicts_Success() {
        TimetableConflictEntity entity = TimetableConflictEntity.builder()
                .id("c-1").timetableId("tt-1").severity(ConstraintSeverity.HARD)
                .description("Faculty double-booked").penaltyScore(Integer.MAX_VALUE).build();
        when(conflictRepository.findByTimetableIdAndSeverity("tt-1", ConstraintSeverity.HARD)).thenReturn(List.of(entity));
        ConflictResponse resp = new ConflictResponse();
        resp.setSeverity(ConstraintSeverity.HARD);
        when(conflictMapper.toDtoList(List.of(entity))).thenReturn(List.of(resp));

        List<ConflictResponse> result = conflictService.getHardConflicts("tt-1");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(ConstraintSeverity.HARD, result.get(0).getSeverity());
    }

    @Test
    @DisplayName("Should return zero hard conflict count when timetable is clean")
    void getHardConflictCount_ZeroViolations() {
        when(conflictRepository.countByTimetableIdAndSeverity("tt-1", ConstraintSeverity.HARD)).thenReturn(0);

        int count = conflictService.getHardConflictCount("tt-1");
        assertEquals(0, count);
    }
}
