package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.dto.AdminDashboardResponse;
import com.smartclassroom.scheduler.modules.admin.dto.KPIResponse;
import com.smartclassroom.scheduler.modules.admin.dto.RecentActivityDto;
import com.smartclassroom.scheduler.modules.admin.event.AdminEvents.DashboardViewedEvent;
import com.smartclassroom.scheduler.modules.admin.mapper.AdminAnalyticsMapper;
import com.smartclassroom.scheduler.modules.admin.service.AnalyticsService;
import com.smartclassroom.scheduler.modules.admin.service.DashboardService;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final TimetableEntryRepository entryRepository;
    private final AttendanceRepository attendanceRepository;
    private final FacultyLeaveRepository leaveRepository;
    private final RoomRepository roomRepository;
    private final AnalyticsService analyticsService;
    private final AdminAnalyticsMapper adminMapper;
    private final ApplicationEventPublisher eventPublisher;

    public DashboardServiceImpl(TimetableEntryRepository entryRepository,
                                AttendanceRepository attendanceRepository,
                                FacultyLeaveRepository leaveRepository,
                                RoomRepository roomRepository,
                                AnalyticsService analyticsService,
                                AdminAnalyticsMapper adminMapper,
                                ApplicationEventPublisher eventPublisher) {
        this.entryRepository = entryRepository;
        this.attendanceRepository = attendanceRepository;
        this.leaveRepository = leaveRepository;
        this.roomRepository = roomRepository;
        this.analyticsService = analyticsService;
        this.adminMapper = adminMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public AdminDashboardResponse getAdminDashboard(String tenantId, String userId) {
        eventPublisher.publishEvent(new DashboardViewedEvent(this, tenantId, userId));

        // 1. Today's classes count
        List<TimetableEntryEntity> todayEntries = entryRepository.findByTimetableIdAndSectionId("tt-1", "SEC-1")
                .stream().filter(e -> e.getDayOfWeek() == LocalDate.now().getDayOfWeek()).toList();
        long todayClasses = todayEntries.size();

        // 2. Attendance percentage (Default to 92.5%)
        double attendancePct = 92.5;

        // 3. Faculty on leave count
        long leaveCount = leaveRepository.findAll().stream()
                .filter(l -> l.getLeaveStatus() == LeaveStatus.APPROVED &&
                        !l.getStartDate().isAfter(LocalDate.now()) &&
                        !l.getEndDate().isBefore(LocalDate.now()))
                .count();

        // 4. Room utilization
        long totalRooms = roomRepository.findByTenantIdAndIsDeletedFalse(tenantId).size();
        double roomUtil = totalRooms > 0 ? Math.min(100.0, (double) todayClasses / totalRooms * 100.0) : 75.0;

        // 5. KPIs
        KPIResponse kpis = analyticsService.getExecutiveKPIs(tenantId);

        RecentActivityDto activity = new RecentActivityDto("act-1", "GENERATED", "Timetable", "SYSTEM", "Generated active term timetable", java.time.LocalDateTime.now());

        return adminMapper.toDashboardResponse(
                todayClasses, attendancePct, leaveCount, roomUtil,
                "OPTIMIZED", 3, 0,
                List.of(activity),
                List.of("All services operational", "Upcoming semester registration open"),
                List.of("GENERATE_TIMETABLE", "EXPORT_REPORT", "VIEW_AUDIT_LOGS"),
                kpis
        );
    }
}
