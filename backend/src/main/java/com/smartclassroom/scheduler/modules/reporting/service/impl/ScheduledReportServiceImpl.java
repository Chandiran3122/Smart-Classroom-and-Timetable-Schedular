package com.smartclassroom.scheduler.modules.reporting.service.impl;

import com.smartclassroom.scheduler.modules.reporting.dto.ScheduledReportResponse;
import com.smartclassroom.scheduler.modules.reporting.entity.ScheduledReportEntity;
import com.smartclassroom.scheduler.modules.reporting.event.ReportingEvents.*;
import com.smartclassroom.scheduler.modules.reporting.repository.ScheduledReportRepository;
import com.smartclassroom.scheduler.modules.reporting.service.ScheduledReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service for managing scheduled report configurations and triggering executions.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ScheduledReportServiceImpl implements ScheduledReportService {

    private final ScheduledReportRepository scheduledReportRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional(readOnly = true)
    public List<ScheduledReportResponse> getScheduledReports(String tenantId) {
        return scheduledReportRepository.findByTenantIdAndIsDeletedFalse(tenantId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ScheduledReportResponse createSchedule(String tenantId, String userId, ScheduledReportEntity schedule) {
        schedule.setId(UUID.randomUUID().toString());
        schedule.setTenantId(tenantId);
        schedule.setCreatedBy(userId);
        schedule.setActive(true);
        return toResponse(scheduledReportRepository.save(schedule));
    }

    @Override
    @Transactional
    public ScheduledReportResponse updateSchedule(String tenantId, String scheduleId, ScheduledReportEntity updated) {
        return scheduledReportRepository.findById(scheduleId)
                .filter(s -> s.getTenantId().equals(tenantId))
                .map(s -> {
                    s.setReportName(updated.getReportName());
                    s.setCronExpression(updated.getCronExpression());
                    s.setActive(updated.isActive());
                    return toResponse(scheduledReportRepository.save(s));
                })
                .orElseThrow(() -> new RuntimeException("Scheduled report not found: " + scheduleId));
    }

    @Override
    @Transactional
    public void deleteSchedule(String tenantId, String scheduleId) {
        scheduledReportRepository.findById(scheduleId)
                .filter(s -> s.getTenantId().equals(tenantId))
                .ifPresent(s -> {
                    s.setIsDeleted(true);
                    scheduledReportRepository.save(s);
                });
    }

    @Override
    @Transactional
    public void executeScheduledReport(String scheduleId) {
        scheduledReportRepository.findById(scheduleId).ifPresent(s -> {
            log.info("Executing scheduled report: {}", s.getReportName());
            eventPublisher.publishEvent(new ScheduledReportExecutedEvent(this, s.getTenantId(), scheduleId));
        });
    }

    private ScheduledReportResponse toResponse(ScheduledReportEntity e) {
        return ScheduledReportResponse.builder()
                .id(e.getId())
                .reportName(e.getReportName())
                .reportType(e.getReportType())
                .exportFormat(e.getExportFormat())
                .cronExpression(e.getCronExpression())
                .lastRunAt(e.getLastRunAt())
                .nextRunAt(e.getNextRunAt())
                .isActive(e.isActive())
                .build();
    }
}
