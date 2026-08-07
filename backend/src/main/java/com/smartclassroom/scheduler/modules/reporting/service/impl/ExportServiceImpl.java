package com.smartclassroom.scheduler.modules.reporting.service.impl;

import com.smartclassroom.scheduler.modules.reporting.dto.ExportResponse;
import com.smartclassroom.scheduler.modules.reporting.dto.ReportRequest;
import com.smartclassroom.scheduler.modules.reporting.dto.ReportResponse;
import com.smartclassroom.scheduler.modules.reporting.event.ReportingEvents.*;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportArchiveRepository;
import com.smartclassroom.scheduler.modules.reporting.service.ExportService;
import com.smartclassroom.scheduler.modules.reporting.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Export service implementation handling format conversion and secure downloads.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ExportServiceImpl implements ExportService {

    private final ReportService reportService;
    private final ReportArchiveRepository archiveRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public ExportResponse exportReport(String tenantId, String userId, ReportRequest request) {
        log.info("Exporting {} report in {} format", request.getReportType(), request.getExportFormat());
        ReportResponse report = reportService.generateReport(tenantId, userId, request);
        eventPublisher.publishEvent(new ReportExportedEvent(this, tenantId, report.getReportId(), request.getExportFormat()));
        return ExportResponse.builder()
                .exportId(UUID.randomUUID().toString())
                .reportType(request.getReportType())
                .exportFormat(request.getExportFormat())
                .status("COMPLETED")
                .fileSizeBytes(report.getFileSizeBytes())
                .downloadUrl("/api/v1/reports/download/" + report.getReportId())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] downloadReport(String tenantId, String reportId, String userId) {
        log.info("Downloading report {} by user {}", reportId, userId);
        return archiveRepository.findById(reportId)
                .filter(r -> r.getTenantId().equals(tenantId))
                .map(r -> {
                    eventPublisher.publishEvent(new ReportDownloadedEvent(this, tenantId, reportId, userId));
                    return r.getReportData();
                })
                .orElse(new byte[0]);
    }
}
