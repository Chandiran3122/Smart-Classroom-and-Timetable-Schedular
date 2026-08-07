package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.service.AuditDashboardService;
import com.smartclassroom.scheduler.modules.faculty.entity.AuditLogEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.AuditLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuditDashboardServiceImpl implements AuditDashboardService {

    private final AuditLogRepository auditLogRepository;

    public AuditDashboardServiceImpl(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogEntity> getAuditFeeds(String tenantId) {
        return auditLogRepository.findAll().stream()
                .filter(a -> tenantId.equals(a.getTenantId()))
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .toList();
    }
}
