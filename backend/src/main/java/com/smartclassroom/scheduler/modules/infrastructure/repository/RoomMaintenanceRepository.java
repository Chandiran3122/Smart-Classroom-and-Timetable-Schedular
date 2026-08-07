package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomMaintenanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomMaintenanceRepository extends JpaRepository<RoomMaintenanceEntity, String> {

    List<RoomMaintenanceEntity> findByRoomId(String roomId);
}
