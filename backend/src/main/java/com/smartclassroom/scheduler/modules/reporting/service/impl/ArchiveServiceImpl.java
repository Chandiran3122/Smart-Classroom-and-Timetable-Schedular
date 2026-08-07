package com.smartclassroom.scheduler.modules.reporting.service.impl;

import com.smartclassroom.scheduler.modules.reporting.dto.ReportHistoryResponse;
import com.smartclassroom.scheduler.modules.reporting.event.ReportingEvents.*;
import com.smartclassroom.scheduler.modules.reporting.repository.ReportArchiveRepository;
import com.smartclassroom.scheduler.modules.reporting.service.ArchiveService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Archive service implementation for report history, versioning, and retention management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ArchiveServiceImpl implements ArchiveService {

    private final ReportArchiveRepository archiveRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional(readOnly = true)
    public List<ReportHistoryResponse> getReportHistory(String tenantId) {
        return archiveRepository.findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(tenantId).stream()
                .map(a -> ReportHistoryResponse.builder()
                        .id(a.getId())
                        .reportName(a.getReportName())
                        .reportType(a.getReportType())
                        .exportFormat(a.getExportFormat())
                        .generatedBy(a.getGeneratedBy())
                        .generatedAt(a.getCreatedAt())
                        .fileSizeBytes(a.getFileSizeBytes())
                        .version(a.getReportVersion())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReportHistoryResponse> getReportHistoryByType(String tenantId, String reportType) {
        return archiveRepository.findByTenantIdAndReportTypeAndIsDeletedFalse(tenantId, reportType).stream()
                .map(a -> ReportHistoryResponse.builder()
                        .id(a.getId())
                        .reportName(a.getReportName())
                        .reportType(a.getReportType())
                        .exportFormat(a.getExportFormat())
                        .generatedBy(a.getGeneratedBy())
                        .generatedAt(a.getCreatedAt())
                        .fileSizeBytes(a.getFileSizeBytes())
                        .version(a.getReportVersion())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void archiveReport(String tenantId, String reportId) {
        archiveRepository.findById(reportId)
                .filter(r -> r.getTenantId().equals(tenantId))
                .ifPresent(r -> {
                    log.info("Archiving report {} for tenant {}", reportId, tenantId);
                    eventPublisher.publishEvent(new ReportArchivedEvent(this, tenantId, reportId));
                });
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] restoreReport(String tenantId, String reportId, String userId) {
        return archiveRepository.findById(reportId)
                .filter(r -> r.getTenantId().equals(tenantId) && !Boolean.TRUE.equals(r.getIsDeleted()))
                .map(r -> {
                    log.info("Restoring report {} for tenant {}", reportId, tenantId);
                    return r.getReportData();
                })
                .orElse(new byte[0]);
    }

    @Override
    @Transactional
    public void applyRetentionPolicy(String tenantId, int retentionDays) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(retentionDays);
        archiveRepository.findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(tenantId).stream()
                .filter(r -> r.getCreatedAt() != null && r.getCreatedAt().isBefore(cutoffDate))
                .forEach(r -> {
                    r.setIsDeleted(true);
                    archiveRepository.save(r);
                });
        log.info("Applied retention policy of {} days for tenant {}", retentionDays, tenantId);
    }
}
