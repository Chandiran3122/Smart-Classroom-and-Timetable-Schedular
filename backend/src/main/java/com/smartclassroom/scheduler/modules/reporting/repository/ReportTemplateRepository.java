package com.smartclassroom.scheduler.modules.reporting.repository;

import com.smartclassroom.scheduler.modules.reporting.entity.ReportTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReportTemplateRepository extends JpaRepository<ReportTemplateEntity, String> {
    List<ReportTemplateEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<ReportTemplateEntity> findByTenantIdAndReportTypeAndIsDeletedFalse(String tenantId, String reportType);
    Optional<ReportTemplateEntity> findByTenantIdAndReportTypeAndIsDefaultTrueAndIsDeletedFalse(String tenantId, String reportType);
}
