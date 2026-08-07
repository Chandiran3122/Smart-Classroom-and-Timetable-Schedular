package com.smartclassroom.scheduler.modules.ai.tool;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportRequest;
import com.smartclassroom.scheduler.modules.reporting.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;

/**
 * AI Tool for generating reports by delegating to ReportService.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class GenerateReportTool implements AITool {

    private final ReportService reportService;

    @Override
    public String getToolName() {
        return "generateReport";
    }

    @Override
    public String getDescription() {
        return "Generate institutional reports in PDF, XLSX, or CSV format";
    }

    @Override
    public Object execute(String tenantId, String userId, Map<String, Object> params) {
        String reportType = (String) params.getOrDefault("reportType", "EXECUTIVE");
        String format = (String) params.getOrDefault("format", "JSON");
        log.info("Tool generateReport executing type={} format={}", reportType, format);

        ReportRequest request = ReportRequest.builder()
                .reportType(reportType)
                .exportFormat(format)
                .startDate(LocalDate.now().minusMonths(1))
                .endDate(LocalDate.now())
                .build();
        return reportService.generateReport(tenantId, userId, request);
    }
}
