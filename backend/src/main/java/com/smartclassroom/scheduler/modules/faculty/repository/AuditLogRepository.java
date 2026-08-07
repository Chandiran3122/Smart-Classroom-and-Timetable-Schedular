package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.AuditLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLogEntity, String> {

    List<AuditLogEntity> findByTenantIdAndUserIdOrderByCreatedAtDesc(String tenantId, String userId);
}
