package com.smartclassroom.scheduler.modules.analytics.repository;

import com.smartclassroom.scheduler.modules.analytics.entity.PredictionHistoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PredictionHistoryRepository extends JpaRepository<PredictionHistoryEntity, String> {
    Page<PredictionHistoryEntity> findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(String tenantId, Pageable pageable);
    List<PredictionHistoryEntity> findByTenantIdAndTargetTypeAndTargetIdAndIsDeletedFalse(
            String tenantId, String targetType, String targetId);
}
