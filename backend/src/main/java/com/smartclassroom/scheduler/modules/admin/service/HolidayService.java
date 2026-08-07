package com.smartclassroom.scheduler.modules.admin.service;

import com.smartclassroom.scheduler.modules.admin.dto.HolidayCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayResponse;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayUpdateRequest;

import java.time.LocalDate;
import java.util.List;

public interface HolidayService {
    HolidayResponse createHoliday(String tenantId, HolidayCreateRequest request);
    HolidayResponse updateHoliday(String id, HolidayUpdateRequest request);
    HolidayResponse getHolidayById(String id);
    List<HolidayResponse> getAllHolidays(String tenantId);
    List<HolidayResponse> getHolidaysInRange(String tenantId, LocalDate startDate, LocalDate endDate);
    void deleteHoliday(String id);
}
