package com.smartclassroom.scheduler.modules.reporting.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Request DTO for generating a report with filter parameters.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportRequest {

    @NotBlank(message = "Report type is required")
    private String reportType; // ATTENDANCE, FACULTY, STUDENT, TIMETABLE, ROOM, LAB, LEAVE, EXECUTIVE

    @NotBlank(message = "Export format is required")
    private String exportFormat; // PDF, XLSX, CSV, JSON, XML, HTML

    private String departmentId;
    private String programId;
    private String semesterId;
    private String sectionId;
    private String batchId;
    private String facultyId;
    private String studentId;
    private String subjectId;
    private String roomId;
    private String academicYear;
    private String status;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    private Double minAttendancePercentage;
    private String templateId;
    private boolean includeCharts;
    private boolean includeSignaturePlaceholder;
}
