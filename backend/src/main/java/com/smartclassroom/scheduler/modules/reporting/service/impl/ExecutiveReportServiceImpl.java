package com.smartclassroom.scheduler.modules.reporting.service.impl;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportRequest;
import com.smartclassroom.scheduler.modules.reporting.dto.ReportResponse;
import com.smartclassroom.scheduler.modules.reporting.service.ExecutiveReportService;
import com.smartclassroom.scheduler.modules.reporting.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * Executive report service generating high-level KPI summary reports for institutional leadership.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ExecutiveReportServiceImpl implements ExecutiveReportService {

    private final ReportService reportService;

    @Override
    @Transactional
    public ReportResponse generateExecutiveSummaryReport(String tenantId, String userId, String exportFormat) {
        log.info("Generating executive summary report for tenant {}", tenantId);
        ReportRequest request = ReportRequest.builder()
                .reportType("EXECUTIVE")
                .exportFormat(exportFormat)
                .startDate(LocalDate.now().minusMonths(6))
                .endDate(LocalDate.now())
                .includeSignaturePlaceholder(true)
                .build();
        return reportService.generateReport(tenantId, userId, request);
    }

    @Override
    @Transactional
    public ReportResponse generateAttendanceKPIReport(String tenantId, String userId, String exportFormat) {
        log.info("Generating attendance KPI report for tenant {}", tenantId);
        ReportRequest request = ReportRequest.builder()
                .reportType("ATTENDANCE")
                .exportFormat(exportFormat)
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();
        return reportService.generateReport(tenantId, userId, request);
    }

    @Override
    @Transactional
    public ReportResponse generateFacultyKPIReport(String tenantId, String userId, String exportFormat) {
        log.info("Generating faculty KPI report for tenant {}", tenantId);
        ReportRequest request = ReportRequest.builder()
                .reportType("FACULTY")
                .exportFormat(exportFormat)
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();
        return reportService.generateReport(tenantId, userId, request);
    }

    @Override
    @Transactional
    public ReportResponse generateInfrastructureKPIReport(String tenantId, String userId, String exportFormat) {
        log.info("Generating infrastructure KPI report for tenant {}", tenantId);
        ReportRequest request = ReportRequest.builder()
                .reportType("ROOM")
                .exportFormat(exportFormat)
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();
        return reportService.generateReport(tenantId, userId, request);
    }
}
