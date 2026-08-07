package com.smartclassroom.scheduler.modules.infrastructure.repository;

import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomAvailabilityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomAvailabilityRepository extends JpaRepository<RoomAvailabilityEntity, String> {

    List<RoomAvailabilityEntity> findByRoomId(String roomId);

    void deleteByRoomId(String roomId);
}
