package com.smartclassroom.scheduler.service;

import com.smartclassroom.scheduler.modules.timetable.dto.ValidationResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableConflictEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableConflictRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.timetable.service.impl.ValidationServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ValidationServiceTest {

    @Mock private TimetableConflictRepository conflictRepository;
    @Mock private TimetableEntryRepository entryRepository;

    @InjectMocks
    private ValidationServiceImpl validationService;

    @Test
    @DisplayName("Should return VALID when no hard conflicts exist")
    void validateTimetable_NoHardConflicts_IsValid() {
        when(conflictRepository.findByTimetableIdAndSeverity("tt-1", ConstraintSeverity.HARD)).thenReturn(List.of());
        when(conflictRepository.findByTimetableIdAndSeverity("tt-1", ConstraintSeverity.SOFT)).thenReturn(List.of());
        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of());

        ValidationResponse result = validationService.validateTimetable("tt-1");

        assertNotNull(result);
        assertTrue(result.isValid());
        assertEquals(0, result.getHardViolationCount());
        assertEquals(0, result.getSoftPenaltyScore());
    }

    @Test
    @DisplayName("Should return INVALID when hard conflicts exist")
    void validateTimetable_WithHardConflicts_IsInvalid() {
        TimetableConflictEntity hardConflict = TimetableConflictEntity.builder()
                .id("c-1").timetableId("tt-1").severity(ConstraintSeverity.HARD)
                .description("Faculty double-booked").penaltyScore(Integer.MAX_VALUE).build();
        when(conflictRepository.findByTimetableIdAndSeverity("tt-1", ConstraintSeverity.HARD)).thenReturn(List.of(hardConflict));
        when(conflictRepository.findByTimetableIdAndSeverity("tt-1", ConstraintSeverity.SOFT)).thenReturn(List.of());
        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of());

        ValidationResponse result = validationService.validateTimetable("tt-1");

        assertNotNull(result);
        assertFalse(result.isValid());
        assertEquals(1, result.getHardViolationCount());
    }
}
