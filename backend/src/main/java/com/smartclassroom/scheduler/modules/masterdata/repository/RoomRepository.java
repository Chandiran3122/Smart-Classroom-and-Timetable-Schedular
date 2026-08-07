package com.smartclassroom.scheduler.modules.masterdata.repository;

import com.smartclassroom.scheduler.modules.masterdata.entity.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("masterdataRoomRepository")
public interface RoomRepository extends JpaRepository<RoomEntity, String> {
    List<RoomEntity> findByBuildingId(String buildingId);
    List<RoomEntity> findByRoomType(String roomType);
}
