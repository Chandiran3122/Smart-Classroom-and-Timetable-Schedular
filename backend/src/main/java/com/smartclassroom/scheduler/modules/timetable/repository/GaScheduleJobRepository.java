package com.smartclassroom.scheduler.modules.timetable.repository;

import com.smartclassroom.scheduler.modules.timetable.entity.GaScheduleJobEntity;
import com.smartclassroom.scheduler.modules.timetable.entity.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GaScheduleJobRepository extends JpaRepository<GaScheduleJobEntity, String> {

    List<GaScheduleJobEntity> findByTenantId(String tenantId);

    List<GaScheduleJobEntity> findByTimetableId(String timetableId);

    List<GaScheduleJobEntity> findByTenantIdAndJobStatus(String tenantId, JobStatus jobStatus);
}
