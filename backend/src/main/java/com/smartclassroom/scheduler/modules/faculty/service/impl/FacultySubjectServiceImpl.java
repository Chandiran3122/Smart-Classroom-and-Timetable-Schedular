package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultySubjectEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.TeachingPriority;
import com.smartclassroom.scheduler.modules.faculty.mapper.FacultySubjectMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultySubjectRepository;
import com.smartclassroom.scheduler.modules.faculty.service.FacultySubjectService;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FacultySubjectServiceImpl implements FacultySubjectService {

    private final FacultySubjectRepository facultySubjectRepository;
    private final FacultyRepository facultyRepository;
    private final SubjectRepository subjectRepository;
    private final FacultySubjectMapper facultySubjectMapper;

    public FacultySubjectServiceImpl(FacultySubjectRepository facultySubjectRepository, FacultyRepository facultyRepository, SubjectRepository subjectRepository, FacultySubjectMapper facultySubjectMapper) {
        this.facultySubjectRepository = facultySubjectRepository;
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.facultySubjectMapper = facultySubjectMapper;
    }

    @Override
    @Transactional
    public FacultySubjectResponse mapSubjectToFaculty(String facultyId, String currentUserId, FacultySubjectRequest request) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        if (!subjectRepository.existsById(request.getSubjectId())) {
            throw new ResourceNotFoundException("Subject not found with ID: " + request.getSubjectId());
        }

        if (facultySubjectRepository.existsByFacultyIdAndSubjectId(facultyId, request.getSubjectId())) {
            throw new BadRequestException("Faculty member is already mapped to this subject");
        }

        FacultySubjectEntity entity = FacultySubjectEntity.builder()
                .tenantId(faculty.getTenantId())
                .facultyId(facultyId)
                .subjectId(request.getSubjectId())
                .teachingPriority(request.getTeachingPriority() != null ? request.getTeachingPriority() : TeachingPriority.PRIMARY)
                .isQualified(Boolean.TRUE.equals(request.getIsQualified()))
                .minQualificationMet(Boolean.TRUE.equals(request.getMinQualificationMet()))
                .maxTeachingHoursPerWeek(request.getMaxTeachingHoursPerWeek() != null ? request.getMaxTeachingHoursPerWeek() : 16)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return facultySubjectMapper.toDto(facultySubjectRepository.save(entity));
    }

    @Override
    @Transactional
    public FacultySubjectResponse updateFacultySubjectMapping(String id, String currentUserId, FacultySubjectRequest request) {
        FacultySubjectEntity entity = facultySubjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty-Subject mapping not found with ID: " + id));

        if (request.getTeachingPriority() != null) entity.setTeachingPriority(request.getTeachingPriority());
        if (request.getIsQualified() != null) entity.setIsQualified(request.getIsQualified());
        if (request.getMinQualificationMet() != null) entity.setMinQualificationMet(request.getMinQualificationMet());
        if (request.getMaxTeachingHoursPerWeek() != null) entity.setMaxTeachingHoursPerWeek(request.getMaxTeachingHoursPerWeek());

        entity.setUpdatedBy(currentUserId);
        return facultySubjectMapper.toDto(facultySubjectRepository.save(entity));
    }

    @Override
    @Transactional
    public void removeSubjectFromFaculty(String facultyId, String subjectId, String currentUserId) {
        if (!facultySubjectRepository.existsByFacultyIdAndSubjectId(facultyId, subjectId)) {
            throw new ResourceNotFoundException("Faculty-Subject mapping not found");
        }
        facultySubjectRepository.deleteByFacultyIdAndSubjectId(facultyId, subjectId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultySubjectResponse> getSubjectsForFaculty(String facultyId) {
        return facultySubjectMapper.toDtoList(facultySubjectRepository.findByFacultyId(facultyId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultySubjectResponse> getFacultyForSubject(String subjectId) {
        return facultySubjectMapper.toDtoList(facultySubjectRepository.findBySubjectId(subjectId));
    }
}
