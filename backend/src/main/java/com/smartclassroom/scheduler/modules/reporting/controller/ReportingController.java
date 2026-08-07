package com.smartclassroom.scheduler.modules.reporting.controller;

import com.smartclassroom.scheduler.modules.reporting.dto.*;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportTemplateEntity;
import com.smartclassroom.scheduler.modules.reporting.entity.ScheduledReportEntity;
import com.smartclassroom.scheduler.modules.reporting.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing all enterprise reporting and export endpoints.
 * RBAC secured: SUPER_ADMIN, ADMIN, FACULTY (own reports only).
 */
@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportingController {

    private final ReportService reportService;
    private final ExportService exportService;
    private final TemplateService templateService;
    private final ScheduledReportService scheduledReportService;
    private final ArchiveService archiveService;
    private final ExecutiveReportService executiveReportService;

    // ===== REPORT GENERATION =====

    /**
     * Generate a report and return file bytes.
     * POST /api/v1/reports/generate?tenantId=...&userId=...
     */
    @PostMapping("/generate")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<byte[]> generateReport(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @Valid @RequestBody ReportRequest request) {
        ReportResponse report = reportService.generateReport(tenantId, userId, request);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment().filename(report.getReportName() + "." + request.getExportFormat().toLowerCase()).build().toString())
                .contentType(MediaType.parseMediaType(report.getContentType()))
                .body(report.getContent());
    }

    /**
     * Preview a report as HTML string.
     * POST /api/v1/reports/preview?tenantId=...
     */
    @PostMapping("/preview")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<ReportPreviewResponse> previewReport(
            @RequestParam String tenantId,
            @Valid @RequestBody ReportRequest request) {
        return ResponseEntity.ok(reportService.previewReport(tenantId, request));
    }

    // ===== EXPORT =====

    /**
     * Export a report and receive export job status.
     * POST /api/v1/reports/export?tenantId=...&userId=...
     */
    @PostMapping("/export")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<ExportResponse> exportReport(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @Valid @RequestBody ReportRequest request) {
        return ResponseEntity.ok(exportService.exportReport(tenantId, userId, request));
    }

    /**
     * Download a previously generated report by ID.
     * GET /api/v1/reports/download/{reportId}?tenantId=...&userId=...
     */
    @GetMapping("/download/{reportId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<byte[]> downloadReport(
            @PathVariable String reportId,
            @RequestParam String tenantId,
            @RequestParam String userId) {
        byte[] content = exportService.downloadReport(tenantId, reportId, userId);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment().filename("report_" + reportId).build().toString())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(content);
    }

    // ===== ARCHIVE HISTORY =====

    /**
     * Get all report history for a tenant.
     * GET /api/v1/reports/history?tenantId=...
     */
    @GetMapping("/history")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<List<ReportHistoryResponse>> getReportHistory(@RequestParam String tenantId) {
        return ResponseEntity.ok(archiveService.getReportHistory(tenantId));
    }

    /**
     * Get report history filtered by type.
     * GET /api/v1/reports/history/{reportType}?tenantId=...
     */
    @GetMapping("/history/{reportType}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<List<ReportHistoryResponse>> getReportHistoryByType(
            @PathVariable String reportType,
            @RequestParam String tenantId) {
        return ResponseEntity.ok(archiveService.getReportHistoryByType(tenantId, reportType));
    }

    /**
     * Archive a report entry (soft flag).
     * POST /api/v1/reports/archive/{reportId}?tenantId=...
     */
    @PostMapping("/archive/{reportId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<Void> archiveReport(
            @PathVariable String reportId,
            @RequestParam String tenantId) {
        archiveService.archiveReport(tenantId, reportId);
        return ResponseEntity.ok().build();
    }

    /**
     * Restore an archived report.
     * GET /api/v1/reports/restore/{reportId}?tenantId=...&userId=...
     */
    @GetMapping("/restore/{reportId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<byte[]> restoreReport(
            @PathVariable String reportId,
            @RequestParam String tenantId,
            @RequestParam String userId) {
        byte[] data = archiveService.restoreReport(tenantId, reportId, userId);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM).body(data);
    }

    // ===== TEMPLATES =====

    /**
     * List all report templates.
     * GET /api/v1/reports/templates?tenantId=...
     */
    @GetMapping("/templates")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<List<ReportTemplateResponse>> getTemplates(@RequestParam String tenantId) {
        return ResponseEntity.ok(templateService.getTemplates(tenantId));
    }

    /**
     * Create a report template.
     * POST /api/v1/reports/templates?tenantId=...&userId=...
     */
    @PostMapping("/templates")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ReportTemplateResponse> createTemplate(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestBody ReportTemplateEntity template) {
        return ResponseEntity.ok(templateService.createTemplate(tenantId, userId, template));
    }

    /**
     * Update a report template.
     * PUT /api/v1/reports/templates/{templateId}?tenantId=...
     */
    @PutMapping("/templates/{templateId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ReportTemplateResponse> updateTemplate(
            @PathVariable String templateId,
            @RequestParam String tenantId,
            @RequestBody ReportTemplateEntity template) {
        return ResponseEntity.ok(templateService.updateTemplate(tenantId, templateId, template));
    }

    /**
     * Delete a report template.
     * DELETE /api/v1/reports/templates/{templateId}?tenantId=...
     */
    @DeleteMapping("/templates/{templateId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<Void> deleteTemplate(
            @PathVariable String templateId,
            @RequestParam String tenantId) {
        templateService.deleteTemplate(tenantId, templateId);
        return ResponseEntity.ok().build();
    }

    // ===== SCHEDULED REPORTS =====

    /**
     * List all scheduled report configurations.
     * GET /api/v1/reports/schedules?tenantId=...
     */
    @GetMapping("/schedules")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<List<ScheduledReportResponse>> getSchedules(@RequestParam String tenantId) {
        return ResponseEntity.ok(scheduledReportService.getScheduledReports(tenantId));
    }

    /**
     * Create a scheduled report.
     * POST /api/v1/reports/schedules?tenantId=...&userId=...
     */
    @PostMapping("/schedules")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ScheduledReportResponse> createSchedule(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestBody ScheduledReportEntity schedule) {
        return ResponseEntity.ok(scheduledReportService.createSchedule(tenantId, userId, schedule));
    }

    /**
     * Update a scheduled report.
     * PUT /api/v1/reports/schedules/{scheduleId}?tenantId=...
     */
    @PutMapping("/schedules/{scheduleId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ScheduledReportResponse> updateSchedule(
            @PathVariable String scheduleId,
            @RequestParam String tenantId,
            @RequestBody ScheduledReportEntity schedule) {
        return ResponseEntity.ok(scheduledReportService.updateSchedule(tenantId, scheduleId, schedule));
    }

    /**
     * Delete a scheduled report.
     * DELETE /api/v1/reports/schedules/{scheduleId}?tenantId=...
     */
    @DeleteMapping("/schedules/{scheduleId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<Void> deleteSchedule(
            @PathVariable String scheduleId,
            @RequestParam String tenantId) {
        scheduledReportService.deleteSchedule(tenantId, scheduleId);
        return ResponseEntity.ok().build();
    }

    // ===== EXECUTIVE REPORTS =====

    /**
     * Generate executive summary report.
     * GET /api/v1/reports/executive/summary?tenantId=...&userId=...&format=PDF
     */
    @GetMapping("/executive/summary")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<byte[]> executiveSummary(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "PDF") String format) {
        ReportResponse report = executiveReportService.generateExecutiveSummaryReport(tenantId, userId, format);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename("executive_summary." + format.toLowerCase()).build().toString())
                .contentType(MediaType.parseMediaType(report.getContentType()))
                .body(report.getContent());
    }

    /**
     * Generate attendance KPI report.
     */
    @GetMapping("/executive/attendance-kpi")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<byte[]> attendanceKPI(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "PDF") String format) {
        ReportResponse report = executiveReportService.generateAttendanceKPIReport(tenantId, userId, format);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename("attendance_kpi." + format.toLowerCase()).build().toString())
                .contentType(MediaType.parseMediaType(report.getContentType()))
                .body(report.getContent());
    }

    /**
     * Generate faculty KPI report.
     */
    @GetMapping("/executive/faculty-kpi")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<byte[]> facultyKPI(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "PDF") String format) {
        ReportResponse report = executiveReportService.generateFacultyKPIReport(tenantId, userId, format);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename("faculty_kpi." + format.toLowerCase()).build().toString())
                .contentType(MediaType.parseMediaType(report.getContentType()))
                .body(report.getContent());
    }

    /**
     * Generate infrastructure KPI report.
     */
    @GetMapping("/executive/infrastructure-kpi")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<byte[]> infrastructureKPI(
            @RequestParam String tenantId,
            @RequestParam String userId,
            @RequestParam(defaultValue = "PDF") String format) {
        ReportResponse report = executiveReportService.generateInfrastructureKPIReport(tenantId, userId, format);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment().filename("infrastructure_kpi." + format.toLowerCase()).build().toString())
                .contentType(MediaType.parseMediaType(report.getContentType()))
                .body(report.getContent());
    }
}
