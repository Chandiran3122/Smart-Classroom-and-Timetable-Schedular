package com.smartclassroom.scheduler.modules.faculty.repository;

import com.smartclassroom.scheduler.modules.faculty.entity.ClassNoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClassNoteRepository extends JpaRepository<ClassNoteEntity, String> {

    Optional<ClassNoteEntity> findByTenantIdAndTimetableEntryIdAndNoteDate(
            String tenantId, String timetableEntryId, LocalDate noteDate
    );

    List<ClassNoteEntity> findByTenantIdAndFacultyId(String tenantId, String facultyId);
}
