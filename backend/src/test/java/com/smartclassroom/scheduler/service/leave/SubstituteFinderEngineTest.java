package com.smartclassroom.scheduler.service.leave;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultySubjectEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultySubjectRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyWorkloadRepository;
import com.smartclassroom.scheduler.modules.leave.dto.SubstituteCandidateDto;
import com.smartclassroom.scheduler.modules.leave.repository.FacultySubstitutionRepository;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import com.smartclassroom.scheduler.modules.leave.service.impl.SubstituteFinderEngineImpl;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SubstituteFinderEngineTest {

    @Mock private FacultyRepository facultyRepository;
    @Mock private FacultySubjectRepository facultySubjectRepository;
    @Mock private FacultyWorkloadRepository facultyWorkloadRepository;
    @Mock private TimetableEntryRepository timetableEntryRepository;
    @Mock private FacultySubstitutionRepository substitutionRepository;

    private SubstituteFinderEngine substituteFinderEngine;

    @BeforeEach
    void setUp() {
        substituteFinderEngine = new SubstituteFinderEngineImpl(
                facultyRepository, facultySubjectRepository, facultyWorkloadRepository,
                timetableEntryRepository, substitutionRepository
        );
    }

    @Test
    @DisplayName("Should find qualified substitute candidates excluding original faculty")
    void findQualifiedSubstitutes_Success() {
        FacultyEntity f1 = FacultyEntity.builder().id("FAC-1").fullName("John Doe").departmentId("DEP-1").build();
        FacultyEntity f2 = FacultyEntity.builder().id("FAC-2").fullName("Jane Smith").departmentId("DEP-1").build();

        FacultySubjectEntity subjectMapping = FacultySubjectEntity.builder()
                .facultyId("FAC-2")
                .subjectId("SUB-1")
                .isQualified(true)
                .build();

        FacultyWorkloadEntity workload = FacultyWorkloadEntity.builder()
                .facultyId("FAC-2")
                .maxWeeklyHours(16)
                .currentAssignedHours(10)
                .build();

        when(facultyRepository.findById("FAC-1")).thenReturn(Optional.of(f1));
        when(facultyRepository.findByTenantIdAndIsDeletedFalse("tenant-1")).thenReturn(List.of(f1, f2));
        when(facultySubjectRepository.findByFacultyIdAndSubjectId("FAC-2", "SUB-1")).thenReturn(Optional.of(subjectMapping));
        when(timetableEntryRepository.findByFacultyIdAndDayOfWeekAndTimeSlotId("FAC-2", LocalDate.now().getDayOfWeek(), "slot-1")).thenReturn(List.of());
        when(substitutionRepository.findBySubstituteFacultyIdAndSubstitutionDate("FAC-2", LocalDate.now())).thenReturn(List.of());
        when(facultyWorkloadRepository.findByFacultyId("FAC-2")).thenReturn(Optional.of(workload));

        List<SubstituteCandidateDto> candidates = substituteFinderEngine.findQualifiedSubstitutes(
                "tenant-1", "SUB-1", "slot-1", LocalDate.now(), "FAC-1"
        );

        assertNotNull(candidates);
        assertEquals(1, candidates.size());
        assertEquals("FAC-2", candidates.get(0).getFacultyId());
        assertTrue(candidates.get(0).isQualifiedForSubject());
    }
}
