package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlotEntity, String> {

    List<TimeSlotEntity> findByTenantId(String tenantId);

    List<TimeSlotEntity> findByTenantIdAndWorkingDay(String tenantId, DayOfWeek workingDay);

    boolean existsByTenantIdAndSlotNumberAndWorkingDay(String tenantId, Integer slotNumber, DayOfWeek workingDay);
}
