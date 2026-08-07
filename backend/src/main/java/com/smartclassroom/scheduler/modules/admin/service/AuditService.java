package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.auth.entity.LoginHistoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuditService {
    Page<LoginHistoryEntity> getLoginHistory(String tenantId, Pageable pageable);
}
