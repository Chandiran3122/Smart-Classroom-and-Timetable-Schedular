package com.smartclassroom.scheduler.modules.programcourse.repository;

import com.smartclassroom.scheduler.modules.programcourse.entity.ProgramEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgramRepository extends JpaRepository<ProgramEntity, String>, JpaSpecificationExecutor<ProgramEntity> {
    Optional<ProgramEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    Optional<ProgramEntity> findByTenantIdAndNameAndIsDeletedFalse(String tenantId, String name);
    List<ProgramEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<ProgramEntity> findByTenantIdAndDepartmentIdAndIsDeletedFalse(String tenantId, String departmentId);
    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    boolean existsByTenantIdAndNameAndIsDeletedFalse(String tenantId, String name);
}
