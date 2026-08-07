package com.smartclassroom.scheduler.modules.reporting.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * Application events published by the reporting platform.
 */
public class ReportingEvents {

    @Getter
    public static class ReportGeneratedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String reportId;
        private final String reportType;

        public ReportGeneratedEvent(Object source, String tenantId, String reportId, String reportType) {
            super(source);
            this.tenantId = tenantId;
            this.reportId = reportId;
            this.reportType = reportType;
        }
    }

    @Getter
    public static class ReportExportedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String reportId;
        private final String exportFormat;

        public ReportExportedEvent(Object source, String tenantId, String reportId, String exportFormat) {
            super(source);
            this.tenantId = tenantId;
            this.reportId = reportId;
            this.exportFormat = exportFormat;
        }
    }

    @Getter
    public static class ReportArchivedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String reportId;

        public ReportArchivedEvent(Object source, String tenantId, String reportId) {
            super(source);
            this.tenantId = tenantId;
            this.reportId = reportId;
        }
    }

    @Getter
    public static class ScheduledReportExecutedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String scheduledReportId;

        public ScheduledReportExecutedEvent(Object source, String tenantId, String scheduledReportId) {
            super(source);
            this.tenantId = tenantId;
            this.scheduledReportId = scheduledReportId;
        }
    }

    @Getter
    public static class ReportDownloadedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String reportId;
        private final String downloadedBy;

        public ReportDownloadedEvent(Object source, String tenantId, String reportId, String downloadedBy) {
            super(source);
            this.tenantId = tenantId;
            this.reportId = reportId;
            this.downloadedBy = downloadedBy;
        }
    }
}
