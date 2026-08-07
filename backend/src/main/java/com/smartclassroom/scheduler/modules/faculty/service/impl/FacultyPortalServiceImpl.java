package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceResponse;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceCorrectionRequest;
import com.smartclassroom.scheduler.modules.attendance.dto.AttendanceRequest;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceCorrectionEntity;
import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.AttendanceStatus;
import com.smartclassroom.scheduler.modules.attendance.enums.CorrectionStatus;
import com.smartclassroom.scheduler.modules.attendance.mapper.AttendanceMapper;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceCorrectionRepository;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.attendance.service.AttendanceCorrectionService;
import com.smartclassroom.scheduler.modules.department.entity.DepartmentEntity;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.dto.*;
import com.smartclassroom.scheduler.modules.faculty.dto.ai.*;
import com.smartclassroom.scheduler.modules.faculty.entity.AuditLogEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.ClassNoteEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.event.FacultyEvents.*;
import com.smartclassroom.scheduler.modules.faculty.mapper.FacultyPortalMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.AuditLogRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.ClassNoteRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyWorkloadRepository;
import com.smartclassroom.scheduler.modules.faculty.service.FacultyPortalService;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.LeaveResponseDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import com.smartclassroom.scheduler.modules.structure.repository.SectionRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.student.entity.AnnouncementEntity;
import com.smartclassroom.scheduler.modules.student.entity.AnnouncementReadStatusEntity;
import com.smartclassroom.scheduler.modules.student.entity.LearningResourceEntity;
import com.smartclassroom.scheduler.modules.student.entity.StudentEntity;
import com.smartclassroom.scheduler.modules.student.repository.AnnouncementRepository;
import com.smartclassroom.scheduler.modules.student.repository.AnnouncementReadStatusRepository;
import com.smartclassroom.scheduler.modules.student.repository.LearningResourceRepository;
import com.smartclassroom.scheduler.modules.student.repository.ResourceDownloadHistoryRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FacultyPortalServiceImpl implements FacultyPortalService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;
    private final RoomRepository roomRepository;
    private final TimetableEntryRepository entryRepository;
    private final TimeSlotRepository timeSlotRepository;
    private final AttendanceRepository attendanceRepository;
    private final AttendanceCorrectionRepository correctionRepository;
    private final AttendanceCorrectionService correctionService;
    private final FacultyLeaveRepository leaveRepository;
    private final AnnouncementRepository announcementRepository;
    private final AnnouncementReadStatusRepository readStatusRepository;
    private final LearningResourceRepository resourceRepository;
    private final ResourceDownloadHistoryRepository downloadHistoryRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final SectionRepository sectionRepository;
    private final ClassNoteRepository classNoteRepository;
    private final AuditLogRepository auditLogRepository;
    private final FacultyWorkloadRepository workloadRepository;
    private final FacultyPortalMapper portalMapper;
    private final AttendanceMapper attendanceMapper;
    private final ApplicationEventPublisher eventPublisher;

    public FacultyPortalServiceImpl(StudentRepository studentRepository,
                                    FacultyRepository facultyRepository,
                                    SubjectRepository subjectRepository,
                                    RoomRepository roomRepository,
                                    TimetableEntryRepository entryRepository,
                                    TimeSlotRepository timeSlotRepository,
                                    AttendanceRepository attendanceRepository,
                                    AttendanceCorrectionRepository correctionRepository,
                                    AttendanceCorrectionService correctionService,
                                    FacultyLeaveRepository leaveRepository,
                                    AnnouncementRepository announcementRepository,
                                    AnnouncementReadStatusRepository readStatusRepository,
                                    LearningResourceRepository resourceRepository,
                                    ResourceDownloadHistoryRepository downloadHistoryRepository,
                                    DepartmentRepository departmentRepository,
                                    ProgramRepository programRepository,
                                    SemesterRepository semesterRepository,
                                    SectionRepository sectionRepository,
                                    ClassNoteRepository classNoteRepository,
                                    AuditLogRepository auditLogRepository,
                                    FacultyWorkloadRepository workloadRepository,
                                    FacultyPortalMapper portalMapper,
                                    AttendanceMapper attendanceMapper,
                                    ApplicationEventPublisher eventPublisher) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.roomRepository = roomRepository;
        this.entryRepository = entryRepository;
        this.timeSlotRepository = timeSlotRepository;
        this.attendanceRepository = attendanceRepository;
        this.correctionRepository = correctionRepository;
        this.correctionService = correctionService;
        this.leaveRepository = leaveRepository;
        this.announcementRepository = announcementRepository;
        this.readStatusRepository = readStatusRepository;
        this.resourceRepository = resourceRepository;
        this.downloadHistoryRepository = downloadHistoryRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.sectionRepository = sectionRepository;
        this.classNoteRepository = classNoteRepository;
        this.auditLogRepository = auditLogRepository;
        this.workloadRepository = workloadRepository;
        this.portalMapper = portalMapper;
        this.attendanceMapper = attendanceMapper;
        this.eventPublisher = eventPublisher;
    }

    private void writeAudit(String tenantId, String userId, String action, String details) {
        AuditLogEntity entity = AuditLogEntity.builder()
                .tenantId(tenantId)
                .userId(userId)
                .action(action)
                .details(details)
                .build();
        auditLogRepository.save(entity);
    }

    @Override
    @Transactional
    public FacultyDashboardResponse getDashboard(String tenantId, String facultyId) {
        // Log Viewed Action
        writeAudit(tenantId, facultyId, "DASHBOARD_VIEWED", "Faculty dashboard accessed.");
        eventPublisher.publishEvent(new FacultyDashboardViewedEvent(this, tenantId, facultyId));

        // 1. Today's schedule
        List<FacultyTimetableResponse> todaySchedule = getTimetable(tenantId, facultyId, "DAILY");

        // 2. Next class
        LocalTime now = LocalTime.now();
        FacultyTimetableResponse nextClass = todaySchedule.stream()
                .filter(c -> c.getStartTime().isAfter(now))
                .min(Comparator.comparing(FacultyTimetableResponse::getStartTime))
                .orElse(null);

        // 3. Workload DTO
        WorkloadResponse workload = getWorkload(tenantId, facultyId);

        // 4. Pending Attendance (Today's classes starting before now where attendance is not marked)
        List<FacultyTimetableResponse> pendingAttendance = todaySchedule.stream()
                .filter(c -> c.getStartTime().isBefore(now) && !c.isAttendanceMarked())
                .collect(Collectors.toList());

        // 5. Pending student leave approvals (where faculty is mentor)
        List<FacultyLeaveResponse> pendingLeaveApprovals = getPendingStudentLeaves(tenantId, facultyId);

        // 6. Department announcements
        List<AnnouncementResponse> announcements = getAnnouncements(tenantId, facultyId).stream().limit(5).toList();

        // 7. Recent changes
        List<ClassManagementResponse> recentChanges = new ArrayList<>();

        // 8. Upcoming classes (Tomorrow's or future schedules)
        List<FacultyTimetableResponse> upcoming = getTimetable(tenantId, facultyId, "WEEKLY").stream()
                .filter(c -> !DayOfWeek.valueOf(c.getDayOfWeek()).equals(LocalDate.now().getDayOfWeek()))
                .limit(5)
                .toList();

        // MOCK AI Models
        List<TeachingRecommendation> recommendations = List.of(
                TeachingRecommendation.builder()
                        .subjectCode("CS101")
                        .subjectName("Computer Programming")
                        .recommendedPedagogy("Interactive Live Coding Sessions")
                        .focusAreas(List.of("Conditionals", "Arrays"))
                        .confidenceScore("92.4%")
                        .build()
        );

        WorkloadOptimization workloadOpt = WorkloadOptimization.builder()
                .recommendedWeeklyMaxHours("18")
                .fatigueRisk(workload.isOverloaded())
                .mitigationSuggestions(List.of("Reduce Friday evening slots", "Delegate lab tutorials"))
                .build();

        List<SuggestedSubstitute> subSuggestions = List.of(
                SuggestedSubstitute.builder()
                        .facultyId("fac-sub-99")
                        .facultyName("Dr. Jane Cooper")
                        .affinityScore(89.5)
                        .reason("Shares CS101 specialization and slot is free.")
                        .build()
        );

        List<AttendanceRiskAlert> riskAlerts = List.of(
                AttendanceRiskAlert.builder()
                        .studentId("stud-321")
                        .studentName("Alice Smith")
                        .subjectCode("CS101")
                        .currentPercentage(71.2)
                        .riskLevel("HIGH")
                        .message("Absent for 3 consecutive lectures.")
                        .build()
        );

        List<ScheduleSuggestion> schedSuggestions = List.of(
                ScheduleSuggestion.builder()
                        .recommendedSlotId("slot-4")
                        .dayOfWeek("TUESDAY")
                        .reason("Reduces gap hours on Tuesday.")
                        .alternativeSlots(List.of("slot-6 (Wednesday)"))
                        .build()
        );

        return FacultyDashboardResponse.builder()
                .todaySchedule(todaySchedule)
                .nextClass(nextClass)
                .teachingWorkload(workload)
                .pendingAttendance(pendingAttendance)
                .pendingLeaveApprovals(pendingLeaveApprovals)
                .departmentAnnouncements(announcements)
                .recentTimetableChanges(recentChanges)
                .quickActions(List.of("MARK_ATTENDANCE", "APPLY_LEAVE", "UPLOAD_RESOURCE", "ADD_CLASS_NOTE"))
                .upcomingClasses(upcoming)
                .teachingRecommendations(recommendations)
                .workloadOptimization(workloadOpt)
                .substituteSuggestions(subSuggestions)
                .attendanceRiskAlerts(riskAlerts)
                .scheduleSuggestions(schedSuggestions)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyTimetableResponse> getTimetable(String tenantId, String facultyId, String viewType) {
        List<TimetableEntryEntity> entries = entryRepository.findByTimetableIdAndFacultyId("tt-1", facultyId);

        if ("DAILY".equalsIgnoreCase(viewType)) {
            entries = entries.stream()
                    .filter(e -> e.getDayOfWeek() == LocalDate.now().getDayOfWeek())
                    .toList();
        }

        List<FacultyTimetableResponse> responseList = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (TimetableEntryEntity e : entries) {
            TimeSlotEntity slot = timeSlotRepository.findById(e.getTimeSlotId()).orElse(null);
            SubjectEntity subject = subjectRepository.findById(e.getSubjectId()).orElse(null);
            RoomEntity room = roomRepository.findById(e.getRoomId()).orElse(null);
            SectionEntity section = sectionRepository.findById(e.getSectionId()).orElse(null);

            // Check if attendance is marked for this entry today
            boolean marked = !attendanceRepository.findByTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
                    e.getId(), today.atStartOfDay(), today.plusDays(1).atStartOfDay()
            ).isEmpty();

            responseList.add(FacultyTimetableResponse.builder()
                    .id(e.getId())
                    .dayOfWeek(e.getDayOfWeek().name())
                    .timeSlotId(e.getTimeSlotId())
                    .startTime(slot != null ? slot.getStartTime() : LocalTime.MIN)
                    .endTime(slot != null ? slot.getEndTime() : LocalTime.MAX)
                    .subjectId(e.getSubjectId())
                    .subjectCode(subject != null ? subject.getCode() : "Unknown")
                    .subjectName(subject != null ? subject.getName() : "Unknown Subject")
                    .roomId(e.getRoomId())
                    .roomCode(room != null ? room.getRoomCode() : "Unknown")
                    .roomType(room != null ? room.getRoomType().name() : "LECTURE")
                    .sectionId(e.getSectionId())
                    .sectionCode(section != null ? section.getCode() : "Unknown Section")
                    .batchId(e.getBatchId())
                    .durationMinutes(e.getDurationMinutes())
                    .entryType(e.getEntryType().name())
                    .attendanceMarked(marked)
                    .build());
        }

        responseList.sort(Comparator.comparing(FacultyTimetableResponse::getStartTime));
        return responseList;
    }

    @Override
    @Transactional
    public void markAttendance(String tenantId, String facultyId, String timetableEntryId, LocalDate date, Map<String, AttendanceStatus> studentStatusMap) {
        TimetableEntryEntity entry = entryRepository.findById(timetableEntryId)
                .orElseThrow(() -> new ResourceNotFoundException("Timetable entry not found: " + timetableEntryId));

        if (!entry.getFacultyId().equals(facultyId)) {
            throw new IllegalArgumentException("Unauthorized to mark attendance for this class.");
        }

        for (Map.Entry<String, AttendanceStatus> record : studentStatusMap.entrySet()) {
            String studentId = record.getKey();
            AttendanceStatus status = record.getValue();

            // Save attendance record
            AttendanceEntity entity = AttendanceEntity.builder()
                    .tenantId(tenantId)
                    .studentId(studentId)
                    .timetableEntryId(timetableEntryId)
                    .subjectId(entry.getSubjectId())
                    .markedTime(date.atTime(LocalTime.now()))
                    .attendanceStatus(status)
                    .deviceFingerprint("FACULTY_MANUAL")
                    .remarks("Marked by Faculty")
                    .build();
            attendanceRepository.save(entity);
        }

        writeAudit(tenantId, facultyId, "ATTENDANCE_MARKED", "Bulk attendance logged for slot: " + timetableEntryId);
        eventPublisher.publishEvent(new AttendanceMarkedEvent(this, tenantId, facultyId, timetableEntryId, studentStatusMap.size()));
    }

    @Override
    @Transactional
    public void bulkAttendance(String tenantId, String facultyId, String timetableEntryId, LocalDate date, List<String> studentIds, AttendanceStatus status) {
        Map<String, AttendanceStatus> map = studentIds.stream().collect(Collectors.toMap(id -> id, id -> status));
        markAttendance(tenantId, facultyId, timetableEntryId, date, map);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAttendanceCorrections(String tenantId, String facultyId) {
        // Query corrections in submitted status for classes taught by this faculty member
        List<AttendanceCorrectionEntity> list = correctionRepository.findAll();
        List<AttendanceResponse> corrections = new ArrayList<>();

        for (AttendanceCorrectionEntity c : list) {
            if (c.getStatus() == CorrectionStatus.PENDING_FACULTY) {
                AttendanceEntity att = attendanceRepository.findById(c.getAttendanceId()).orElse(null);
                if (att != null) {
                    TimetableEntryEntity entry = entryRepository.findById(att.getTimetableEntryId()).orElse(null);
                    if (entry != null && entry.getFacultyId().equals(facultyId)) {
                        corrections.add(attendanceMapper.toDto(att));
                    }
                }
            }
        }
        return corrections;
    }

    @Override
    @Transactional
    public void approveCorrection(String tenantId, String facultyId, String correctionId, boolean approve) {
        if (approve) {
            correctionService.approveCorrectionByFaculty(tenantId, facultyId, correctionId, "Approved by Faculty");
            writeAudit(tenantId, facultyId, "ATTENDANCE_UPDATED", "Approved correction request: " + correctionId);
            eventPublisher.publishEvent(new AttendanceUpdatedEvent(this, tenantId, facultyId, correctionId, "SUBMITTED", "APPROVED"));
        } else {
            correctionService.rejectCorrection(tenantId, facultyId, correctionId, "Rejected by Faculty");
            writeAudit(tenantId, facultyId, "ATTENDANCE_UPDATED", "Rejected correction request: " + correctionId);
            eventPublisher.publishEvent(new AttendanceUpdatedEvent(this, tenantId, facultyId, correctionId, "SUBMITTED", "REJECTED"));
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentListResponse> getAssignedStudents(String tenantId, String facultyId, String sectionId, String batchId, String query, Pageable pageable) {
        List<TimetableEntryEntity> entries = entryRepository.findByTimetableIdAndFacultyId("tt-1", facultyId);
        Set<String> sectionIds = entries.stream().map(TimetableEntryEntity::getSectionId).collect(Collectors.toSet());

        if (sectionId != null && !sectionId.isEmpty()) {
            sectionIds = sectionIds.stream().filter(id -> id.equals(sectionId)).collect(Collectors.toSet());
        }

        List<StudentEntity> allStudents = new ArrayList<>();
        for (String secId : sectionIds) {
            List<StudentEntity> list = studentRepository.findByTenantIdAndSectionIdAndIsDeletedFalse(tenantId, secId);
            if (batchId != null && !batchId.isEmpty()) {
                list = list.stream().filter(s -> batchId.equals(s.getBatchId())).toList();
            }
            if (query != null && !query.isEmpty()) {
                list = list.stream().filter(s -> s.getFullName().toLowerCase().contains(query.toLowerCase()) || s.getRollNumber().toLowerCase().contains(query.toLowerCase())).toList();
            }
            allStudents.addAll(list);
        }

        List<StudentListResponse> dtoList = new ArrayList<>();
        for (StudentEntity s : allStudents) {
            SectionEntity section = sectionRepository.findById(s.getSectionId()).orElse(null);
            // Calculate overall percentage
            List<AttendanceEntity> attList = attendanceRepository.findByStudentIdAndIsDeletedFalse(s.getId());
            double pct = 100.0;
            if (!attList.isEmpty()) {
                long pres = attList.stream().filter(r -> r.getAttendanceStatus() == AttendanceStatus.PRESENT || r.getAttendanceStatus() == AttendanceStatus.LATE).count();
                pct = ((double) pres / attList.size()) * 100.0;
            }

            dtoList.add(portalMapper.toStudentListResponse(s, section != null ? section.getCode() : "N/A", Math.round(pct * 100.0) / 100.0));
        }

        // Paginate manually
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), dtoList.size());
        List<StudentListResponse> subList = (start <= dtoList.size()) ? dtoList.subList(start, end) : Collections.emptyList();

        return new PageImpl<>(subList, pageable, dtoList.size());
    }

    @Override
    @Transactional
    public LeaveResponseDto applyLeave(String tenantId, String facultyId, LeaveRequestDto request) {
        FacultyLeaveEntity entity = FacultyLeaveEntity.builder()
                .tenantId(tenantId)
                .facultyId(facultyId)
                .leaveType(request.getLeaveType())
                .leaveStatus(LeaveStatus.SUBMITTED)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .createdBy(facultyId)
                .updatedBy(facultyId)
                .build();

        FacultyLeaveEntity saved = leaveRepository.save(entity);

        writeAudit(tenantId, facultyId, "LEAVE_APPLIED", "Leave request submitted for period: " + request.getStartDate() + " to " + request.getEndDate());
        eventPublisher.publishEvent(new LeaveAppliedEvent(this, tenantId, facultyId, saved.getId()));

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
    public List<LeaveResponseDto> getLeaveHistory(String tenantId, String facultyId) {
        List<FacultyLeaveEntity> list = leaveRepository.findByFacultyId(facultyId);
        return list.stream().map(l -> LeaveResponseDto.builder()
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
                .build()).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyLeaveResponse> getPendingStudentLeaves(String tenantId, String facultyId) {
        // Query leaves where applicant student has current mentor = facultyId and status = SUBMITTED
        List<FacultyLeaveEntity> list = leaveRepository.findAll();
        List<FacultyLeaveResponse> responseList = new ArrayList<>();

        for (FacultyLeaveEntity l : list) {
            if (l.getLeaveStatus() == LeaveStatus.SUBMITTED || l.getLeaveStatus() == LeaveStatus.PENDING_APPROVAL) {
                // Check if applicant is a student and mentor is current faculty
                Optional<StudentEntity> studentOpt = studentRepository.findById(l.getFacultyId());
                if (studentOpt.isPresent()) {
                    StudentEntity s = studentOpt.get();
                    if (facultyId.equals(s.getMentorFacultyId())) {
                        responseList.add(FacultyLeaveResponse.builder()
                                .id(l.getId())
                                .applicantId(s.getId())
                                .applicantName(s.getFullName())
                                .applicantType("STUDENT")
                                .leaveType(l.getLeaveType().name())
                                .leaveStatus(l.getLeaveStatus().name())
                                .startDate(l.getStartDate())
                                .endDate(l.getEndDate())
                                .reason(l.getReason())
                                .comments(l.getComments())
                                .createdAt(l.getCreatedAt())
                                .build());
                    }
                }
            }
        }
        return responseList;
    }

    @Override
    @Transactional
    public void approveStudentLeave(String tenantId, String facultyId, String leaveId, boolean approve) {
        FacultyLeaveEntity leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Student leave request not found: " + leaveId));

        StudentEntity student = studentRepository.findById(leave.getFacultyId())
                .orElseThrow(() -> new ResourceNotFoundException("Student applicant not found."));

        if (!facultyId.equals(student.getMentorFacultyId())) {
            throw new IllegalArgumentException("Unauthorized: You are not the assigned mentor for this student.");
        }

        leave.setLeaveStatus(approve ? LeaveStatus.APPROVED : LeaveStatus.REJECTED);
        leave.setComments(approve ? "Approved by Mentor Faculty" : "Rejected by Mentor Faculty");
        leave.setUpdatedBy(facultyId);
        leaveRepository.save(leave);

        writeAudit(tenantId, facultyId, "CLASS_UPDATED", "Student leave status updated. LeaveId: " + leaveId + " | Approved: " + approve);
    }

    @Override
    @Transactional(readOnly = true)
    public WorkloadResponse getWorkload(String tenantId, String facultyId) {
        FacultyWorkloadEntity entity = workloadRepository.findByFacultyId(facultyId)
                .orElse(FacultyWorkloadEntity.builder()
                        .facultyId(facultyId)
                        .maxWeeklyHours(20)
                        .minWeeklyHours(10)
                        .lectureHours(0)
                        .labHours(0)
                        .tutorialHours(0)
                        .currentAssignedHours(0)
                        .remainingCapacity(20)
                        .isOverloaded(false)
                        .build());

        return WorkloadResponse.builder()
                .facultyId(facultyId)
                .maxWeeklyHours(entity.getMaxWeeklyHours())
                .minWeeklyHours(entity.getMinWeeklyHours())
                .lectureHours(entity.getLectureHours())
                .labHours(entity.getLabHours())
                .tutorialHours(entity.getTutorialHours())
                .extraHours(0)
                .substituteHours(0)
                .totalAssignedHours(entity.getCurrentAssignedHours())
                .remainingCapacity(entity.getRemainingCapacity())
                .isOverloaded(entity.getIsOverloaded())
                .monthlyTrend(Map.of("July", entity.getCurrentAssignedHours() * 4))
                .build();
    }

    @Override
    @Transactional
    public AcademicResourceResponse uploadResource(String tenantId, String facultyId, String subjectId, String title, String description, String resourceType, String fileUrl, String fileName, long fileSizeBytes) {
        LearningResourceEntity entity = LearningResourceEntity.builder()
                .tenantId(tenantId)
                .subjectId(subjectId)
                .title(title)
                .description(description)
                .resourceType(resourceType)
                .fileUrl(fileUrl)
                .fileName(fileName)
                .fileSizeBytes(fileSizeBytes)
                .uploadedBy(facultyId)
                .createdBy(facultyId)
                .updatedBy(facultyId)
                .build();

        LearningResourceEntity saved = resourceRepository.save(entity);

        writeAudit(tenantId, facultyId, "RESOURCE_UPLOADED", "Academic resource material uploaded: " + title);
        eventPublisher.publishEvent(new ResourceUploadedEvent(this, tenantId, facultyId, saved.getId()));

        SubjectEntity subject = subjectRepository.findById(subjectId).orElse(null);

        return portalMapper.toResourceResponse(saved,
                subject != null ? subject.getCode() : "Unknown",
                subject != null ? subject.getName() : "Unknown Subject",
                0
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<AcademicResourceResponse> getUploadedResources(String tenantId, String facultyId) {
        List<LearningResourceEntity> list = resourceRepository.findAll().stream()
                .filter(r -> r.getUploadedBy().equals(facultyId) && !Boolean.TRUE.equals(r.getIsDeleted()))
                .toList();

        List<AcademicResourceResponse> responseList = new ArrayList<>();
        for (LearningResourceEntity r : list) {
            SubjectEntity subject = subjectRepository.findById(r.getSubjectId()).orElse(null);
            int count = downloadHistoryRepository.findAll().stream().filter(h -> h.getResourceId().equals(r.getId())).toList().size();

            responseList.add(portalMapper.toResourceResponse(r,
                    subject != null ? subject.getCode() : "Unknown",
                    subject != null ? subject.getName() : "Unknown Subject",
                    count
            ));
        }
        return responseList;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementResponse> getAnnouncements(String tenantId, String facultyId) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found."));

        List<AnnouncementEntity> list = announcementRepository.findTargetAnnouncements(
                tenantId, faculty.getDepartmentId(), "NONE", facultyId
        );

        List<AnnouncementReadStatusEntity> readLogs = readStatusRepository.findByStudentId(facultyId); // uses facultyId dynamically
        Set<String> readAnnouncementIds = readLogs.stream()
                .map(AnnouncementReadStatusEntity::getAnnouncementId)
                .collect(Collectors.toSet());

        List<AnnouncementResponse> responseList = new ArrayList<>();
        for (AnnouncementEntity a : list) {
            DepartmentEntity department = a.getTargetDepartmentId() != null ? departmentRepository.findById(a.getTargetDepartmentId()).orElse(null) : null;
            responseList.add(portalMapper.toAnnouncementResponse(a,
                    readAnnouncementIds.contains(a.getId()),
                    department != null ? department.getName() : "Institutional"
            ));
        }
        return responseList;
    }

    @Override
    @Transactional
    public ClassManagementResponse recordClassNote(String tenantId, String facultyId, String timetableEntryId, LocalDate date, String content) {
        Optional<ClassNoteEntity> existing = classNoteRepository.findByTenantIdAndTimetableEntryIdAndNoteDate(tenantId, timetableEntryId, date);

        ClassNoteEntity note;
        if (existing.isPresent()) {
            note = existing.get();
            note.setContent(content);
            note.setFacultyId(facultyId);
            note = classNoteRepository.save(note);
        } else {
            note = ClassNoteEntity.builder()
                    .tenantId(tenantId)
                    .timetableEntryId(timetableEntryId)
                    .noteDate(date)
                    .content(content)
                    .facultyId(facultyId)
                    .build();
            note = classNoteRepository.save(note);
        }

        writeAudit(tenantId, facultyId, "CLASS_UPDATED", "Class note recorded for slot: " + timetableEntryId);
        eventPublisher.publishEvent(new ClassCompletedEvent(this, tenantId, facultyId, timetableEntryId));

        TimetableEntryEntity entry = entryRepository.findById(timetableEntryId).orElse(null);
        SubjectEntity subject = entry != null ? subjectRepository.findById(entry.getSubjectId()).orElse(null) : null;
        SectionEntity section = entry != null ? sectionRepository.findById(entry.getSectionId()).orElse(null) : null;
        RoomEntity room = entry != null ? roomRepository.findById(entry.getRoomId()).orElse(null) : null;

        return portalMapper.toClassManagementResponse(note,
                subject != null ? subject.getCode() : "Unknown",
                subject != null ? subject.getName() : "Unknown Subject",
                section != null ? section.getCode() : "Unknown",
                room != null ? room.getRoomCode() : "Unknown"
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> universalSearch(String tenantId, String facultyId, String query) {
        Map<String, Object> results = new HashMap<>();

        // Students Search
        List<StudentEntity> students = studentRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<Map<String, String>> matchedStudents = students.stream()
                .filter(s -> s.getFullName().toLowerCase().contains(query.toLowerCase()) || s.getRollNumber().toLowerCase().contains(query.toLowerCase()))
                .map(s -> Map.of("id", s.getId(), "rollNumber", s.getRollNumber(), "name", s.getFullName()))
                .toList();
        results.put("students", matchedStudents);

        // Subjects Search
        List<SubjectEntity> subjects = subjectRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<Map<String, String>> matchedSubjects = subjects.stream()
                .filter(s -> s.getName().toLowerCase().contains(query.toLowerCase()) || s.getCode().toLowerCase().contains(query.toLowerCase()))
                .map(s -> Map.of("id", s.getId(), "code", s.getCode(), "name", s.getName()))
                .toList();
        results.put("subjects", matchedSubjects);

        // Classes Search
        List<TimetableEntryEntity> entries = entryRepository.findByTimetableIdAndFacultyId("tt-1", facultyId);
        List<Map<String, String>> matchedClasses = new ArrayList<>();
        for (TimetableEntryEntity e : entries) {
            SubjectEntity s = subjectRepository.findById(e.getSubjectId()).orElse(null);
            if (s != null && s.getName().toLowerCase().contains(query.toLowerCase())) {
                matchedClasses.add(Map.of("id", e.getId(), "subject", s.getName(), "day", e.getDayOfWeek().name()));
            }
        }
        results.put("classes", matchedClasses);

        // Announcements Search
        List<AnnouncementEntity> notices = announcementRepository.findByTenantIdAndTitleContainingIgnoreCaseAndIsDeletedFalse(tenantId, query);
        results.put("announcements", notices.stream().map(n -> Map.of("id", n.getId(), "title", n.getTitle())).toList());

        return results;
    }
}
