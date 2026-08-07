package com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.structure.entity.SemesterEntity;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.ElectiveMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.SubjectMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.ElectiveService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ElectiveServiceImpl implements ElectiveService {

    private final ElectiveGroupRepository electiveGroupRepository;
    private final CurriculumRepository curriculumRepository;
    private final SemesterRepository semesterRepository;
    private final SubjectRepository subjectRepository;
    private final ElectiveMapper electiveMapper;
    private final SubjectMapper subjectMapper;
    private final JdbcTemplate jdbcTemplate;

    public ElectiveServiceImpl(ElectiveGroupRepository electiveGroupRepository, CurriculumRepository curriculumRepository, SemesterRepository semesterRepository, SubjectRepository subjectRepository, ElectiveMapper electiveMapper, SubjectMapper subjectMapper, JdbcTemplate jdbcTemplate) {
        this.electiveGroupRepository = electiveGroupRepository;
        this.curriculumRepository = curriculumRepository;
        this.semesterRepository = semesterRepository;
        this.subjectRepository = subjectRepository;
        this.electiveMapper = electiveMapper;
        this.subjectMapper = subjectMapper;
        this.jdbcTemplate = jdbcTemplate;
    }

    private List<SubjectSummary> getSubjectsForGroup(String groupId) {
        try {
            List<String> subjectIds = jdbcTemplate.query(
                    "SELECT subject_id FROM elective_group_subjects WHERE elective_group_id = ?",
                    (rs, rowNum) -> rs.getString("subject_id"),
                    groupId
            );
            List<SubjectEntity> entities = subjectRepository.findAllById(subjectIds);
            return subjectMapper.toSummaryList(entities);
        } catch (Exception e) {
            return List.of();
        }
    }

    private void saveGroupSubjects(String groupId, List<String> subjectIds) {
        try {
            jdbcTemplate.update("DELETE FROM elective_group_subjects WHERE elective_group_id = ?", groupId);
            if (subjectIds != null && !subjectIds.isEmpty()) {
                for (String subjId : subjectIds) {
                    if (subjectRepository.existsById(subjId)) {
                        jdbcTemplate.update(
                                "INSERT INTO elective_group_subjects (id, elective_group_id, subject_id) VALUES (?, ?, ?)",
                                UUID.randomUUID().toString(), groupId, subjId
                        );
                    }
                }
            }
        } catch (Exception e) {
            // Logged or handled
        }
    }

    @Override
    @Transactional
    public ElectiveGroupResponse createElectiveGroup(String tenantId, String currentUserId, ElectiveGroupRequest request) {
        if (!curriculumRepository.existsById(request.getCurriculumId())) {
            throw new ResourceNotFoundException("Curriculum not found with ID: " + request.getCurriculumId());
        }

        if (!semesterRepository.existsById(request.getSemesterId())) {
            throw new ResourceNotFoundException("Semester not found with ID: " + request.getSemesterId());
        }

        if (request.getMinimumSelection() > request.getMaximumSelection()) {
            throw new BadRequestException("Minimum selection (" + request.getMinimumSelection() + ") cannot exceed maximum selection (" + request.getMaximumSelection() + ")");
        }

        String cleanCode = request.getCode().trim().toUpperCase();
        if (electiveGroupRepository.existsByTenantIdAndCurriculumIdAndCodeAndIsDeletedFalse(tenantId, request.getCurriculumId(), cleanCode)) {
            throw new BadRequestException("Elective group code already exists for this curriculum: " + cleanCode);
        }

        ElectiveGroupEntity entity = ElectiveGroupEntity.builder()
                .tenantId(tenantId)
                .curriculumId(request.getCurriculumId())
                .semesterId(request.getSemesterId())
                .code(cleanCode)
                .name(request.getName().trim())
                .electiveType(request.getElectiveType())
                .minimumSelection(request.getMinimumSelection())
                .maximumSelection(request.getMaximumSelection())
                .totalCredits(request.getTotalCredits() != null ? request.getTotalCredits() : 3)
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : StructureStatus.ACTIVE)
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        ElectiveGroupEntity saved = electiveGroupRepository.save(entity);
        saveGroupSubjects(saved.getId(), request.getSubjectIds());

        return electiveMapper.toDto(saved, getSubjectsForGroup(saved.getId()));
    }

    @Override
    @Transactional
    public ElectiveGroupResponse updateElectiveGroup(String id, String currentUserId, ElectiveGroupRequest request) {
        ElectiveGroupEntity entity = electiveGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Elective group not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted elective group");
        }

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getElectiveType() != null) entity.setElectiveType(request.getElectiveType());
        if (request.getMinimumSelection() != null) entity.setMinimumSelection(request.getMinimumSelection());
        if (request.getMaximumSelection() != null) entity.setMaximumSelection(request.getMaximumSelection());
        if (request.getTotalCredits() != null) entity.setTotalCredits(request.getTotalCredits());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        if (entity.getMinimumSelection() > entity.getMaximumSelection()) {
            throw new BadRequestException("Minimum selection cannot exceed maximum selection");
        }

        entity.setUpdatedBy(currentUserId);
        ElectiveGroupEntity saved = electiveGroupRepository.save(entity);
        if (request.getSubjectIds() != null) {
            saveGroupSubjects(saved.getId(), request.getSubjectIds());
        }

        return electiveMapper.toDto(saved, getSubjectsForGroup(saved.getId()));
    }

    @Override
    @Transactional
    public void softDeleteElectiveGroup(String id, String currentUserId) {
        ElectiveGroupEntity entity = electiveGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Elective group not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setStatus(StructureStatus.INACTIVE);
        electiveGroupRepository.save(entity);
    }

    @Override
    @Transactional
    public ElectiveGroupResponse restoreElectiveGroup(String id, String currentUserId) {
        ElectiveGroupEntity entity = electiveGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Elective group not found with ID: " + id));

        entity.restore();
        entity.setStatus(StructureStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        ElectiveGroupEntity saved = electiveGroupRepository.save(entity);
        return electiveMapper.toDto(saved, getSubjectsForGroup(saved.getId()));
    }

    @Override
    @Transactional(readOnly = true)
    public ElectiveGroupResponse getElectiveGroupById(String id) {
        ElectiveGroupEntity entity = electiveGroupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Elective group not found with ID: " + id));
        return electiveMapper.toDto(entity, getSubjectsForGroup(id));
    }

    @Override
    @Transactional(readOnly = true)
    public ElectiveGroupResponse getElectiveGroupByCode(String tenantId, String code) {
        ElectiveGroupEntity entity = electiveGroupRepository.findByTenantIdAndCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Elective group not found with code: " + code));
        return electiveMapper.toDto(entity, getSubjectsForGroup(entity.getId()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ElectiveGroupResponse> getAllElectiveGroups(String tenantId) {
        List<ElectiveGroupEntity> entities = electiveGroupRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<ElectiveGroupResponse> result = new ArrayList<>();
        for (ElectiveGroupEntity entity : entities) {
            result.add(electiveMapper.toDto(entity, getSubjectsForGroup(entity.getId())));
        }
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ElectiveGroupResponse> getElectiveGroupsByCurriculum(String curriculumId) {
        List<ElectiveGroupEntity> entities = electiveGroupRepository.findByCurriculumIdAndIsDeletedFalse(curriculumId);
        List<ElectiveGroupResponse> result = new ArrayList<>();
        for (ElectiveGroupEntity entity : entities) {
            result.add(electiveMapper.toDto(entity, getSubjectsForGroup(entity.getId())));
        }
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ElectiveGroupResponse> searchElectiveGroups(String tenantId, ElectiveGroupSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "code"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<ElectiveGroupEntity> spec = ElectiveGroupSpecification.build(tenantId, request);

        Page<ElectiveGroupEntity> page = electiveGroupRepository.findAll(spec, pageable);
        return page.map(entity -> electiveMapper.toDto(entity, getSubjectsForGroup(entity.getId())));
    }
}
