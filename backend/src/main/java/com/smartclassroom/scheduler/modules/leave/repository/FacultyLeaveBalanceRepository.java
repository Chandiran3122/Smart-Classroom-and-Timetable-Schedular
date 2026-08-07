package com.smartclassroom.scheduler.modules.leave.repository;

import com.smartclassroom.scheduler.modules.leave.entity.FacultyLeaveBalanceEntity;
import com.smartclassroom.scheduler.modules.leave.enums.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FacultyLeaveBalanceRepository extends JpaRepository<FacultyLeaveBalanceEntity, String> {

    List<FacultyLeaveBalanceEntity> findByFacultyId(String facultyId);

    Optional<FacultyLeaveBalanceEntity> findByFacultyIdAndLeaveType(String facultyId, LeaveType leaveType);
}
