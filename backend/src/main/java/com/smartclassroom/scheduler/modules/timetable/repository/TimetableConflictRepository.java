package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.ConstraintSeverity;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableConflictEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimetableConflictRepository extends JpaRepository<TimetableConflictEntity, String> {

    List<TimetableConflictEntity> findByTimetableId(String timetableId);

    List<TimetableConflictEntity> findByTimetableIdAndSeverity(String timetableId, ConstraintSeverity severity);

    void deleteByTimetableId(String timetableId);

    int countByTimetableIdAndSeverity(String timetableId, ConstraintSeverity severity);
}
