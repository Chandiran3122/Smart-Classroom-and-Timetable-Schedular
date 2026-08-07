package com.smartclassroom.scheduler.modules.admin.repository;

import com.smartclassroom.scheduler.modules.admin.entity.HolidayEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HolidayRepository extends JpaRepository<HolidayEntity, String> {
    List<HolidayEntity> findByTenantId(String tenantId);
    List<HolidayEntity> findByTenantIdAndHolidayDateBetween(String tenantId, LocalDate startDate, LocalDate endDate);
    Optional<HolidayEntity> findByTenantIdAndHolidayDate(String tenantId, LocalDate holidayDate);
    boolean existsByTenantIdAndHolidayDate(String tenantId, LocalDate holidayDate);
}
