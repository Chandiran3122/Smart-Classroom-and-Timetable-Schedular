package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayResponse;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayUpdateRequest;
import com.smartclassroom.scheduler.modules.admin.entity.HolidayEntity;
import com.smartclassroom.scheduler.modules.admin.entity.HolidayType;
import com.smartclassroom.scheduler.modules.admin.mapper.HolidayMapper;
import com.smartclassroom.scheduler.modules.admin.repository.HolidayRepository;
import com.smartclassroom.scheduler.modules.admin.service.HolidayService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class HolidayServiceImpl implements HolidayService {

    private final HolidayRepository holidayRepository;
    private final HolidayMapper holidayMapper;

    public HolidayServiceImpl(HolidayRepository holidayRepository, HolidayMapper holidayMapper) {
        this.holidayRepository = holidayRepository;
        this.holidayMapper = holidayMapper;
    }

    @Override
    @Transactional
    public HolidayResponse createHoliday(String tenantId, HolidayCreateRequest request) {
        if (holidayRepository.existsByTenantIdAndHolidayDate(tenantId, request.getHolidayDate())) {
            throw new BadRequestException("Holiday already registered on date: " + request.getHolidayDate());
        }

        HolidayEntity entity = HolidayEntity.builder()
                .tenantId(tenantId)
                .name(request.getName())
                .holidayDate(request.getHolidayDate())
                .holidayType(request.getHolidayType() != null ? request.getHolidayType() : HolidayType.NATIONAL)
                .isRecurring(Boolean.TRUE.equals(request.getIsRecurring()))
                .description(request.getDescription())
                .build();

        return holidayMapper.toDto(holidayRepository.save(entity));
    }

    @Override
    @Transactional
    public HolidayResponse updateHoliday(String id, HolidayUpdateRequest request) {
        HolidayEntity entity = holidayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Holiday not found with ID: " + id));

        if (request.getName() != null) entity.setName(request.getName());
        if (request.getHolidayDate() != null) entity.setHolidayDate(request.getHolidayDate());
        if (request.getHolidayType() != null) entity.setHolidayType(request.getHolidayType());
        if (request.getIsRecurring() != null) entity.setIsRecurring(request.getIsRecurring());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());

        return holidayMapper.toDto(holidayRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public HolidayResponse getHolidayById(String id) {
        HolidayEntity entity = holidayRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Holiday not found with ID: " + id));
        return holidayMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HolidayResponse> getAllHolidays(String tenantId) {
        return holidayMapper.toDtoList(holidayRepository.findByTenantId(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HolidayResponse> getHolidaysInRange(String tenantId, LocalDate startDate, LocalDate endDate) {
        return holidayMapper.toDtoList(holidayRepository.findByTenantIdAndHolidayDateBetween(tenantId, startDate, endDate));
    }

    @Override
    @Transactional
    public void deleteHoliday(String id) {
        holidayRepository.deleteById(id);
    }
}
