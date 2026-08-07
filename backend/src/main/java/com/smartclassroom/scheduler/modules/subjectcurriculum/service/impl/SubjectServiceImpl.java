package com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.programcourse.repository.ProgramRepository;
import com.smartclassroom.scheduler.modules.structure.entity.StructureStatus;
import com.smartclassroom.scheduler.modules.structure.repository.AcademicTermRepository;
import com.smartclassroom.scheduler.modules.structure.repository.SemesterRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.SubjectMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectSpecification;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.SubjectService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final SemesterRepository semesterRepository;
    private final AcademicTermRepository academicTermRepository;
    private final SubjectMapper subjectMapper;

    public SubjectServiceImpl(SubjectRepository subjectRepository, DepartmentRepository departmentRepository, ProgramRepository programRepository, SemesterRepository semesterRepository, AcademicTermRepository academicTermRepository, SubjectMapper subjectMapper) {
        this.subjectRepository = subjectRepository;
        this.departmentRepository = departmentRepository;
        this.programRepository = programRepository;
        this.semesterRepository = semesterRepository;
        this.academicTermRepository = academicTermRepository;
        this.subjectMapper = subjectMapper;
    }

    @Override
    @Transactional
    public SubjectResponse createSubject(String tenantId, String currentUserId, SubjectCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        if (request.getProgramId() != null && !programRepository.existsById(request.getProgramId())) {
            throw new ResourceNotFoundException("Program not found with ID: " + request.getProgramId());
        }

        if (request.getSemesterId() != null && !semesterRepository.existsById(request.getSemesterId())) {
            throw new ResourceNotFoundException("Semester not found with ID: " + request.getSemesterId());
        }

        if (request.getAcademicTermId() != null && !academicTermRepository.existsById(request.getAcademicTermId())) {
            throw new ResourceNotFoundException("Academic Term not found with ID: " + request.getAcademicTermId());
        }

        String cleanCode = request.getCode().trim().toUpperCase();
        if (subjectRepository.existsByTenantIdAndCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Subject code already exists: " + cleanCode);
        }

        int totalHours = (request.getLectureHoursPerWeek() != null ? request.getLectureHoursPerWeek() : 0) +
                         (request.getTutorialHoursPerWeek() != null ? request.getTutorialHoursPerWeek() : 0) +
                         (request.getPracticalHoursPerWeek() != null ? request.getPracticalHoursPerWeek() : 0);

        SubjectEntity entity = SubjectEntity.builder()
                .tenantId(tenantId)
                .departmentId(request.getDepartmentId())
                .programId(request.getProgramId())
                .semesterId(request.getSemesterId())
                .academicTermId(request.getAcademicTermId())
                .code(cleanCode)
                .name(request.getName().trim())
                .shortName(request.getShortName() != null ? request.getShortName().trim() : null)
                .description(request.getDescription())
                .credits(request.getCredits() != null ? request.getCredits() : 3)
                .lectureHoursPerWeek(request.getLectureHoursPerWeek() != null ? request.getLectureHoursPerWeek() : 3)
                .tutorialHoursPerWeek(request.getTutorialHoursPerWeek() != null ? request.getTutorialHoursPerWeek() : 0)
                .practicalHoursPerWeek(request.getPracticalHoursPerWeek() != null ? request.getPracticalHoursPerWeek() : 0)
                .totalWeeklyHours(totalHours)
                .subjectCategory(request.getSubjectCategory())
                .subjectType(request.getSubjectType())
                .difficultyLevel(request.getDifficultyLevel())
                .requiresLaboratory(Boolean.TRUE.equals(request.getRequiresLaboratory()))
                .equipmentTagsJson(request.getEquipmentTagsJson())
                .status(request.getStatus() != null ? request.getStatus() : StructureStatus.ACTIVE)
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return subjectMapper.toDto(subjectRepository.save(entity));
    }

    @Override
    @Transactional
    public SubjectResponse updateSubject(String id, String currentUserId, SubjectUpdateRequest request) {
        SubjectEntity entity = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted subject");
        }

        if (request.getName() != null) entity.setName(request.getName().trim());
        if (request.getShortName() != null) entity.setShortName(request.getShortName().trim());
        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getCredits() != null) entity.setCredits(request.getCredits());
        if (request.getLectureHoursPerWeek() != null) entity.setLectureHoursPerWeek(request.getLectureHoursPerWeek());
        if (request.getTutorialHoursPerWeek() != null) entity.setTutorialHoursPerWeek(request.getTutorialHoursPerWeek());
        if (request.getPracticalHoursPerWeek() != null) entity.setPracticalHoursPerWeek(request.getPracticalHoursPerWeek());
        if (request.getSubjectCategory() != null) entity.setSubjectCategory(request.getSubjectCategory());
        if (request.getSubjectType() != null) entity.setSubjectType(request.getSubjectType());
        if (request.getDifficultyLevel() != null) entity.setDifficultyLevel(request.getDifficultyLevel());
        if (request.getRequiresLaboratory() != null) entity.setRequiresLaboratory(request.getRequiresLaboratory());
        if (request.getEquipmentTagsJson() != null) entity.setEquipmentTagsJson(request.getEquipmentTagsJson());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        entity.setTotalWeeklyHours(entity.getLectureHoursPerWeek() + entity.getTutorialHoursPerWeek() + entity.getPracticalHoursPerWeek());
        entity.setUpdatedBy(currentUserId);

        return subjectMapper.toDto(subjectRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteSubject(String id, String currentUserId) {
        SubjectEntity entity = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setStatus(StructureStatus.INACTIVE);
        subjectRepository.save(entity);
    }

    @Override
    @Transactional
    public SubjectResponse restoreSubject(String id, String currentUserId) {
        SubjectEntity entity = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));

        entity.restore();
        entity.setStatus(StructureStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return subjectMapper.toDto(subjectRepository.save(entity));
    }

    @Override
    @Transactional
    public SubjectResponse activateSubject(String id, String currentUserId) {
        SubjectEntity entity = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));

        entity.setStatus(StructureStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return subjectMapper.toDto(subjectRepository.save(entity));
    }

    @Override
    @Transactional
    public SubjectResponse deactivateSubject(String id, String currentUserId) {
        SubjectEntity entity = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));

        entity.setStatus(StructureStatus.INACTIVE);
        entity.setUpdatedBy(currentUserId);
        return subjectMapper.toDto(subjectRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getSubjectById(String id) {
        SubjectEntity entity = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + id));
        return subjectMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getSubjectByCode(String tenantId, String code) {
        SubjectEntity entity = subjectRepository.findByTenantIdAndCodeAndIsDeletedFalse(tenantId, code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with code: " + code));
        return subjectMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponse> getAllSubjects(String tenantId) {
        return subjectMapper.toDtoList(subjectRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponse> getSubjectsByDepartment(String tenantId, String departmentId) {
        return subjectMapper.toDtoList(subjectRepository.findByTenantIdAndDepartmentIdAndIsDeletedFalse(tenantId, departmentId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SubjectResponse> searchSubjects(String tenantId, SubjectSearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "code"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<SubjectEntity> spec = SubjectSpecification.build(tenantId, request);

        Page<SubjectEntity> page = subjectRepository.findAll(spec, pageable);
        return page.map(subjectMapper::toDto);
    }
}
