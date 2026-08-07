package com.smartclassroom.scheduler.modules.notification.repository;

import com.smartclassroom.scheduler.modules.notification.entity.AnnouncementEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("notificationAnnouncementRepository")
@org.springframework.context.annotation.Primary
public interface AnnouncementRepository extends JpaRepository<AnnouncementEntity, String> {
    Page<AnnouncementEntity> findByTenantIdAndIsDeletedFalseOrderByIsPinnedDescCreatedAtDesc(
            String tenantId, Pageable pageable);
    List<AnnouncementEntity> findByTenantIdAndTargetScopeAndIsDeletedFalse(
            String tenantId, String targetScope);
    List<AnnouncementEntity> findByTenantIdAndIsPinnedTrueAndIsDeletedFalse(String tenantId);
    List<AnnouncementEntity> findByTenantIdAndScopeIdAndIsDeletedFalse(String tenantId, String scopeId);
}
