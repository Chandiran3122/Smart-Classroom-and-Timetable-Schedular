package com.smartclassroom.scheduler.modules.ai.repository;

import com.smartclassroom.scheduler.modules.ai.entity.AIConversationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AIConversationRepository extends JpaRepository<AIConversationEntity, String> {
    Page<AIConversationEntity> findByTenantIdAndUserIdAndIsDeletedFalseOrderByCreatedAtDesc(
            String tenantId, String userId, Pageable pageable);
    List<AIConversationEntity> findByTenantIdAndUserIdAndStatusAndIsDeletedFalse(
            String tenantId, String userId, String status);
}
