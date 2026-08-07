package com.smartclassroom.scheduler.modules.analytics.repository;

import com.smartclassroom.scheduler.modules.analytics.entity.MLModelRegistryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MLModelRegistryRepository extends JpaRepository<MLModelRegistryEntity, String> {
    List<MLModelRegistryEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    Optional<MLModelRegistryEntity> findByTenantIdAndTargetTypeAndIsActiveTrueAndIsDeletedFalse(
            String tenantId, String targetType);
}
