package com.smartclassroom.scheduler.service.conflict;

import com.smartclassroom.scheduler.modules.timetable.conflict.detector.*;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictRequest;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.ConflictResponseDto;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ConflictDetectionService;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.impl.ConflictDetectionServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.DayOfWeek;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConflictDetectionServiceTest {

    @Mock private TimetableEntryRepository entryRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    private ConflictDetectionService detectionService;

    @BeforeEach
    void setUp() {
        ConflictDetectionChain chain = new ConflictDetectionChain(List.of(
                new FacultyConflictDetector(),
                new RoomConflictDetector(),
                new SectionConflictDetector()
        ));
        detectionService = new ConflictDetectionServiceImpl(entryRepository, chain, eventPublisher);
    }

    @Test
    @DisplayName("Should return clean status when no entries overlap")
    void detectConflicts_CleanSchedule() {
        TimetableEntryEntity e1 = TimetableEntryEntity.builder().id("e1").facultyId("F1").roomId("R1").sectionId("S1").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();
        TimetableEntryEntity e2 = TimetableEntryEntity.builder().id("e2").facultyId("F2").roomId("R2").sectionId("S2").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-2").build();

        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of(e1, e2));

        ConflictResponseDto result = detectionService.detectConflicts(ConflictRequest.builder().timetableId("tt-1").build());

        assertNotNull(result);
        assertTrue(result.isClean());
        assertEquals(0, result.getTotalConflictsCount());
    }

    @Test
    @DisplayName("Should detect faculty double booking conflict")
    void detectConflicts_FacultyOverlap() {
        TimetableEntryEntity e1 = TimetableEntryEntity.builder().id("e1").facultyId("F1").roomId("R1").sectionId("S1").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();
        TimetableEntryEntity e2 = TimetableEntryEntity.builder().id("e2").facultyId("F1").roomId("R2").sectionId("S2").dayOfWeek(DayOfWeek.MONDAY).timeSlotId("slot-1").build();

        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of(e1, e2));

        ConflictResponseDto result = detectionService.detectConflicts(ConflictRequest.builder().timetableId("tt-1").build());

        assertNotNull(result);
        assertFalse(result.isClean());
        assertEquals(1, result.getTotalConflictsCount());
        assertEquals(1, result.getCriticalCount());
    }
}
