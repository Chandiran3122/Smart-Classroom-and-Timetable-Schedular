package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.entity.AcademicTermEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AcademicTermRepository extends JpaRepository<AcademicTermEntity, String>, JpaSpecificationExecutor<AcademicTermEntity> {
    Optional<AcademicTermEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    Optional<AcademicTermEntity> findByTenantIdAndIsCurrentTrueAndIsDeletedFalse(String tenantId);
    List<AcademicTermEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<AcademicTermEntity> findByTenantIdAndAcademicYearIdAndIsDeletedFalse(String tenantId, String academicYearId);
    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
}
