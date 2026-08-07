package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.AvailabilityType;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyAvailabilityEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.AvailabilityMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyAvailabilityRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.service.AvailabilityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AvailabilityServiceImpl implements AvailabilityService {

    private final FacultyAvailabilityRepository availabilityRepository;
    private final FacultyRepository facultyRepository;
    private final AvailabilityMapper availabilityMapper;

    public AvailabilityServiceImpl(FacultyAvailabilityRepository availabilityRepository, FacultyRepository facultyRepository, AvailabilityMapper availabilityMapper) {
        this.availabilityRepository = availabilityRepository;
        this.facultyRepository = facultyRepository;
        this.availabilityMapper = availabilityMapper;
    }

    @Override
    @Transactional
    public FacultyAvailabilityResponse addAvailabilitySlot(String facultyId, String currentUserId, FacultyAvailabilityRequest request) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        if (request.getStartTime().isAfter(request.getEndTime()) || request.getStartTime().equals(request.getEndTime())) {
            throw new BadRequestException("Availability start time must be before end time");
        }

        FacultyAvailabilityEntity entity = FacultyAvailabilityEntity.builder()
                .tenantId(faculty.getTenantId())
                .facultyId(facultyId)
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .availabilityType(request.getAvailabilityType() != null ? request.getAvailabilityType() : AvailabilityType.AVAILABLE)
                .isRecurring(Boolean.TRUE.equals(request.getIsRecurring()))
                .specificDate(request.getSpecificDate())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return availabilityMapper.toDto(availabilityRepository.save(entity));
    }

    @Override
    @Transactional
    public FacultyAvailabilityResponse updateAvailabilitySlot(String id, String currentUserId, FacultyAvailabilityRequest request) {
        FacultyAvailabilityEntity entity = availabilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Availability slot not found with ID: " + id));

        if (request.getDayOfWeek() != null) entity.setDayOfWeek(request.getDayOfWeek());
        if (request.getStartTime() != null) entity.setStartTime(request.getStartTime());
        if (request.getEndTime() != null) entity.setEndTime(request.getEndTime());
        if (request.getAvailabilityType() != null) entity.setAvailabilityType(request.getAvailabilityType());
        if (request.getIsRecurring() != null) entity.setIsRecurring(request.getIsRecurring());
        if (request.getSpecificDate() != null) entity.setSpecificDate(request.getSpecificDate());

        if (entity.getStartTime().isAfter(entity.getEndTime()) || entity.getStartTime().equals(entity.getEndTime())) {
            throw new BadRequestException("Availability start time must be before end time");
        }

        entity.setUpdatedBy(currentUserId);
        return availabilityMapper.toDto(availabilityRepository.save(entity));
    }

    @Override
    @Transactional
    public void removeAvailabilitySlot(String id, String currentUserId) {
        if (!availabilityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Availability slot not found with ID: " + id);
        }
        availabilityRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyAvailabilityResponse> getAvailabilityForFaculty(String facultyId) {
        return availabilityMapper.toDtoList(availabilityRepository.findByFacultyId(facultyId));
    }

    @Override
    @Transactional
    public void clearAllAvailability(String facultyId, String currentUserId) {
        availabilityRepository.deleteByFacultyId(facultyId);
    }
}
