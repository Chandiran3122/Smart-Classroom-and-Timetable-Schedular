package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentCategory;
import com.smartclassroom.scheduler.modules.infrastructure.entity.EquipmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipmentRepository extends JpaRepository<EquipmentEntity, String> {

    Optional<EquipmentEntity> findByTenantIdAndAssetNumber(String tenantId, String assetNumber);

    boolean existsByTenantIdAndAssetNumber(String tenantId, String assetNumber);

    List<EquipmentEntity> findByTenantId(String tenantId);

    List<EquipmentEntity> findByAssignedRoomId(String assignedRoomId);

    List<EquipmentEntity> findByTenantIdAndCategory(String tenantId, EquipmentCategory category);
}
