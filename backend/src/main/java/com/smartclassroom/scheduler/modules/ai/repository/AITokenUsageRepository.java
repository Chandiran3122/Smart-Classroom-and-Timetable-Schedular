package com.smartclassroom.scheduler.modules.ai.repository;

import com.smartclassroom.scheduler.modules.ai.entity.AITokenUsageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AITokenUsageRepository extends JpaRepository<AITokenUsageEntity, String> {
    List<AITokenUsageEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<AITokenUsageEntity> findByTenantIdAndUserIdAndIsDeletedFalse(String tenantId, String userId);
}
