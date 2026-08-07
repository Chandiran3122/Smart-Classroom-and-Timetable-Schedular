package com.smartclassroom.scheduler.service.faculty;

import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceCorrectionRepository;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceCorrectionService;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyDashboardResponse;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyTimetableResponse;
import com.smartclassroom.scheduler.modules.faculty.dto.WorkloadResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.ClassNoteEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.FacultyPortalMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.*;
import com.smartclassroom.scheduler.modules.faculty.service.FacultyPortalService;
import com.smartclassroom.scheduler.modules.faculty.service.impl.FacultyPortalServiceImpl;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.repository.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FacultyPortalServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private FacultyRepository facultyRepository;
    @Mock private SubjectRepository subjectRepository;
    @Mock private RoomRepository roomRepository;
    @Mock private TimetableEntryRepository entryRepository;
    @Mock private TimeSlotRepository timeSlotRepository;
    @Mock private AttendanceRepository attendanceRepository;
    @Mock private AttendanceCorrectionRepository correctionRepository;
    @Mock private AttendanceCorrectionService correctionService;
    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private AnnouncementRepository announcementRepository;
    @Mock private AnnouncementReadStatusRepository readStatusRepository;
    @Mock private LearningResourceRepository resourceRepository;
    @Mock private ResourceDownloadHistoryRepository downloadHistoryRepository;
    @Mock private DepartmentRepository departmentRepository;
    @Mock private ProgramRepository programRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private SectionRepository sectionRepository;
    @Mock private ClassNoteRepository classNoteRepository;
    @Mock private AuditLogRepository auditLogRepository;
    @Mock private FacultyWorkloadRepository workloadRepository;
    @Mock private FacultyPortalMapper portalMapper;
    @Mock private AttendanceMapper attendanceMapper;
    @Mock private ApplicationEventPublisher eventPublisher;

    private FacultyPortalService portalService;

    @BeforeEach
    void setUp() {
        portalService = new FacultyPortalServiceImpl(
                studentRepository, facultyRepository, subjectRepository, roomRepository,
                entryRepository, timeSlotRepository, attendanceRepository, correctionRepository,
                correctionService, leaveRepository, announcementRepository, readStatusRepository,
                resourceRepository, downloadHistoryRepository, departmentRepository, programRepository,
                semesterRepository, sectionRepository, classNoteRepository, auditLogRepository,
                workloadRepository, portalMapper, attendanceMapper, eventPublisher
        );
    }

    @Test
    @DisplayName("Should gather faculty dashboard details successfully")
    void getDashboard_Success() {
        FacultyEntity faculty = FacultyEntity.builder()
                .id("fac-1")
                .fullName("Dr. John Doe")
                .departmentId("DEP-1")
                .build();

        FacultyWorkloadEntity workload = FacultyWorkloadEntity.builder()
                .facultyId("fac-1")
                .maxWeeklyHours(20)
                .minWeeklyHours(10)
                .lectureHours(12)
                .labHours(4)
                .currentAssignedHours(16)
                .remainingCapacity(4)
                .isOverloaded(false)
                .build();

        when(facultyRepository.findById("fac-1")).thenReturn(Optional.of(faculty));
        when(workloadRepository.findByFacultyId("fac-1")).thenReturn(Optional.of(workload));
        when(entryRepository.findByTimetableIdAndFacultyId("tt-1", "fac-1")).thenReturn(List.of());

        FacultyDashboardResponse dashboard = portalService.getDashboard("tenant-1", "fac-1");

        assertNotNull(dashboard);
        assertEquals(16, dashboard.getTeachingWorkload().getTotalAssignedHours());
        assertFalse(dashboard.getTeachingWorkload().isOverloaded());
        verify(eventPublisher, times(1)).publishEvent(any());
        verify(auditLogRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should save or update class session notes successfully")
    void recordClassNote_Success() {
        ClassNoteEntity note = ClassNoteEntity.builder()
                .id("note-1")
                .timetableEntryId("entry-1")
                .noteDate(LocalDate.now())
                .content("Initial notes")
                .build();

        when(classNoteRepository.findByTenantIdAndTimetableEntryIdAndNoteDate("tenant-1", "entry-1", LocalDate.now()))
                .thenReturn(Optional.of(note));
        when(classNoteRepository.save(any(ClassNoteEntity.class))).thenAnswer(i -> i.getArguments()[0]);

        portalService.recordClassNote("tenant-1", "fac-1", "entry-1", LocalDate.now(), "Updated notes");

        verify(classNoteRepository, times(1)).save(any(ClassNoteEntity.class));
        verify(eventPublisher, times(1)).publishEvent(any());
        verify(auditLogRepository, times(1)).save(any());
    }
}
