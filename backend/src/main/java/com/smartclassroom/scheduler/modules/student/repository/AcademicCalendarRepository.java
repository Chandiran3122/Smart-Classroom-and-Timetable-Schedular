package com.smartclassroom.scheduler.modules.student.repository;

import com.smartclassroom.scheduler.modules.student.entity.AcademicCalendarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AcademicCalendarRepository extends JpaRepository<AcademicCalendarEntity, String> {

    List<AcademicCalendarEntity> findByTenantIdAndEventDateBetweenAndIsDeletedFalseOrderByEventDateAsc(
            String tenantId, LocalDate start, LocalDate end
    );

    List<AcademicCalendarEntity> findByTenantIdAndTitleContainingIgnoreCaseAndIsDeletedFalse(String tenantId, String title);
}
