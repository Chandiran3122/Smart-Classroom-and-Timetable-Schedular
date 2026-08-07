package com.smartclassroom.scheduler.modules.timetable.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotResponse;
import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import com.smartclassroom.scheduler.modules.timetable.mapper.TimeSlotMapper;
import com.smartclassroom.scheduler.modules.timetable.repository.TimeSlotRepository;
import com.smartclassroom.scheduler.modules.timetable.service.TimeSlotService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

@Service
public class TimeSlotServiceImpl implements TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;
    private final TimeSlotMapper timeSlotMapper;

    public TimeSlotServiceImpl(TimeSlotRepository timeSlotRepository, TimeSlotMapper timeSlotMapper) {
        this.timeSlotRepository = timeSlotRepository;
        this.timeSlotMapper = timeSlotMapper;
    }

    @Override
    @Transactional
    public TimeSlotResponse createTimeSlot(String tenantId, String currentUserId, TimeSlotRequest request) {
        if (timeSlotRepository.existsByTenantIdAndSlotNumberAndWorkingDay(tenantId, request.getSlotNumber(), request.getWorkingDay())) {
            throw new BadRequestException("Time slot number " + request.getSlotNumber() + " already exists for " + request.getWorkingDay());
        }
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new BadRequestException("End time must be after start time");
        }
        TimeSlotEntity entity = buildEntity(tenantId, currentUserId, request);
        return timeSlotMapper.toDto(timeSlotRepository.save(entity));
    }

    @Override
    @Transactional
    public TimeSlotResponse updateTimeSlot(String id, String currentUserId, TimeSlotRequest request) {
        TimeSlotEntity entity = timeSlotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found: " + id));
        entity.setSlotNumber(request.getSlotNumber());
        entity.setStartTime(request.getStartTime());
        entity.setEndTime(request.getEndTime());
        entity.setDurationMinutes(request.getDurationMinutes() != null ? request.getDurationMinutes() : 60);
        entity.setWorkingDay(request.getWorkingDay());
        entity.setIsBreakSlot(request.getIsBreakSlot() != null ? request.getIsBreakSlot() : false);
        entity.setIsLunchSlot(request.getIsLunchSlot() != null ? request.getIsLunchSlot() : false);
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        entity.setUpdatedBy(currentUserId);
        return timeSlotMapper.toDto(timeSlotRepository.save(entity));
    }

    @Override
    @Transactional
    public void deleteTimeSlot(String id) {
        if (!timeSlotRepository.existsById(id))
            throw new ResourceNotFoundException("Time slot not found: " + id);
        timeSlotRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public TimeSlotResponse getTimeSlotById(String id) {
        return timeSlotMapper.toDto(timeSlotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Time slot not found: " + id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimeSlotResponse> getAllTimeSlots(String tenantId) {
        return timeSlotMapper.toDtoList(timeSlotRepository.findByTenantId(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimeSlotResponse> getTimeSlotsByDay(String tenantId, DayOfWeek day) {
        return timeSlotMapper.toDtoList(timeSlotRepository.findByTenantIdAndWorkingDay(tenantId, day));
    }

    @Override
    @Transactional
    public List<TimeSlotResponse> bulkCreateTimeSlots(String tenantId, String currentUserId, List<TimeSlotRequest> requests) {
        List<TimeSlotEntity> entities = new ArrayList<>();
        for (TimeSlotRequest req : requests) {
            if (!timeSlotRepository.existsByTenantIdAndSlotNumberAndWorkingDay(tenantId, req.getSlotNumber(), req.getWorkingDay())) {
                entities.add(buildEntity(tenantId, currentUserId, req));
            }
        }
        return timeSlotMapper.toDtoList(timeSlotRepository.saveAll(entities));
    }

    private TimeSlotEntity buildEntity(String tenantId, String userId, TimeSlotRequest req) {
        return TimeSlotEntity.builder()
                .tenantId(tenantId)
                .slotNumber(req.getSlotNumber())
                .startTime(req.getStartTime())
                .endTime(req.getEndTime())
                .durationMinutes(req.getDurationMinutes() != null ? req.getDurationMinutes() : 60)
                .workingDay(req.getWorkingDay())
                .isBreakSlot(req.getIsBreakSlot() != null ? req.getIsBreakSlot() : false)
                .isLunchSlot(req.getIsLunchSlot() != null ? req.getIsLunchSlot() : false)
                .status(req.getStatus() != null ? req.getStatus() : "ACTIVE")
                .createdBy(userId)
                .updatedBy(userId)
                .build();
    }
}
