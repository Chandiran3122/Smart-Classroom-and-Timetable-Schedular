package com.smartclassroom.scheduler.modules.admin.repository;

import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AcademicYearRepository extends JpaRepository<AcademicYearEntity, String> {
    List<AcademicYearEntity> findByTenantId(String tenantId);
    Optional<AcademicYearEntity> findByTenantIdAndIsCurrentTrue(String tenantId);
    Optional<AcademicYearEntity> findByTenantIdAndCode(String tenantId, String code);
    boolean existsByTenantIdAndCode(String tenantId, String code);
    boolean existsByTenantIdAndName(String tenantId, String name);
}
