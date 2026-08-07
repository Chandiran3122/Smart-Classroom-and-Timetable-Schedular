package com.smartclassroom.scheduler.modules.notification.repository;

import com.smartclassroom.scheduler.modules.notification.entity.NotificationPreferenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationPreferenceRepository extends JpaRepository<NotificationPreferenceEntity, String> {
    List<NotificationPreferenceEntity> findByUserIdAndIsDeletedFalse(String userId);
    Optional<NotificationPreferenceEntity> findByUserIdAndChannelAndIsDeletedFalse(String userId, String channel);
    List<NotificationPreferenceEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
}
