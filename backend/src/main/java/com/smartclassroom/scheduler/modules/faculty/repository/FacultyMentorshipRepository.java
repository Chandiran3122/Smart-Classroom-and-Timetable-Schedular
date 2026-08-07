package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyMentorshipEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacultyMentorshipRepository extends JpaRepository<FacultyMentorshipEntity, String> {

    List<FacultyMentorshipEntity> findByFacultyId(String facultyId);

    List<FacultyMentorshipEntity> findByBatchId(String batchId);

    List<FacultyMentorshipEntity> findBySectionId(String sectionId);
}
