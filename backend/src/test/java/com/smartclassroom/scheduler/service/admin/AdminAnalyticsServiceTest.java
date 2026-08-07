package com.smartclassroom.scheduler.service.admin;

import com.smartclassroom.scheduler.modules.admin.dto.*;
import com.smartclassroom.scheduler.modules.admin.mapper.AdminAnalyticsMapper;
import com.smartclassroom.scheduler.modules.admin.service.*;
import com.smartclassroom.scheduler.modules.admin.service.impl.*;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.leave.repository.FacultyLeaveRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminAnalyticsServiceTest {

    @Mock private TimetableEntryRepository entryRepository;
    @Mock private AttendanceRepository attendanceRepository;
    @Mock private FacultyLeaveRepository leaveRepository;
    @Mock private RoomRepository roomRepository;
    @Mock private StudentRepository studentRepository;
    @Mock private FacultyRepository facultyRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    private AdminAnalyticsMapper adminMapper;
    private AnalyticsService analyticsService;
    private DashboardService dashboardService;
    private SystemHealthService systemHealthService;

    @BeforeEach
    void setUp() {
        adminMapper = new AdminAnalyticsMapper();
        analyticsService = new AnalyticsServiceImpl(studentRepository, facultyRepository, roomRepository, adminMapper, eventPublisher);
        dashboardService = new DashboardServiceImpl(entryRepository, attendanceRepository, leaveRepository, roomRepository, analyticsService, adminMapper, eventPublisher);
        systemHealthService = new SystemHealthServiceImpl(eventPublisher);
    }

    @Test
    @DisplayName("Should generate analytics summary correctly")
    void getAnalyticsSummary_Success() {
        when(studentRepository.findByTenantIdAndIsDeletedFalse("tenant-1")).thenReturn(List.of());
        when(facultyRepository.findByTenantIdAndIsDeletedFalse("tenant-1")).thenReturn(List.of());
        when(roomRepository.findByTenantIdAndIsDeletedFalse("tenant-1")).thenReturn(List.of());

        AnalyticsSummaryResponse response = analyticsService.getAnalyticsSummary("tenant-1");

        assertNotNull(response);
        assertEquals(0, response.getTotalStudents());
        assertEquals("2025-2026", response.getActiveAcademicYear());
        verify(eventPublisher, times(1)).publishEvent(any());
    }

    @Test
    @DisplayName("Should retrieve system health status")
    void getSystemHealth_Success() {
        SystemHealthResponse health = systemHealthService.getSystemHealth();

        assertNotNull(health);
        assertEquals("UP", health.getDatabaseStatus());
        assertEquals("HEALTHY", health.getApiHealthStatus());
        assertTrue(health.getJvmMaxMemoryMB() > 0);
        verify(eventPublisher, times(1)).publishEvent(any());
    }

    @Test
    @DisplayName("Should aggregate admin dashboard widgets successfully")
    void getAdminDashboard_Success() {
        when(entryRepository.findByTimetableIdAndSectionId("tt-1", "SEC-1")).thenReturn(List.of());
        when(leaveRepository.findAll()).thenReturn(List.of());
        when(roomRepository.findByTenantIdAndIsDeletedFalse("tenant-1")).thenReturn(List.of());

        AdminDashboardResponse dashboard = dashboardService.getAdminDashboard("tenant-1", "user-1");

        assertNotNull(dashboard);
        assertEquals("OPTIMIZED", dashboard.getAiSchedulingStatus());
        assertNotNull(dashboard.getExecutiveKPIs());
        verify(eventPublisher, times(2)).publishEvent(any()); // DashboardViewedEvent + KPICalculatedEvent
    }
}
