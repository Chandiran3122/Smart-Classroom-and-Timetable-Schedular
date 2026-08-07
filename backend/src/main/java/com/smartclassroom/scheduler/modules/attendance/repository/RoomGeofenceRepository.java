package com.smartclassroom.scheduler.modules.attendance.repository;

import com.smartclassroom.scheduler.modules.attendance.entity.RoomGeofenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomGeofenceRepository extends JpaRepository<RoomGeofenceEntity, String> {

    Optional<RoomGeofenceEntity> findByRoomId(String roomId);

    boolean existsByRoomId(String roomId);
}
