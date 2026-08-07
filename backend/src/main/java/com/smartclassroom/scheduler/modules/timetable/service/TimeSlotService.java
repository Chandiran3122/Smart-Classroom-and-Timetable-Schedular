package com.smartclassroom.scheduler.modules.timetable.service;

import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotResponse;

import java.time.DayOfWeek;
import java.util.List;

public interface TimeSlotService {

    TimeSlotResponse createTimeSlot(String tenantId, String currentUserId, TimeSlotRequest request);

    TimeSlotResponse updateTimeSlot(String id, String currentUserId, TimeSlotRequest request);

    void deleteTimeSlot(String id);

    TimeSlotResponse getTimeSlotById(String id);

    List<TimeSlotResponse> getAllTimeSlots(String tenantId);

    List<TimeSlotResponse> getTimeSlotsByDay(String tenantId, DayOfWeek day);

    List<TimeSlotResponse> bulkCreateTimeSlots(String tenantId, String currentUserId, List<TimeSlotRequest> requests);
}
