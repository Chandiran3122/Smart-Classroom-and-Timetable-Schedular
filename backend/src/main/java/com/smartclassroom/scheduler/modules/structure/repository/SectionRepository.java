package com.smartclassroom.scheduler.modules.structure.repository;

import com.smartclassroom.scheduler.modules.structure.entity.SectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SectionRepository extends JpaRepository<SectionEntity, String>, JpaSpecificationExecutor<SectionEntity> {
    Optional<SectionEntity> findByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
    List<SectionEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    List<SectionEntity> findByTenantIdAndSemesterIdAndIsDeletedFalse(String tenantId, String semesterId);
    boolean existsByTenantIdAndCodeAndIsDeletedFalse(String tenantId, String code);
}
