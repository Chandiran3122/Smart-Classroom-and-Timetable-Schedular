package com.smartclassroom.scheduler.modules.admin.repository;

import com.smartclassroom.scheduler.modules.admin.entity.WorkingDayConfigEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkingDayConfigRepository extends JpaRepository<WorkingDayConfigEntity, String> {
    List<WorkingDayConfigEntity> findByTenantId(String tenantId);
    Optional<WorkingDayConfigEntity> findByTenantIdAndDayOfWeek(String tenantId, String dayOfWeek);
}
