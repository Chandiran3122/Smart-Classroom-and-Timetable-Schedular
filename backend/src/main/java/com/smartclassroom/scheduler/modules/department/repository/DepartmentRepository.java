package com.smartclassroom.scheduler.modules.department.repository;

import com.smartclassroom.scheduler.modules.department.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("departmentModuleDepartmentRepository")
@org.springframework.context.annotation.Primary
public interface DepartmentRepository extends JpaRepository<DepartmentEntity, String>, JpaSpecificationExecutor<DepartmentEntity> {
    Optional<DepartmentEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    Optional<DepartmentEntity> findByTenantIdAndNameAndIsDeletedFalse(String tenantId, String name);
    List<DepartmentEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    boolean existsByTenantIdAndNameAndIsDeletedFalse(String tenantId, String name);
}
