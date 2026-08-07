package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("infrastructureRoomRepository")
@org.springframework.context.annotation.Primary
public interface RoomRepository extends JpaRepository<RoomEntity, String>, JpaSpecificationExecutor<RoomEntity> {

    Optional<RoomEntity> findByTenantIdAndRoomCodeAndIsDeletedFalse(String tenantId, String roomCode);

    boolean existsByTenantIdAndRoomCodeAndIsDeletedFalse(String tenantId, String roomCode);

    List<RoomEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<RoomEntity> findByTenantIdAndBuildingIdAndIsDeletedFalse(String tenantId, String buildingId);

    List<RoomEntity> findByTenantIdAndRoomTypeAndIsDeletedFalse(String tenantId, RoomType roomType);
}
