package com.smartclassroom.scheduler.service.reporting;

import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.reporting.dto.*;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportArchiveEntity;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportTemplateEntity;
import com.smartclassroom.scheduler.modules.reporting.entity.ScheduledReportEntity;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportArchiveRepository;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportTemplateRepository;
import com.smartclassroom.scheduler.modules.reporting.repository.ScheduledReportRepository;
import com.smartclassroom.scheduler.modules.reporting.service.impl.*;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for Phase 21: Enterprise Reporting Services.
 */
@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock private StudentRepository studentRepository;
    @Mock private FacultyRepository facultyRepository;
    @Mock private AttendanceRepository attendanceRepository;
    @Mock private ReportArchiveRepository archiveRepository;
    @Mock private ReportTemplateRepository templateRepository;
    @Mock private ScheduledReportRepository scheduledReportRepository;
    @Mock private ApplicationEventPublisher eventPublisher;

    private ReportServiceImpl reportService;

    @BeforeEach
    void setUp() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.findAndRegisterModules();
        reportService = new ReportServiceImpl(
                studentRepository, facultyRepository, attendanceRepository,
                archiveRepository, templateRepository, objectMapper, eventPublisher);
    }

    // ===== ReportServiceImpl Tests =====

    @Test
    @DisplayName("Generate JSON Report Successfully")
    void shouldGenerateJsonReport() {
        String tenantId = "t1";
        String userId = "u1";
        when(studentRepository.findByTenantIdAndIsDeletedFalse(tenantId)).thenReturn(Collections.emptyList());
        when(archiveRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ReportRequest request = ReportRequest.builder()
                .reportType("STUDENT")
                .exportFormat("JSON")
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();

        ReportResponse response = reportService.generateReport(tenantId, userId, request);

        assertNotNull(response);
        assertEquals("STUDENT", response.getReportType());
        assertEquals("JSON", response.getExportFormat());
        assertTrue(response.getContent().length > 0);
        verify(archiveRepository, times(1)).save(any(ReportArchiveEntity.class));
    }

    @Test
    @DisplayName("Generate CSV Attendance Report Successfully")
    void shouldGenerateCsvAttendanceReport() {
        String tenantId = "t1";
        String userId = "u1";
        when(attendanceRepository.findByTenantIdAndIsDeletedFalse(tenantId)).thenReturn(Collections.emptyList());
        when(archiveRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ReportRequest request = ReportRequest.builder()
                .reportType("ATTENDANCE")
                .exportFormat("CSV")
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();

        ReportResponse response = reportService.generateReport(tenantId, userId, request);

        assertNotNull(response);
        assertEquals("CSV", response.getExportFormat());
        assertEquals("text/csv", response.getContentType());
    }

    @Test
    @DisplayName("Preview Report Returns HTML Content")
    void shouldPreviewReportAsHtml() {
        String tenantId = "t1";
        when(studentRepository.findByTenantIdAndIsDeletedFalse(tenantId)).thenReturn(Collections.emptyList());

        ReportRequest request = ReportRequest.builder()
                .reportType("STUDENT")
                .exportFormat("HTML")
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();

        ReportPreviewResponse preview = reportService.previewReport(tenantId, request);

        assertNotNull(preview);
        assertEquals("STUDENT", preview.getReportType());
        assertTrue(preview.getHtmlContent().contains("<html>") || preview.getHtmlContent().contains("<!DOCTYPE html>"));
    }

    // ===== ArchiveServiceImpl Tests =====

    @Test
    @DisplayName("Get Report History Returns Correct List")
    void shouldGetReportHistory() {
        String tenantId = "t1";
        ReportArchiveEntity entity = ReportArchiveEntity.builder()
                .reportName("Test Report")
                .reportType("STUDENT")
                .exportFormat("PDF")
                .generatedBy("u1")
                .fileSizeBytes(1024)
                .reportVersion(1)
                .build();
        entity.setId("r1");

        when(archiveRepository.findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(tenantId))
                .thenReturn(List.of(entity));

        ArchiveServiceImpl archiveService = new ArchiveServiceImpl(archiveRepository, eventPublisher);
        List<ReportHistoryResponse> history = archiveService.getReportHistory(tenantId);

        assertNotNull(history);
        assertEquals(1, history.size());
        assertEquals("STUDENT", history.get(0).getReportType());
    }

    // ===== TemplateServiceImpl Tests =====

    @Test
    @DisplayName("Create Template Saves and Returns Response")
    void shouldCreateTemplate() {
        String tenantId = "t1";
        String userId = "u1";
        ReportTemplateEntity template = ReportTemplateEntity.builder()
                .templateName("Default PDF Template")
                .reportType("ATTENDANCE")
                .headerText("Smart University")
                .footerText("Confidential")
                .build();

        when(templateRepository.save(any())).thenAnswer(inv -> {
            ReportTemplateEntity e = inv.getArgument(0);
            e.setId("tmpl-1");
            return e;
        });

        TemplateServiceImpl templateService = new TemplateServiceImpl(templateRepository);
        ReportTemplateResponse response = templateService.createTemplate(tenantId, userId, template);

        assertNotNull(response);
        assertEquals("Default PDF Template", response.getTemplateName());
        assertEquals("ATTENDANCE", response.getReportType());
    }

    // ===== ScheduledReportServiceImpl Tests =====

    @Test
    @DisplayName("Create Scheduled Report Saves and Returns Response")
    void shouldCreateScheduledReport() {
        String tenantId = "t1";
        String userId = "u1";
        ScheduledReportEntity schedule = ScheduledReportEntity.builder()
                .reportName("Weekly Attendance")
                .reportType("ATTENDANCE")
                .exportFormat("PDF")
                .cronExpression("0 8 * * MON")
                .build();

        when(scheduledReportRepository.save(any())).thenAnswer(inv -> {
            ScheduledReportEntity e = inv.getArgument(0);
            e.setId("sched-1");
            return e;
        });

        ScheduledReportServiceImpl scheduledReportService = new ScheduledReportServiceImpl(scheduledReportRepository, eventPublisher);
        ScheduledReportResponse response = scheduledReportService.createSchedule(tenantId, userId, schedule);

        assertNotNull(response);
        assertEquals("Weekly Attendance", response.getReportName());
        assertEquals("ATTENDANCE", response.getReportType());
        assertTrue(response.isActive());
    }
}
