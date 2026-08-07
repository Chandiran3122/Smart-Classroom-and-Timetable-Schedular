package com.smartclassroom.scheduler.modules.structure.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.structure.dto.*;
import com.smartclassroom.scheduler.modules.structure.entity.AcademicTermEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.entity.TermType;
import com.smartclassroom.scheduler.modules.structure.mapper.AcademicTermMapper;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermSpecification;
import com.smartclassroom.scheduler.modules.structure.service.AcademicTermService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AcademicTermServiceImpl implements AcademicTermService {

    private final AcademicTermRepository academicTermRepository;
    private final AcademicYearRepository academicYearRepository;
    private final AcademicTermMapper academicTermMapper;

    public AcademicTermServiceImpl(AcademicTermRepository academicTermRepository, AcademicYearRepository academicYearRepository, AcademicTermMapper academicTermMapper) {
        this.academicTermRepository = academicTermRepository;
        this.academicYearRepository = academicYearRepository;
        this.academicTermMapper = academicTermMapper;
    }

    @Override
    @Transactional
    public AcademicTermResponse createAcademicTerm(String tenantId, String currentUserId, AcademicTermCreateRequest request) {
        if (!academicYearRepository.existsById(request.getAcademicYearId())) {
            throw new ResourceNotFoundException("Academic Year not found with ID: " + request.getAcademicYearId());
        }

        if (request.getStartDate().isAfter(request.getEndDate()) || request.getStartDate().isEqual(request.getEndDate())) {
            throw new BadRequestException("Term start date must be strictly before end date");
        }

        String cleanCode = request.getCode().trim().toUpperCase();
        if (academicTermRepository.existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Academic term code already exists: " + cleanCode);
        }

        if (Boolean.TRUE.equals(request.getIsCurrent())) {
            List<AcademicTermEntity> existing = academicTermRepository.findByTenantIdAndIsDeletedFalse(tenantId);
            existing.forEach(t -> {
                t.setIsCurrent(false);
                academicTermRepository.save(t);
            });
        }

        AcademicTermEntity entity = AcademicTermEntity.builder()
                .tenantId(tenantId)
                .academicYearId(request.getAcademicYearId())
                .code(cleanCode)
                .name(request.getName().trim())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .termType(request.getTermType() != null ? request.getTermType() : TermType.ODD)
                .isCurrent(Boolean.TRUE.equals(request.getIsCurrent()))
                .status(request.getStatus() != null ? request.getStatus() : StructureStatus.ACTIVE)
                .description(request.getDescription())
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return academicTermMapper.toDto(academicTermRepository.save(entity));
    }

    @Override
    @Transactional
    public AcademicTermResponse updateAcademicTerm(String id, String currentUserId, AcademicTermUpdateRequest request) {
        AcademicTermEntity entity = academicTermRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Academic Term not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted academic term");
        }

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getStartDate() != null) entity.setStartDate(request.getStartDate());
        if (request.getEndDate() != null) entity.setEndDate(request.getEndDate());
        if (request.getTermType() != null) entity.setTermType(request.getTermType());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());

        if (entity.getStartDate().isAfter(entity.getEndDate())) {
            throw new BadRequestException("Start date must be before end date");
        }

        if (Boolean.TRUE.equals(request.getIsCurrent())) {
            List<AcademicTermEntity> existing = academicTermRepository.findByTenantIdAndIsDeletedFalse(entity.getTenantId());
            existing.forEach(t -> {
                t.setIsCurrent(false);
                academicTermRepository.save(t);
            });
            entity.setIsCurrent(true);
        }

        entity.setUpdatedBy(currentUserId);
        return academicTermMapper.toDto(academicTermRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteAcademicTerm(String id, String currentUserId) {
        AcademicTermEntity entity = academicTermRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Academic Term not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setStatus(StructureStatus.INACTIVE);
        academicTermRepository.save(entity);
    }

    @Override
    @Transactional
    public AcademicTermResponse restoreAcademicTerm(String id, String currentUserId) {
        AcademicTermEntity entity = academicTermRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Academic Term not found with ID: " + id));

        entity.restore();
        entity.setStatus(StructureStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return academicTermMapper.toDto(academicTermRepository.save(entity));
    }

    @Override
    @Transactional
    public AcademicTermResponse setCurrentAcademicTerm(String tenantId, String id, String currentUserId) {
        List<AcademicTermEntity> existing = academicTermRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        AcademicTermEntity target = existing.stream().filter(t -> id.equals(t.getId())).findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Academic Term not found with ID: " + id));

        existing.forEach(t -> {
            t.setIsCurrent(false);
            academicTermRepository.save(t);
        });

        target.setIsCurrent(true);
        target.setStatus(StructureStatus.ACTIVE);
        target.setUpdatedBy(currentUserId);
        return academicTermMapper.toDto(academicTermRepository.save(target));
    }

    @Override
    @Transactional(readOnly = true)
    public AcademicTermResponse getAcademicTermById(String id) {
        AcademicTermEntity entity = academicTermRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Academic Term not found with ID: " + id));
        return academicTermMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AcademicTermResponse getCurrentAcademicTerm(String tenantId) {
        AcademicTermEntity entity = academicTermRepository.findByTenantIdAndIsCurrentTrueAndIsDeletedFalse(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("No active current term configured for institution"));
        return academicTermMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AcademicTermResponse> getAllAcademicTerms(String tenantId) {
        return academicTermMapper.toDtoList(academicTermRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AcademicTermResponse> searchAcademicTerms(String tenantId, AcademicTermSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "startDate"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<AcademicTermEntity> spec = AcademicTermSpecification.build(tenantId, request);

        Page<AcademicTermEntity> page = academicTermRepository.findAll(spec, pageable);
        return page.map(academicTermMapper::toDto);
    }
}
