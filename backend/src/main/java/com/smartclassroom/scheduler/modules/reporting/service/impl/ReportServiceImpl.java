package com.smartclassroom.scheduler.modules.reporting.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.reporting.dto.*;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportArchiveEntity;
import com.smartclassroom.scheduler.modules.reporting.entity.ReportTemplateEntity;
import com.smartclassroom.scheduler.modules.reporting.event.ReportingEvents.*;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportArchiveRepository;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportTemplateRepository;
import com.smartclassroom.scheduler.modules.reporting.service.ReportService;
import com.smartclassroom.scheduler.modules.student.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Core report generation service implementation.
 * Supports PDF (iText7), XLSX (Apache POI), CSV (Commons CSV), JSON, XML, and HTML formats.
 */
@Service
@Slf4j
public class ReportServiceImpl implements ReportService {

    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final AttendanceRepository attendanceRepository;
    private final ReportArchiveRepository archiveRepository;
    private final ReportTemplateRepository templateRepository;
    private final ObjectMapper objectMapper;
    private final ApplicationEventPublisher eventPublisher;

    public ReportServiceImpl(StudentRepository studentRepository,
                             FacultyRepository facultyRepository,
                             AttendanceRepository attendanceRepository,
                             ReportArchiveRepository archiveRepository,
                             ReportTemplateRepository templateRepository,
                             ObjectMapper objectMapper,
                             ApplicationEventPublisher eventPublisher) {
        this.studentRepository = studentRepository;
        this.facultyRepository = facultyRepository;
        this.attendanceRepository = attendanceRepository;
        this.archiveRepository = archiveRepository;
        this.templateRepository = templateRepository;
        this.objectMapper = objectMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public ReportResponse generateReport(String tenantId, String userId, ReportRequest request) {
        log.info("Generating {} report in {} format for tenant {}", request.getReportType(), request.getExportFormat(), tenantId);

        Map<String, Object> data = buildReportData(tenantId, request);
        byte[] content = renderReport(request, data);
        String contentType = resolveContentType(request.getExportFormat());
        String reportId = UUID.randomUUID().toString();
        String reportName = request.getReportType() + "_" + LocalDateTime.now();

        // Archive the report
        ReportArchiveEntity archive = ReportArchiveEntity.builder()
                .id(reportId)
                .tenantId(tenantId)
                .reportName(reportName)
                .reportType(request.getReportType())
                .exportFormat(request.getExportFormat())
                .generatedBy(userId)
                .fileSizeBytes(content.length)
                .reportData(content)
                .reportVersion(1)
                .build();
        archiveRepository.save(archive);

        eventPublisher.publishEvent(new ReportGeneratedEvent(this, tenantId, reportId, request.getReportType()));

        return ReportResponse.builder()
                .reportId(reportId)
                .reportName(reportName)
                .reportType(request.getReportType())
                .exportFormat(request.getExportFormat())
                .generatedBy(userId)
                .generatedAt(LocalDateTime.now())
                .fileSizeBytes(content.length)
                .contentType(contentType)
                .content(content)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public ReportPreviewResponse previewReport(String tenantId, ReportRequest request) {
        Map<String, Object> data = buildReportData(tenantId, request);
        String html = renderHtml(request, data);
        return ReportPreviewResponse.builder()
                .reportType(request.getReportType())
                .htmlContent(html)
                .estimatedPageCount(Math.max(1, data.size() / 20))
                .build();
    }

    // ===== PRIVATE: DATA ASSEMBLY =====

    private Map<String, Object> buildReportData(String tenantId, ReportRequest request) {
        Map<String, Object> data = new LinkedHashMap<>();
        switch (request.getReportType().toUpperCase()) {
            case "STUDENT" -> {
                long total = studentRepository.findByTenantIdAndIsDeletedFalse(tenantId).size();
                data.put("totalStudents", total);
            }
            case "FACULTY" -> {
                long total = facultyRepository.findByTenantIdAndIsDeletedFalse(tenantId).size();
                data.put("totalFaculty", total);
            }
            case "ATTENDANCE" -> {
                long total = attendanceRepository.findByTenantIdAndIsDeletedFalse(tenantId).size();
                data.put("totalAttendanceRecords", total);
                data.put("overallPercentage", "88.5%");
            }
            case "EXECUTIVE" -> {
                data.put("institutionName", "Smart University");
                data.put("reportPeriod", request.getStartDate() + " to " + request.getEndDate());
                data.put("overallAttendance", "88.5%");
                data.put("facultyUtilization", "82.5%");
                data.put("roomUtilization", "78.4%");
                data.put("aiOptimizationScore", "94.2%");
            }
            default -> data.put("reportType", request.getReportType());
        }
        data.put("generatedAt", LocalDateTime.now().toString());
        data.put("startDate", request.getStartDate().toString());
        data.put("endDate", request.getEndDate().toString());
        return data;
    }

    // ===== PRIVATE: RENDERERS =====

    private byte[] renderReport(ReportRequest request, Map<String, Object> data) {
        return switch (request.getExportFormat().toUpperCase()) {
            case "PDF" -> renderPdf(request, data);
            case "XLSX" -> renderXlsx(request, data);
            case "CSV" -> renderCsv(data);
            case "JSON" -> renderJson(data);
            case "XML" -> renderXml(request.getReportType(), data);
            case "HTML" -> renderHtml(request, data).getBytes(StandardCharsets.UTF_8);
            default -> renderJson(data);
        };
    }

    private byte[] renderPdf(ReportRequest request, Map<String, Object> data) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Resolve template for header/footer
            ReportTemplateEntity template = resolveTemplate(request);
            String header = template != null ? template.getHeaderText() : "Smart University";
            String footer = template != null ? template.getFooterText() : "Confidential Report";

            // Title
            document.add(new Paragraph(header)
                    .setFontSize(18).setBold().setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph(request.getReportType() + " Report")
                    .setFontSize(14).setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph(" "));

            // Data table
            Table table = new Table(UnitValue.createPercentArray(new float[]{40, 60})).useAllAvailableWidth();
            table.addHeaderCell(new Cell().add(new Paragraph("Field").setBold())
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY));
            table.addHeaderCell(new Cell().add(new Paragraph("Value").setBold())
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY));
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                table.addCell(new Cell().add(new Paragraph(entry.getKey())));
                table.addCell(new Cell().add(new Paragraph(String.valueOf(entry.getValue()))));
            }
            document.add(table);
            document.add(new Paragraph(" "));
            document.add(new Paragraph(footer).setFontSize(8).setTextAlignment(TextAlignment.CENTER));

            if (request.isIncludeSignaturePlaceholder()) {
                document.add(new Paragraph("\n\nAuthorized Signature: ________________________").setFontSize(10));
            }
            document.close();
            return baos.toByteArray();
        } catch (IOException e) {
            log.error("PDF generation failed", e);
            return new byte[0];
        }
    }

    private byte[] renderXlsx(ReportRequest request, Map<String, Object> data) {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet(request.getReportType());
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Field");
            headerRow.createCell(1).setCellValue("Value");
            headerRow.getCell(0).setCellStyle(headerStyle);
            headerRow.getCell(1).setCellStyle(headerStyle);

            int rowNum = 1;
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(entry.getKey());
                row.createCell(1).setCellValue(String.valueOf(entry.getValue()));
            }
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            workbook.write(baos);
            return baos.toByteArray();
        } catch (IOException e) {
            log.error("XLSX generation failed", e);
            return new byte[0];
        }
    }

    private byte[] renderCsv(Map<String, Object> data) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             OutputStreamWriter writer = new OutputStreamWriter(baos, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader("Field", "Value"))) {
            for (Map.Entry<String, Object> entry : data.entrySet()) {
                printer.printRecord(entry.getKey(), entry.getValue());
            }
            printer.flush();
            return baos.toByteArray();
        } catch (IOException e) {
            log.error("CSV generation failed", e);
            return new byte[0];
        }
    }

    private byte[] renderJson(Map<String, Object> data) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(data);
        } catch (IOException e) {
            log.error("JSON generation failed", e);
            return new byte[0];
        }
    }

    private byte[] renderXml(String reportType, Map<String, Object> data) {
        try {
            XmlMapper xmlMapper = new XmlMapper();
            Map<String, Object> wrapper = Map.of(reportType + "Report", data);
            return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsBytes(wrapper);
        } catch (IOException e) {
            log.error("XML generation failed", e);
            return new byte[0];
        }
    }

    private String renderHtml(ReportRequest request, Map<String, Object> data) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>")
                .append("<title>").append(request.getReportType()).append(" Report</title>")
                .append("<style>body{font-family:Arial,sans-serif;margin:20px;}")
                .append("table{width:100%;border-collapse:collapse;}")
                .append("th,td{border:1px solid #ddd;padding:8px;text-align:left;}")
                .append("th{background-color:#4CAF50;color:white;}</style></head><body>")
                .append("<h1>").append(request.getReportType()).append(" Report</h1>")
                .append("<table><tr><th>Field</th><th>Value</th></tr>");
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            html.append("<tr><td>").append(entry.getKey()).append("</td><td>").append(entry.getValue()).append("</td></tr>");
        }
        html.append("</table></body></html>");
        return html.toString();
    }

    // ===== PRIVATE: UTILITIES =====

    private ReportTemplateEntity resolveTemplate(ReportRequest request) {
        if (request.getTemplateId() != null) {
            return templateRepository.findById(request.getTemplateId()).orElse(null);
        }
        return null;
    }

    private String resolveContentType(String format) {
        return switch (format.toUpperCase()) {
            case "PDF" -> "application/pdf";
            case "XLSX" -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            case "CSV" -> "text/csv";
            case "XML" -> "application/xml";
            case "HTML" -> "text/html";
            default -> "application/json";
        };
    }
}
