package com.smartclassroom.scheduler.modules.leave.repository;

import com.smartclassroom.scheduler.modules.leave.entity.RoomBlockoutEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RoomBlockoutRepository extends JpaRepository<RoomBlockoutEntity, String> {

    List<RoomBlockoutEntity> findByTenantIdAndIsActiveTrue(String tenantId);

    List<RoomBlockoutEntity> findByRoomIdAndIsActiveTrueAndStartDateTimeLessThanEqualAndEndDateTimeGreaterThanEqual(String roomId, LocalDateTime end, LocalDateTime start);

    List<RoomBlockoutEntity> findByLaboratoryIdAndIsActiveTrueAndStartDateTimeLessThanEqualAndEndDateTimeGreaterThanEqual(String laboratoryId, LocalDateTime end, LocalDateTime start);
}
