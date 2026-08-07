package com.smartclassroom.scheduler.modules.student.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentEntity;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramEntity;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.dto.*;
import com.smartclassroom.scheduler.modules.student.dto.ai.*;
import com.smartclassroom.scheduler.modules.student.entity.*;
import com.smartclassroom.scheduler.modules.student.repository.*;
import com.smartclassroom.scheduler.modules.student.service.StudentPortalService;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentPortalServiceImpl implements StudentPortalService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;
    private final RoomRepository roomRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final AttendanceRepository attendanceRepository;
    private final FacultyLeaveRepository leaveRepository;
    private final AnnouncementRepository announcementRepository;
    private final AnnouncementReadStatusRepository readStatusRepository;
    private final AcademicCalendarRepository calendarRepository;
    private final LearningResourceRepository resourceRepository;
    private final ResourceDownloadHistoryRepository downloadHistoryRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final SectionRepository sectionRepository;
    private final AttendanceMapper attendanceMapper;

    public StudentPortalServiceImpl(StudentRepository studentRepository,
                                    FacultyRepository facultyRepository,
                                    SubjectRepository subjectRepository,
                                    RoomRepository roomRepository,
                                    TimetableEntryRepository entryRepository,
                                    TimeSlotRepository timeSlotRepository,
                                    AttendanceRepository attendanceRepository,
                                    FacultyLeaveRepository leaveRepository,
                                    AnnouncementRepository announcementRepository,
                                    AnnouncementReadStatusRepository readStatusRepository,
                                    AcademicCalendarRepository calendarRepository,
                                    LearningResourceRepository resourceRepository,
                                    ResourceDownloadHistoryRepository downloadHistoryRepository,
                                    DepartmentRepository departmentRepository,
                                    ProgramRepository programRepository,
                                    SemesterRepository semesterRepository,
                                    SectionRepository sectionRepository,
                                    AttendanceMapper attendanceMapper) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.roomRepository = roomRepository;
        this.entryRepository = entryRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.attendanceRepository = attendanceRepository;
        this.leaveRepository = leaveRepository;
        this.announcementRepository = announcementRepository;
        this.readStatusRepository = readStatusRepository;
        this.calendarRepository = calendarRepository;
        this.resourceRepository = resourceRepository;
        this.downloadHistoryRepository = downloadHistoryRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.sectionRepository = sectionRepository;
        this.attendanceMapper = attendanceMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDashboardResponse getDashboard(String tenantId, String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        // 1. Get today's classes
        List<TimetableResponse> todayClasses = getTimetable(tenantId, studentId, "DAILY");

        // 2. Find next class
        LocalTime now = LocalTime.now();
        TimetableResponse nextClass = todayClasses.stream()
                .filter(c -> c.getStartTime().isAfter(now))
                .min(Comparator.comparing(TimetableResponse::getStartTime))
                .orElse(null);

        // 3. Overall Attendance percentage
        AttendanceSummaryResponse attendance = getAttendanceSummary(tenantId, studentId);

        // 4. Upcoming exams (next 30 days)
        List<AcademicCalendarResponse> exams = getAcademicCalendar(tenantId, LocalDate.now(), LocalDate.now().plusDays(30)).stream()
                .filter(c -> "EXAMINATION".equalsIgnoreCase(c.getEventType()))
                .toList();

        // 5. Recent announcements (top 5)
        List<AnnouncementResponse> recentAnnouncements = getAnnouncements(tenantId, studentId).stream()
                .limit(5)
                .toList();

        // 6. Pending leave requests
        List<LeaveResponseDto> pendingLeaves = getLeaveHistory(tenantId, studentId).stream()
                .filter(l -> l.getLeaveStatus() == LeaveStatus.SUBMITTED || l.getLeaveStatus() == LeaveStatus.PENDING_APPROVAL)
                .toList();

        // 7. AI Insight Preparation Mocks
        AttendancePrediction attPred = AttendancePrediction.builder()
                .predictedPercentage(Math.max(attendance.getOverallPercentage(), 80.0))
                .trend(attendance.getOverallPercentage() >= 85.0 ? "IMPROVING" : "STABLE")
                .riskLevel(attendance.getOverallPercentage() >= 75.0 ? "LOW" : "HIGH")
                .build();

        PerformancePrediction perfPred = PerformancePrediction.builder()
                .predictedGPA(3.5)
                .riskOfFailure(attendance.getOverallPercentage() < 75.0)
                .factors(attendance.getOverallPercentage() < 75.0 ? List.of("Attendance below threshold") : List.of("Excellent engagement"))
                .build();

        ScheduleSuggestion schedSug = ScheduleSuggestion.builder()
                .suggestedStudyHours(15)
                .suggestedTimeSlots(List.of("17:00-19:00", "19:00-21:00"))
                .rationale("Focus on subject revisions for upcoming exams.")
                .build();

        List<RiskAlert> alerts = new ArrayList<>();
        if (attendance.getOverallPercentage() < 75.0) {
            alerts.add(RiskAlert.builder()
                    .alertType("ATTENDANCE_RISK")
                    .severity("CRITICAL")
                    .message("Your overall attendance is below the 75% requirement.")
                    .build());
        }

        return StudentDashboardResponse.builder()
                .todayClasses(todayClasses)
                .nextClass(nextClass)
                .overallAttendancePercentage(attendance.getOverallPercentage())
                .upcomingExams(exams)
                .recentAnnouncements(recentAnnouncements)
                .pendingLeaves(pendingLeaves)
                .alerts(alerts)
                .attendancePrediction(attPred)
                .performancePrediction(perfPred)
                .scheduleSuggestion(schedSug)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimetableResponse> getTimetable(String tenantId, String studentId, String viewType) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        List<TimetableEntryEntity> entries = entryRepository.findByTimetableIdAndSectionId(
                "tt-1", student.getSectionId() // Assumes active timetable is "tt-1"
        );

        if ("DAILY".equalsIgnoreCase(viewType)) {
            entries = entries.stream()
                    .filter(e -> e.getDayOfWeek() == LocalDate.now().getDayOfWeek())
                    .toList();
        }

        List<TimetableResponse> list = new ArrayList<>();
        for (TimetableEntryEntity e : entries) {
            TimeSlotEntity slot = timeSlotRepository.findById(e.getTimeSlotId()).orElse(null);
            SubjectEntity subject = subjectRepository.findById(e.getSubjectId()).orElse(null);
            FacultyEntity faculty = facultyRepository.findById(e.getFacultyId()).orElse(null);
            RoomEntity room = roomRepository.findById(e.getRoomId()).orElse(null);

            list.add(TimetableResponse.builder()
                    .id(e.getId())
                    .dayOfWeek(e.getDayOfWeek().name())
                    .timeSlotId(e.getTimeSlotId())
                    .startTime(slot != null ? slot.getStartTime() : LocalTime.MIN)
                    .endTime(slot != null ? slot.getEndTime() : LocalTime.MAX)
                    .subjectId(e.getSubjectId())
                    .subjectCode(subject != null ? subject.getCode() : "Unknown")
                    .subjectName(subject != null ? subject.getName() : "Unknown Subject")
                    .facultyId(e.getFacultyId())
                    .facultyName(faculty != null ? faculty.getFullName() : "Unknown Faculty")
                    .roomId(e.getRoomId())
                    .roomCode(room != null ? room.getRoomCode() : "Unknown")
                    .roomType(room != null ? room.getRoomType().name() : "LECTURE")
                    .sectionId(e.getSectionId())
                    .batchId(e.getBatchId())
                    .durationMinutes(e.getDurationMinutes())
                    .entryType(e.getEntryType().name())
                    .build());
        }

        list.sort(Comparator.comparing(TimetableResponse::getStartTime));
        return list;
    }

    @Override
    @Transactional(readOnly = true)
    public AttendanceSummaryResponse getAttendanceSummary(String tenantId, String studentId) {
        List<AttendanceEntity> records = attendanceRepository.findByStudentIdAndIsDeletedFalse(studentId);
        if (records.isEmpty()) {
            return AttendanceSummaryResponse.builder()
                    .overallPercentage(100.0)
                    .subjectPercentages(Map.of())
                    .monthlyPercentages(Map.of())
                    .history(List.of())
                    .build();
        }

        int total = records.size();
        long present = records.stream().filter(r -> 
                r.getAttendanceStatus() == AttendanceStatus.PRESENT || 
                r.getAttendanceStatus() == AttendanceStatus.LATE ||
                r.getAttendanceStatus() == AttendanceStatus.EXCUSED ||
                r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE ||
                r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
        ).count();

        double overallPct = ((double) present / total) * 100.0;

        // Subject grouping
        Map<String, List<AttendanceEntity>> bySubject = records.stream()
                .collect(Collectors.groupingBy(AttendanceEntity::getSubjectId));
        Map<String, Double> subjectPercentages = new HashMap<>();
        bySubject.forEach((subjId, list) -> {
            long att = list.stream().filter(r -> 
                    r.getAttendanceStatus() == AttendanceStatus.PRESENT || 
                    r.getAttendanceStatus() == AttendanceStatus.LATE ||
                    r.getAttendanceStatus() == AttendanceStatus.EXCUSED ||
                    r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE ||
                    r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
            ).count();
            subjectPercentages.put(subjId, ((double) att / list.size()) * 100.0);
        });

        // Monthly grouping
        Map<String, List<AttendanceEntity>> byMonth = records.stream()
                .collect(Collectors.groupingBy(r -> r.getMarkedTime().getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH)));
        Map<String, Double> monthlyPercentages = new HashMap<>();
        byMonth.forEach((month, list) -> {
            long att = list.stream().filter(r -> 
                    r.getAttendanceStatus() == AttendanceStatus.PRESENT || 
                    r.getAttendanceStatus() == AttendanceStatus.LATE ||
                    r.getAttendanceStatus() == AttendanceStatus.EXCUSED ||
                    r.getAttendanceStatus() == AttendanceStatus.MEDICAL_LEAVE ||
                    r.getAttendanceStatus() == AttendanceStatus.ON_DUTY
            ).count();
            monthlyPercentages.put(month, ((double) att / list.size()) * 100.0);
        });

        List<AttendanceResponse> history = attendanceMapper.toDtoList(records);

        return AttendanceSummaryResponse.builder()
                .overallPercentage(Math.round(overallPct * 100.0) / 100.0)
                .subjectPercentages(subjectPercentages)
                .monthlyPercentages(monthlyPercentages)
                .history(history)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementResponse> getAnnouncements(String tenantId, String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        List<AnnouncementEntity> list = announcementRepository.findTargetAnnouncements(
                tenantId, student.getDepartmentId(), student.getSectionId(), student.getMentorFacultyId()
        );

        List<AnnouncementReadStatusEntity> readLogs = readStatusRepository.findByStudentId(studentId);
        Set<String> readAnnouncementIds = readLogs.stream()
                .map(AnnouncementReadStatusEntity::getAnnouncementId)
                .collect(Collectors.toSet());

        return list.stream().<AnnouncementResponse>map(a -> {
            FacultyEntity faculty = a.getFacultyId() != null ? facultyRepository.findById(a.getFacultyId()).orElse(null) : null;
            return AnnouncementResponse.builder()
                    .id(a.getId())
                    .title(a.getTitle())
                    .content(a.getContent())
                    .announcementType(a.getAnnouncementType())
                    .facultyId(a.getFacultyId())
                    .facultyName(faculty != null ? faculty.getFullName() : "System Administrator")
                    .isPinned(a.getIsPinned())
                    .isRead(readAnnouncementIds.contains(a.getId()))
                    .createdAt(a.getCreatedAt())
                    .build();
        }).toList();
    }

    @Override
    @Transactional
    public void markAnnouncementAsRead(String tenantId, String studentId, String announcementId) {
        Optional<AnnouncementReadStatusEntity> existing = readStatusRepository
                .findByTenantIdAndAnnouncementIdAndStudentId(tenantId, announcementId, studentId);

        if (existing.isEmpty()) {
            AnnouncementReadStatusEntity entity = AnnouncementReadStatusEntity.builder()
                    .tenantId(tenantId)
                    .announcementId(announcementId)
                    .studentId(studentId)
                    .readAt(LocalDateTime.now())
                    .build();
            readStatusRepository.save(entity);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<AcademicCalendarResponse> getAcademicCalendar(String tenantId, LocalDate start, LocalDate end) {
        List<AcademicCalendarEntity> list = calendarRepository.findByTenantIdAndEventDateBetweenAndIsDeletedFalseOrderByEventDateAsc(
                tenantId, start, end
        );
        return list.stream().map(c -> AcademicCalendarResponse.builder()
                .id(c.getId())
                .title(c.getTitle())
                .eventDate(c.getEventDate())
                .eventType(c.getEventType())
                .description(c.getDescription())
                .build()).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentProfileResponse getProfile(String tenantId, String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        return StudentProfileResponse.builder()
                .id(student.getId())
                .universityRegistrationNumber(student.getUniversityRegistrationNumber())
                .rollNumber(student.getRollNumber())
                .admissionNumber(student.getAdmissionNumber())
                .fullName(student.getFullName())
                .gender(student.getGender())
                .dateOfBirth(student.getDateOfBirth())
                .bloodGroup(student.getBloodGroup())
                .email(student.getEmail())
                .phoneNumber(student.getPhoneNumber())
                .guardianName(student.getGuardianName())
                .guardianContact(student.getGuardianContact())
                .emergencyContact(student.getEmergencyContact())
                .permanentAddress(student.getPermanentAddress())
                .communicationAddress(student.getCommunicationAddress())
                .profilePhotoUrl(student.getProfilePhotoUrl())
                .status(student.getCurrentStatus().name())
                .build();
    }

    @Override
    @Transactional
    public StudentProfileResponse updateProfile(String tenantId, String studentId, StudentProfileResponse request) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        student.setPhoneNumber(request.getPhoneNumber());
        student.setEmergencyContact(request.getEmergencyContact());
        student.setCommunicationAddress(request.getCommunicationAddress());
        student.setProfilePhotoUrl(request.getProfilePhotoUrl());
        studentRepository.save(student);

        return getProfile(tenantId, studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public AcademicRecordResponse getAcademicRecord(String tenantId, String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        DepartmentEntity department = departmentRepository.findById(student.getDepartmentId()).orElse(null);
        ProgramEntity program = programRepository.findById(student.getProgramId()).orElse(null);
        SemesterEntity semester = semesterRepository.findById(student.getSemesterId()).orElse(null);
        SectionEntity section = sectionRepository.findById(student.getSectionId()).orElse(null);

        // Fetch subjects in section
        List<TimetableEntryEntity> entries = entryRepository.findByTimetableIdAndSectionId("tt-1", student.getSectionId());
        Set<String> subjectIds = entries.stream().map(TimetableEntryEntity::getSubjectId).collect(Collectors.toSet());

        List<AcademicRecordResponse.SubjectDetailDto> subjectDetails = new ArrayList<>();
        for (String subId : subjectIds) {
            SubjectEntity subject = subjectRepository.findById(subId).orElse(null);
            if (subject != null) {
                // Find instructor name
                String instructorName = entries.stream()
                        .filter(e -> e.getSubjectId().equals(subId))
                        .findFirst()
                        .flatMap(e -> facultyRepository.findById(e.getFacultyId()))
                        .map(FacultyEntity::getFullName)
                        .orElse("Unknown");

                subjectDetails.add(AcademicRecordResponse.SubjectDetailDto.builder()
                        .subjectId(subId)
                        .subjectCode(subject.getCode())
                        .subjectName(subject.getName())
                        .credits(subject.getCredits())
                        .instructorName(instructorName)
                        .build());
            }
        }

        return AcademicRecordResponse.builder()
                .studentId(studentId)
                .departmentId(student.getDepartmentId())
                .departmentName(department != null ? department.getName() : "Unknown Department")
                .programId(student.getProgramId())
                .programName(program != null ? program.getName() : "Unknown Program")
                .currentSemesterId(student.getSemesterId())
                .currentSemesterName(semester != null ? semester.getName() : "Unknown Semester")
                .sectionId(student.getSectionId())
                .sectionCode(section != null ? section.getCode() : "Unknown Section")
                .cgpa(student.getCgpa().doubleValue())
                .earnedCredits(student.getEarnedCredits())
                .enrolledSubjects(subjectDetails)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LearningResourceResponse> getLearningResources(String tenantId, String studentId) {
        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found."));

        List<TimetableEntryEntity> entries = entryRepository.findByTimetableIdAndSectionId("tt-1", student.getSectionId());
        Set<String> subjectIds = entries.stream().map(TimetableEntryEntity::getSubjectId).collect(Collectors.toSet());

        List<LearningResourceResponse> list = new ArrayList<>();
        for (String subId : subjectIds) {
            SubjectEntity subject = subjectRepository.findById(subId).orElse(null);
            List<LearningResourceEntity> resources = resourceRepository.findBySubjectIdAndIsDeletedFalse(subId);
            for (LearningResourceEntity r : resources) {
                FacultyEntity faculty = facultyRepository.findById(r.getUploadedBy()).orElse(null);
                list.add(LearningResourceResponse.builder()
                        .id(r.getId())
                        .subjectId(r.getSubjectId())
                        .subjectCode(subject != null ? subject.getCode() : "Unknown")
                        .subjectName(subject != null ? subject.getName() : "Unknown Subject")
                        .title(r.getTitle())
                        .description(r.getDescription())
                        .resourceType(r.getResourceType())
                        .fileUrl(r.getFileUrl())
                        .fileName(r.getFileName())
                        .fileSizeBytes(r.getFileSizeBytes())
                        .uploadedBy(r.getUploadedBy())
                        .instructorName(faculty != null ? faculty.getFullName() : "Instructor")
                        .createdAt(r.getCreatedAt())
                        .build());
            }
        }
        return list;
    }

    @Override
    @Transactional
    public void recordDownload(String tenantId, String studentId, String resourceId) {
        ResourceDownloadHistoryEntity entity = ResourceDownloadHistoryEntity.builder()
                .tenantId(tenantId)
                .resourceId(resourceId)
                .studentId(studentId)
                .downloadedAt(LocalDateTime.now())
                .build();
        downloadHistoryRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> universalSearch(String tenantId, String studentId, String query) {
        Map<String, Object> results = new HashMap<>();

        // Subjects Search
        List<SubjectEntity> subjects = subjectRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<Map<String, String>> matchedSubjects = subjects.stream()
                .filter(s -> s.getName().toLowerCase().contains(query.toLowerCase()) || s.getCode().toLowerCase().contains(query.toLowerCase()))
                .map(s -> Map.of("id", s.getId(), "code", s.getCode(), "name", s.getName()))
                .toList();
        results.put("subjects", matchedSubjects);

        // Faculty Search
        List<FacultyEntity> facultyList = facultyRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<Map<String, String>> matchedFaculty = facultyList.stream()
                .filter(f -> f.getFullName().toLowerCase().contains(query.toLowerCase()))
                .map(f -> Map.of("id", f.getId(), "name", f.getFullName()))
                .toList();
        results.put("faculty", matchedFaculty);

        // Rooms Search
        List<RoomEntity> rooms = roomRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<Map<String, String>> matchedRooms = rooms.stream()
                .filter(r -> r.getRoomCode().toLowerCase().contains(query.toLowerCase()))
                .map(r -> Map.of("id", r.getId(), "code", r.getRoomCode()))
                .toList();
        results.put("rooms", matchedRooms);

        // Announcements Search
        List<AnnouncementEntity> notices = announcementRepository.findByTenantIdAndTitleContainingIgnoreCaseAndIsDeletedFalse(tenantId, query);
        results.put("announcements", notices.stream().map(n -> Map.of("id", n.getId(), "title", n.getTitle())).toList());

        // Calendar Search
        List<AcademicCalendarEntity> calendar = calendarRepository.findByTenantIdAndTitleContainingIgnoreCaseAndIsDeletedFalse(tenantId, query);
        results.put("calendar", calendar.stream().map(c -> Map.of("id", c.getId(), "title", c.getTitle(), "date", c.getEventDate().toString())).toList());

        return results;
    }

    // Leave Integration
    @Override
    @Transactional
    public LeaveResponseDto applyLeave(String tenantId, String studentId, LeaveRequestDto request) {
        FacultyLeaveEntity entity = FacultyLeaveEntity.builder()
                .tenantId(tenantId)
                .facultyId(studentId) // set studentId as facultyId dynamically
                .leaveType(request.getLeaveType())
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .createdBy(studentId)
                .updatedBy(studentId)
                .build();

        FacultyLeaveEntity saved = leaveRepository.save(entity);

        return LeaveResponseDto.builder()
                .id(saved.getId())
                .tenantId(saved.getTenantId())
                .facultyId(saved.getFacultyId())
                .leaveType(saved.getLeaveType())
                .leaveStatus(saved.getLeaveStatus())
                .startDate(saved.getStartDate())
                .endDate(saved.getEndDate())
                .reason(saved.getReason())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    @Transactional
    public LeaveResponseDto cancelLeave(String tenantId, String studentId, String leaveId) {
        FacultyLeaveEntity leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found: " + leaveId));

        if (!leave.getFacultyId().equals(studentId)) {
            throw new IllegalArgumentException("Unauthorized to cancel this leave request.");
        }

        leave.setLeaveStatus(LeaveStatus.CANCELLED);
        leave.setUpdatedBy(studentId);
        FacultyLeaveEntity saved = leaveRepository.save(leave);

        return LeaveResponseDto.builder()
                .id(saved.getId())
                .tenantId(saved.getTenantId())
                .facultyId(saved.getFacultyId())
                .leaveType(saved.getLeaveType())
                .leaveStatus(saved.getLeaveStatus())
                .startDate(saved.getStartDate())
                .endDate(saved.getEndDate())
                .reason(saved.getReason())
                .createdAt(saved.getCreatedAt())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaveResponseDto> getLeaveHistory(String tenantId, String studentId) {
        List<FacultyLeaveEntity> leaves = leaveRepository.findByFacultyId(studentId);
        return leaves.stream().map(l -> LeaveResponseDto.builder()
                .id(l.getId())
                .tenantId(l.getTenantId())
                .facultyId(l.getFacultyId())
                .leaveType(l.getLeaveType())
                .leaveStatus(l.getLeaveStatus())
                .startDate(l.getStartDate())
                .endDate(l.getEndDate())
                .reason(l.getReason())
                .comments(l.getComments())
                .createdAt(l.getCreatedAt())
                .build()).collect(Collectors.toList());
    }
}
