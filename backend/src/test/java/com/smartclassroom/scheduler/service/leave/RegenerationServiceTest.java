package com.smartclassroom.scheduler.service.leave;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationResponseDto;
import com.smartclassroom.scheduler.modules.leave.dto.ImpactAnalysisResponse;
import com.smartclassroom.scheduler.modules.leave.dto.RegenerationRequest;
import com.smartclassroom.scheduler.modules.leave.repository.*;
import com.smartclassroom.scheduler.modules.leave.service.ImpactAnalysisService;
import com.smartclassroom.scheduler.modules.leave.service.RegenerationService;
import com.smartclassroom.scheduler.modules.leave.service.RoomBlockoutService;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import com.smartclassroom.scheduler.modules.leave.service.impl.RegenerationServiceImpl;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegenerationServiceTest {

    @Mock private TimetableEntryRepository entryRepository;
    @Mock private TimetableSnapshotRepository snapshotRepository;
    @Mock private ImpactAnalysisService impactAnalysisService;
    @Mock private org.springframework.context.ApplicationEventPublisher eventPublisher;

    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private RoomBlockoutRepository blockoutRepository;
    @Mock private EmergencyEventRepository emergencyEventRepository;
    @Mock private TimeSlotRepository timeSlotRepository;
    @Mock private FacultyRepository facultyRepository;
    @Mock private FacultySubstitutionRepository substitutionRepository;
    @Mock private SubstituteFinderEngine substituteFinderEngine;
    @Mock private RoomBlockoutService roomBlockoutService;

    private RegenerationService regenerationService;

    @BeforeEach
    void setUp() {
        regenerationService = new RegenerationServiceImpl(
                entryRepository, snapshotRepository, impactAnalysisService, new ObjectMapper(), eventPublisher,
                leaveRepository, blockoutRepository, emergencyEventRepository, timeSlotRepository,
                facultyRepository, substitutionRepository, substituteFinderEngine, roomBlockoutService
        );
    }

    @Test
    @DisplayName("Should confirm and perform daily timetable regeneration with snapshot creation")
    void confirmRegeneration_Success() {
        RegenerationRequest request = RegenerationRequest.builder()
                .timetableId("tt-1")
                .targetDate(LocalDate.now())
                .autoResolveConflicts(true)
                .build();

        ImpactAnalysisResponse impact = ImpactAnalysisResponse.builder()
                .affectedClassesCount(2)
                .affectedFacultyCount(1)
                .affectedStudentsCount(80)
                .affectedRoomsCount(1)
                .build();

        TimetableEntryEntity entry = TimetableEntryEntity.builder()
                .id("entry-1")
                .tenantId("tenant-1")
                .timetableId("tt-1")
                .dayOfWeek(LocalDate.now().getDayOfWeek())
                .timeSlotId("slot-1")
                .facultyId("FAC-1")
                .roomId("ROOM-1")
                .build();

        when(entryRepository.findByTimetableId("tt-1")).thenReturn(List.of(entry));
        when(impactAnalysisService.analyzeImpact("tt-1", request.getTargetDate())).thenReturn(impact);

        DynamicRegenerationResponseDto result = regenerationService.confirmRegeneration(
                "tenant-1", "user-1", request
        );

        assertNotNull(result);
        assertTrue(result.isSuccess());
        assertEquals(2, result.getTotalImpactedSessions());
    }
}
