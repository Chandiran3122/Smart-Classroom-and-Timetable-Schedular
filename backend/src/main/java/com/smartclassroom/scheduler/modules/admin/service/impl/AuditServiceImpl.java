package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.service.AuditService;
import com.smartclassroom.scheduler.modules.auth.entity.LoginHistoryEntity;
import com.smartclassroom.scheduler.modules.auth.repository.LoginHistoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditServiceImpl implements AuditService {

    private final LoginHistoryRepository loginHistoryRepository;

    public AuditServiceImpl(LoginHistoryRepository loginHistoryRepository) {
        this.loginHistoryRepository = loginHistoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LoginHistoryEntity> getLoginHistory(String tenantId, Pageable pageable) {
        return loginHistoryRepository.findByTenantIdOrderByLoginTimeDesc(tenantId, pageable);
    }
}
