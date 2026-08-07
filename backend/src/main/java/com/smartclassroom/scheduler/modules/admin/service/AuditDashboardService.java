package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.faculty.entity.AuditLogEntity;
import java.util.List;

public interface AuditDashboardService {
    List<AuditLogEntity> getAuditFeeds(String tenantId);
}
