package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.entity.EmergencyEventEntity;
import com.smartclassroom.scheduler.modules.leave.enums.EmergencyEventType;

import java.time.LocalDateTime;
import java.util.List;

public interface EmergencyEventService {

    EmergencyEventEntity declareEmergencyEvent(String tenantId, String userId, EmergencyEventType eventType, LocalDateTime start, LocalDateTime end, String description);

    List<EmergencyEventEntity> getActiveEvents(String tenantId);

    void cancelEmergencyEvent(String eventId);
}
