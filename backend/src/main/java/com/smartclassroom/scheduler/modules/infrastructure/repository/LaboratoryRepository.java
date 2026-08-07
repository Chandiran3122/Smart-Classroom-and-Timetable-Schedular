package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.LaboratoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LaboratoryRepository extends JpaRepository<LaboratoryEntity, String> {

    Optional<LaboratoryEntity> findByTenantIdAndLaboratoryCodeAndIsDeletedFalse(String tenantId, String laboratoryCode);

    boolean existsByTenantIdAndLaboratoryCodeAndIsDeletedFalse(String tenantId, String laboratoryCode);

    List<LaboratoryEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<LaboratoryEntity> findByTenantIdAndDepartmentIdAndIsDeletedFalse(String tenantId, String departmentId);
}
