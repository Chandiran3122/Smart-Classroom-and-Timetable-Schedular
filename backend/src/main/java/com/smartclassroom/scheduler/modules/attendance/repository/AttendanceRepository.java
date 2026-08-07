package com.smartclassroom.scheduler.modules.attendance.repository;

import com.smartclassroom.scheduler.modules.attendance.entity.AttendanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<AttendanceEntity, String> {

    List<AttendanceEntity> findByTenantIdAndIsDeletedFalse(String tenantId);

    List<AttendanceEntity> findByStudentIdAndIsDeletedFalse(String studentId);

    List<AttendanceEntity> findByFacultyIdAndIsDeletedFalse(String facultyId);

    List<AttendanceEntity> findByTimetableEntryIdAndIsDeletedFalse(String timetableEntryId);

    List<AttendanceEntity> findByStudentIdAndSubjectIdAndIsDeletedFalse(String studentId, String subjectId);

    Optional<AttendanceEntity> findByStudentIdAndTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
            String studentId, String timetableEntryId, LocalDateTime start, LocalDateTime end
    );

    List<AttendanceEntity> findByTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
            String timetableEntryId, LocalDateTime start, LocalDateTime end
    );

    boolean existsByStudentIdAndTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
            String studentId, String timetableEntryId, LocalDateTime start, LocalDateTime end
    );

    boolean existsByFacultyIdAndTimetableEntryIdAndMarkedTimeBetweenAndIsDeletedFalse(
            String facultyId, String timetableEntryId, LocalDateTime start, LocalDateTime end
    );

    List<AttendanceEntity> findByTenantIdAndMarkedTimeBetweenAndIsDeletedFalse(
            String tenantId, LocalDateTime start, LocalDateTime end
    );
}
