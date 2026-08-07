package com.smartclassroom.scheduler.modules.leave.repository;

import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FacultyLeaveRepository extends JpaRepository<FacultyLeaveEntity, String> {

    List<FacultyLeaveEntity> findByTenantId(String tenantId);

    List<FacultyLeaveEntity> findByFacultyId(String facultyId);

    List<FacultyLeaveEntity> findByFacultyIdAndLeaveStatus(String facultyId, LeaveStatus leaveStatus);

    List<FacultyLeaveEntity> findByTenantIdAndLeaveStatus(String tenantId, LeaveStatus leaveStatus);

    List<FacultyLeaveEntity> findByFacultyIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(String facultyId, LocalDate endDate, LocalDate startDate);
}
