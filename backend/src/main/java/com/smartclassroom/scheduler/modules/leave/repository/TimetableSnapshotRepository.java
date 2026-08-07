package com.smartclassroom.scheduler.modules.leave.repository;

import com.smartclassroom.scheduler.modules.leave.entity.TimetableSnapshotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimetableSnapshotRepository extends JpaRepository<TimetableSnapshotEntity, String> {

    List<TimetableSnapshotEntity> findByTimetableId(String timetableId);
}
