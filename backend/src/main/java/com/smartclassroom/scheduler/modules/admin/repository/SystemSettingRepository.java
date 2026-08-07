package com.smartclassroom.scheduler.modules.admin.repository;

import com.smartclassroom.scheduler.modules.admin.entity.SystemSettingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SystemSettingRepository extends JpaRepository<SystemSettingEntity, String> {
    List<SystemSettingEntity> findByTenantId(String tenantId);
    Optional<SystemSettingEntity> findByTenantIdAndSettingKey(String tenantId, String settingKey);
}
