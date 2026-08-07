package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyAvailabilityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface FacultyAvailabilityRepository extends JpaRepository<FacultyAvailabilityEntity, String> {

    List<FacultyAvailabilityEntity> findByFacultyId(String facultyId);

    List<FacultyAvailabilityEntity> findByFacultyIdAndDayOfWeek(String facultyId, DayOfWeek dayOfWeek);

    void deleteByFacultyId(String facultyId);
}
