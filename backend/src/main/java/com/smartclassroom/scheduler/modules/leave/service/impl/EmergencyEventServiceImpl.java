package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.leave.entity.EmergencyEventEntity;
import com.smartclassroom.scheduler.modules.leave.enums.EmergencyEventType;
import com.smartclassroom.scheduler.modules.leave.repository.EmergencyEventRepository;
import com.smartclassroom.scheduler.modules.leave.service.EmergencyEventService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmergencyEventServiceImpl implements EmergencyEventService {

    private final EmergencyEventRepository eventRepository;

    public EmergencyEventServiceImpl(EmergencyEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    @Transactional
    public EmergencyEventEntity declareEmergencyEvent(String tenantId, String userId, EmergencyEventType eventType, LocalDateTime start, LocalDateTime end, String description) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start date-time and end date-time must not be null");
        }
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start date-time must be before or equal to end date-time");
        }

        EmergencyEventEntity entity = EmergencyEventEntity.builder()
                .tenantId(tenantId)
                .eventType(eventType)
                .startDateTime(start)
                .endDateTime(end)
                .description(description)
                .isActive(true)
                .createdBy(userId)
                .updatedBy(userId)
                .build();

        return eventRepository.save(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmergencyEventEntity> getActiveEvents(String tenantId) {
        return eventRepository.findByTenantIdAndIsActiveTrue(tenantId);
    }

    @Override
    @Transactional
    public void cancelEmergencyEvent(String eventId) {
        EmergencyEventEntity entity = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Emergency event not found: " + eventId));
        entity.setIsActive(false);
        eventRepository.save(entity);
    }
}
