package com.smartclassroom.scheduler.modules.notification.event;

import com.smartclassroom.scheduler.modules.notification.dto.NotificationRequest;
import com.smartclassroom.scheduler.modules.notification.service.NotificationService;
import com.smartclassroom.scheduler.modules.reporting.event.ReportingEvents.ReportGeneratedEvent;
import com.smartclassroom.scheduler.modules.reporting.event.ReportingEvents.ScheduledReportExecutedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Event listener handling system event triggers (e.g. report generation, schedule completion)
 * to automatically generate notifications.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationEventListener {

    private final NotificationService notificationService;

    @Async
    @EventListener
    public void handleReportGenerated(ReportGeneratedEvent event) {
        log.info("Received ReportGeneratedEvent for reportId={}", event.getReportId());
        NotificationRequest request = NotificationRequest.builder()
                .notificationType("REPORT")
                .channel("IN_APP")
                .recipientIds(List.of("SYSTEM_ADMIN"))
                .recipientType("ADMIN")
                .title("Report Ready")
                .body("Report " + event.getReportType() + " (ID: " + event.getReportId() + ") has been generated successfully.")
                .priority("NORMAL")
                .build();
        notificationService.sendNotification(event.getTenantId(), "SYSTEM", request);
    }

    @Async
    @EventListener
    public void handleScheduledReportExecuted(ScheduledReportExecutedEvent event) {
        log.info("Received ScheduledReportExecutedEvent for scheduleId={}", event.getScheduledReportId());
        NotificationRequest request = NotificationRequest.builder()
                .notificationType("REPORT")
                .channel("EMAIL")
                .recipientIds(List.of("SYSTEM_ADMIN"))
                .recipientType("ADMIN")
                .title("Scheduled Report Completed")
                .body("Scheduled report configuration (ID: " + event.getScheduledReportId() + ") executed.")
                .priority("NORMAL")
                .build();
        notificationService.sendNotification(event.getTenantId(), "SYSTEM", request);
    }
}
