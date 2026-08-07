package com.smartclassroom.scheduler.modules.analytics.repository;

import com.smartclassroom.scheduler.modules.analytics.entity.RecommendationHistoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationHistoryRepository extends JpaRepository<RecommendationHistoryEntity, String> {
    Page<RecommendationHistoryEntity> findByTenantIdAndRecipientIdAndIsDeletedFalseOrderByPriorityScoreDescCreatedAtDesc(
            String tenantId, String recipientId, Pageable pageable);
    List<RecommendationHistoryEntity> findByTenantIdAndRecipientIdAndStatusAndIsDeletedFalse(
            String tenantId, String recipientId, String status);
}
