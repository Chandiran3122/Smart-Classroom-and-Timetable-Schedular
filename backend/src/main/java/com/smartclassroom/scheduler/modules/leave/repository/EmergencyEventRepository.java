package com.smartclassroom.scheduler.modules.leave.repository;

import com.smartclassroom.scheduler.modules.leave.entity.EmergencyEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EmergencyEventRepository extends JpaRepository<EmergencyEventEntity, String> {

    List<EmergencyEventEntity> findByTenantIdAndIsActiveTrue(String tenantId);

    List<EmergencyEventEntity> findByTenantIdAndIsActiveTrueAndStartDateTimeLessThanEqualAndEndDateTimeGreaterThanEqual(
            String tenantId, LocalDateTime end, LocalDateTime start
    );
}
