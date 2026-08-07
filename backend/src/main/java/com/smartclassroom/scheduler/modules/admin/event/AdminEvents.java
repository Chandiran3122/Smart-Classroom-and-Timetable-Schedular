package com.smartclassroom.scheduler.modules.admin.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

public class AdminEvents {

    @Getter
    public static class DashboardViewedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String userId;

        public DashboardViewedEvent(Object source, String tenantId, String userId) {
            super(source);
            this.tenantId = tenantId;
            this.userId = userId;
        }
    }

    @Getter
    public static class AnalyticsGeneratedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String analyticsType;

        public AnalyticsGeneratedEvent(Object source, String tenantId, String analyticsType) {
            super(source);
            this.tenantId = tenantId;
            this.analyticsType = analyticsType;
        }
    }

    @Getter
    public static class HealthCheckCompletedEvent extends ApplicationEvent {
        private final String status;

        public HealthCheckCompletedEvent(Object source, String status) {
            super(source);
            this.status = status;
        }
    }

    @Getter
    public static class ReportRequestedEvent extends ApplicationEvent {
        private final String tenantId;
        private final String reportName;

        public ReportRequestedEvent(Object source, String tenantId, String reportName) {
            super(source);
            this.tenantId = tenantId;
            this.reportName = reportName;
        }
    }

    @Getter
    public static class KPICalculatedEvent extends ApplicationEvent {
        private final String tenantId;

        public KPICalculatedEvent(Object source, String tenantId) {
            super(source);
            this.tenantId = tenantId;
        }
    }
}
