package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.BuildingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("infrastructureBuildingRepository")
@org.springframework.context.annotation.Primary
public interface BuildingRepository extends JpaRepository<BuildingEntity, String> {

    Optional<BuildingEntity> findByTenantIdAndBuildingCodeAndIsDeletedFalse(String tenantId, String buildingCode);

    boolean existsByTenantIdAndBuildingCodeAndIsDeletedFalse(String tenantId, String buildingCode);

    List<BuildingEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
}
