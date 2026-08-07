package com.smartclassroom.scheduler.modules.reporting.repository;

import com.smartclassroom.scheduler.modules.reporting.entity.ScheduledReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScheduledReportRepository extends JpaRepository<ScheduledReportEntity, String> {
    List<ScheduledReportEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<ScheduledReportEntity> findByIsActiveTrueAndIsDeletedFalse();
}
