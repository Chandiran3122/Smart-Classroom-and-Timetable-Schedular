package com.smartclassroom.scheduler.modules.attendance.repository;

import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceCorrectionEntity;
import com.smartclassroom.scheduler.modules.attendance.enums.CorrectionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceCorrectionRepository extends JpaRepository<AttendanceCorrectionEntity, String> {

    List<AttendanceCorrectionEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<AttendanceCorrectionEntity> findByTenantIdAndStatusAndIsDeletedFalse(String tenantId, CorrectionStatus status);

    List<AttendanceCorrectionEntity> findByAttendanceIdAndIsDeletedFalse(String attendanceId);
}
