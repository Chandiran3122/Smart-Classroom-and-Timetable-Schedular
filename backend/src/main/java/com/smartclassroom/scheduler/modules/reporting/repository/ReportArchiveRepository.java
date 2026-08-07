package com.smartclassroom.scheduler.modules.reporting.repository;

import com.smartclassroom.scheduler.modules.reporting.entity.ReportArchiveEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportArchiveRepository extends JpaRepository<ReportArchiveEntity, String> {
    List<ReportArchiveEntity> findByTenantIdAndIsDeletedFalseOrderByCreatedAtDesc(String tenantId);
    List<ReportArchiveEntity> findByTenantIdAndReportTypeAndIsDeletedFalse(String tenantId, String reportType);
    List<ReportArchiveEntity> findByTenantIdAndGeneratedByAndIsDeletedFalse(String tenantId, String generatedBy);
}
