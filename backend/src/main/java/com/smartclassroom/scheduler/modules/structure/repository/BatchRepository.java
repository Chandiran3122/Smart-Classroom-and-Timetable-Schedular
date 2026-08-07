package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.entity.BatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BatchRepository extends JpaRepository<BatchEntity, String>, JpaSpecificationExecutor<BatchEntity> {
    Optional<BatchEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    List<BatchEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<BatchEntity> findByTenantIdAndProgramIdAndIsDeletedFalse(String tenantId, String programId);
    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
}
