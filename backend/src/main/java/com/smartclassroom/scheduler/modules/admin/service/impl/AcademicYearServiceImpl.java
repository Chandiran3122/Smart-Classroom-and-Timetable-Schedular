package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearResponse;
import com.smartclassroom.scheduler.modules.admin.dto.AcademicYearUpdateRequest;
import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearEntity;
import com.smartclassroom.scheduler.modules.admin.entity.AcademicYearStatus;
import com.smartclassroom.scheduler.modules.admin.mapper.AcademicYearMapper;
import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.admin.service.AcademicYearService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AcademicYearServiceImpl implements AcademicYearService {

    private final AcademicYearRepository academicYearRepository;
    private final AcademicYearMapper academicYearMapper;

    public AcademicYearServiceImpl(AcademicYearRepository academicYearRepository, AcademicYearMapper academicYearMapper) {
        this.academicYearRepository = academicYearRepository;
        this.academicYearMapper = academicYearMapper;
    }

    @Override
    @Transactional
    public AcademicYearResponse createAcademicYear(String tenantId, AcademicYearCreateRequest request) {
        if (request.getStartDate().isAfter(request.getEndDate()) || request.getStartDate().isEqual(request.getEndDate())) {
            throw new BadRequestException("Start date must be strictly before end date");
        }

        if (academicYearRepository.existsByTenantIdAndCode(tenantId, request.getCode())) {
            throw new BadRequestException("Academic year code already exists: " + request.getCode());
        }

        List<AcademicYearEntity> existing = academicYearRepository.findByTenantId(tenantId);
        for (AcademicYearEntity ay : existing) {
            boolean overlap = !(request.getEndDate().isBefore(ay.getStartDate()) || request.getStartDate().isAfter(ay.getEndDate()));
            if (overlap) {
                throw new BadRequestException("Academic year dates overlap with existing term: " + ay.getName());
            }
        }

        if (Boolean.TRUE.equals(request.getIsCurrent())) {
            existing.forEach(ay -> {
                ay.setIsCurrent(false);
                academicYearRepository.save(ay);
            });
        }

        AcademicYearEntity entity = AcademicYearEntity.builder()
                .tenantId(tenantId)
                .name(request.getName())
                .code(request.getCode())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isCurrent(Boolean.TRUE.equals(request.getIsCurrent()))
                .status(request.getStatus() != null ? request.getStatus() : AcademicYearStatus.PLANNED)
                .build();

        return academicYearMapper.toDto(academicYearRepository.save(entity));
    }

    @Override
    @Transactional
    public AcademicYearResponse updateAcademicYear(String id, AcademicYearUpdateRequest request) {
        AcademicYearEntity entity = academicYearRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Academic year not found with ID: " + id));

        if (request.getName() != null) entity.setName(request.getName());
        if (request.getStartDate() != null) entity.setStartDate(request.getStartDate());
        if (request.getEndDate() != null) entity.setEndDate(request.getEndDate());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        if (entity.getStartDate().isAfter(entity.getEndDate())) {
            throw new BadRequestException("Start date must be before end date");
        }

        if (Boolean.TRUE.equals(request.getIsCurrent())) {
            List<AcademicYearEntity> existing = academicYearRepository.findByTenantId(entity.getTenantId());
            existing.forEach(ay -> {
                ay.setIsCurrent(false);
                academicYearRepository.save(ay);
            });
            entity.setIsCurrent(true);
            entity.setStatus(AcademicYearStatus.ACTIVE);
        }

        return academicYearMapper.toDto(academicYearRepository.save(entity));
    }

    @Override
    @Transactional
    public AcademicYearResponse setCurrentAcademicYear(String tenantId, String id) {
        List<AcademicYearEntity> existing = academicYearRepository.findByTenantId(tenantId);
        AcademicYearEntity target = existing.stream().filter(ay -> id.equals(ay.getId())).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Academic year not found with ID: " + id));

        existing.forEach(ay -> {
            ay.setIsCurrent(false);
            academicYearRepository.save(ay);
        });

        target.setIsCurrent(true);
        target.setStatus(AcademicYearStatus.ACTIVE);
        return academicYearMapper.toDto(academicYearRepository.save(target));
    }

    @Override
    @Transactional(readOnly = true)
    public AcademicYearResponse getAcademicYearById(String id) {
        AcademicYearEntity entity = academicYearRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Academic year not found with ID: " + id));
        return academicYearMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AcademicYearResponse> getAllAcademicYears(String tenantId) {
        return academicYearMapper.toDtoList(academicYearRepository.findByTenantId(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public AcademicYearResponse getCurrentAcademicYear(String tenantId) {
        AcademicYearEntity entity = academicYearRepository.findByTenantIdAndIsCurrentTrue(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("No active academic year configured for institution"));
        return academicYearMapper.toDto(entity);
    }

    @Override
    @Transactional
    public void deleteAcademicYear(String id) {
        academicYearRepository.deleteById(id);
    }
}
