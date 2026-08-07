package com.smartclassroom.scheduler.modules.leave.repository;

import com.smartclassroom.scheduler.modules.leave.entity.FacultySubstitutionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FacultySubstitutionRepository extends JpaRepository<FacultySubstitutionEntity, String> {

    List<FacultySubstitutionEntity> findByLeaveRequestId(String leaveRequestId);

    List<FacultySubstitutionEntity> findBySubstituteFacultyIdAndSubstitutionDate(String substituteFacultyId, LocalDate substitutionDate);

    List<FacultySubstitutionEntity> findByTimetableEntryIdAndSubstitutionDate(String timetableEntryId, LocalDate substitutionDate);
}
