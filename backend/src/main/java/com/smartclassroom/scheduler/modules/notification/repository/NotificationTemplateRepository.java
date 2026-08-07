package com.smartclassroom.scheduler.modules.notification.repository;

import com.smartclassroom.scheduler.modules.notification.entity.NotificationTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationTemplateRepository extends JpaRepository<NotificationTemplateEntity, String> {
    List<NotificationTemplateEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<NotificationTemplateEntity> findByTenantIdAndChannelAndIsDeletedFalse(String tenantId, String channel);
    Optional<NotificationTemplateEntity> findByTenantIdAndCategoryAndChannelAndIsActiveTrueAndIsDeletedFalse(
            String tenantId, String category, String channel);
}
