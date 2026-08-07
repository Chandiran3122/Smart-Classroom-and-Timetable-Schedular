package com.smartclassroom.scheduler.service.student;

import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.AttendanceSummaryResponse;
import com.smartclassroom.scheduler.modules.student.dto.StudentDashboardResponse;
import com.smartclassroom.scheduler.modules.student.dto.TimetableResponse;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.*;
import com.smartclassroom.scheduler.modules.student.service.StudentPortalService;
import com.smartclassroom.scheduler.modules.student.service.impl.StudentPortalServiceImpl;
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
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentPortalServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private FacultyRepository facultyRepository;
    @Mock private SubjectRepository subjectRepository;
    @Mock private RoomRepository roomRepository;
    @Mock private TimetableEntryRepository entryRepository;
    @Mock private TimeSlotRepository timeSlotRepository;
    @Mock private AttendanceRepository attendanceRepository;
    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private AnnouncementRepository announcementRepository;
    @Mock private AnnouncementReadStatusRepository readStatusRepository;
    @Mock private AcademicCalendarRepository calendarRepository;
    @Mock private LearningResourceRepository resourceRepository;
    @Mock private ResourceDownloadHistoryRepository downloadHistoryRepository;
    @Mock private DepartmentRepository departmentRepository;
    @Mock private ProgramRepository programRepository;
    @Mock private SemesterRepository semesterRepository;
    @Mock private SectionRepository sectionRepository;
    @Mock private AttendanceMapper attendanceMapper;
    @Mock private ApplicationEventPublisher eventPublisher;

    private StudentPortalService portalService;

    @BeforeEach
    void setUp() {
        portalService = new StudentPortalServiceImpl(
                studentRepository, facultyRepository, subjectRepository, roomRepository,
                entryRepository, timeSlotRepository, attendanceRepository, leaveRepository,
                announcementRepository, readStatusRepository, calendarRepository, resourceRepository,
                downloadHistoryRepository, departmentRepository, programRepository, semesterRepository,
                sectionRepository, attendanceMapper
        );
    }

    @Test
    @DisplayName("Should generate attendance summary calculations correctly")
    void getAttendanceSummary_Success() {
        AttendanceEntity record1 = AttendanceEntity.builder()
                .studentId("stud-1")
                .subjectId("SUB-1")
                .attendanceStatus(AttendanceStatus.PRESENT)
                .markedTime(LocalDateTime.of(2026, 7, 24, 10, 0))
                .build();

        AttendanceEntity record2 = AttendanceEntity.builder()
                .studentId("stud-1")
                .subjectId("SUB-1")
                .attendanceStatus(AttendanceStatus.ABSENT)
                .markedTime(LocalDateTime.of(2026, 7, 25, 10, 0))
                .build();

        when(attendanceRepository.findByStudentIdAndIsDeletedFalse("stud-1")).thenReturn(List.of(record1, record2));
        when(attendanceMapper.toDtoList(any())).thenReturn(List.of(
                AttendanceResponse.builder().attendanceStatus(AttendanceStatus.PRESENT).build(),
                AttendanceResponse.builder().attendanceStatus(AttendanceStatus.ABSENT).build()
        ));

        AttendanceSummaryResponse summary = portalService.getAttendanceSummary("tenant-1", "stud-1");

        assertNotNull(summary);
        assertEquals(50.0, summary.getOverallPercentage());
        assertEquals(2, summary.getHistory().size()); // mapped from toDtoList
        assertTrue(summary.getSubjectPercentages().containsKey("SUB-1"));
        assertEquals(50.0, summary.getSubjectPercentages().get("SUB-1"));
    }

    @Test
    @DisplayName("Should get student dashboard payload successfully")
    void getDashboard_Success() {
        StudentEntity student = StudentEntity.builder()
                .id("stud-1")
                .currentAcademicYearId("AY-1")
                .semesterId("SEM-1")
                .departmentId("DEP-1")
                .programId("PROG-1")
                .sectionId("SEC-1")
                .mentorFacultyId("FAC-1")
                .build();

        when(studentRepository.findById("stud-1")).thenReturn(Optional.of(student));
        when(entryRepository.findByTimetableIdAndSectionId("tt-1", "SEC-1")).thenReturn(List.of());
        when(attendanceRepository.findByStudentIdAndIsDeletedFalse("stud-1")).thenReturn(List.of());
        when(calendarRepository.findByTenantIdAndEventDateBetweenAndIsDeletedFalseOrderByEventDateAsc(any(), any(), any())).thenReturn(List.of());
        when(announcementRepository.findTargetAnnouncements(any(), any(), any(), any())).thenReturn(List.of());
        when(leaveRepository.findByFacultyId("stud-1")).thenReturn(List.of());

        StudentDashboardResponse dashboard = portalService.getDashboard("tenant-1", "stud-1");

        assertNotNull(dashboard);
        assertEquals(100.0, dashboard.getOverallAttendancePercentage()); // empty list defaults to 100%
        assertNotNull(dashboard.getAttendancePrediction());
        assertNotNull(dashboard.getPerformancePrediction());
        assertNotNull(dashboard.getScheduleSuggestion());
    }
}
