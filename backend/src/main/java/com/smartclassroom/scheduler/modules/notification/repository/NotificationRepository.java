package com.smartclassroom.scheduler.modules.notification.repository;

import com.smartclassroom.scheduler.modules.notification.entity.NotificationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<NotificationEntity, String> {
    Page<NotificationEntity> findByRecipientIdAndIsDeletedFalseOrderByCreatedAtDesc(String recipientId, Pageable pageable);
    List<NotificationEntity> findByRecipientIdAndIsReadFalseAndIsDeletedFalse(String recipientId);
    long countByRecipientIdAndIsReadFalseAndIsDeletedFalse(String recipientId);
    List<NotificationEntity> findByTenantIdAndStatusAndRetryCountLessThanAndIsDeletedFalse(
            String tenantId, String status, int maxRetries);
    List<NotificationEntity> findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(String tenantId);
}
