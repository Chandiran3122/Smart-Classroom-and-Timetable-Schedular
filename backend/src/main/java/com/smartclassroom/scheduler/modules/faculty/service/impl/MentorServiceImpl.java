package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipResponse;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyMentorshipEntity;
import com.smartclassroom.scheduler.modules.faculty.mapper.MentorshipMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyMentorshipRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.service.MentorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MentorServiceImpl implements MentorService {

    private final FacultyMentorshipRepository mentorshipRepository;
    private final FacultyRepository facultyRepository;
    private final MentorshipMapper mentorshipMapper;

    public MentorServiceImpl(FacultyMentorshipRepository mentorshipRepository, FacultyRepository facultyRepository, MentorshipMapper mentorshipMapper) {
        this.mentorshipRepository = mentorshipRepository;
        this.facultyRepository = facultyRepository;
        this.mentorshipMapper = mentorshipMapper;
    }

    @Override
    @Transactional
    public FacultyMentorshipResponse assignMentorship(String facultyId, String currentUserId, FacultyMentorshipRequest request) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        FacultyMentorshipEntity entity = FacultyMentorshipEntity.builder()
                .tenantId(faculty.getTenantId())
                .facultyId(facultyId)
                .batchId(request.getBatchId())
                .sectionId(request.getSectionId())
                .maxMentees(request.getMaxMentees() != null ? request.getMaxMentees() : 30)
                .currentMentees(0)
                .status(request.getStatus() != null ? request.getStatus() : "ACTIVE")
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return mentorshipMapper.toDto(mentorshipRepository.save(entity));
    }

    @Override
    @Transactional
    public FacultyMentorshipResponse updateMentorship(String id, String currentUserId, FacultyMentorshipRequest request) {
        FacultyMentorshipEntity entity = mentorshipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mentorship assignment not found with ID: " + id));

        if (request.getBatchId() != null) entity.setBatchId(request.getBatchId());
        if (request.getSectionId() != null) entity.setSectionId(request.getSectionId());
        if (request.getMaxMentees() != null) entity.setMaxMentees(request.getMaxMentees());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        entity.setUpdatedBy(currentUserId);
        return mentorshipMapper.toDto(mentorshipRepository.save(entity));
    }

    @Override
    @Transactional
    public void removeMentorship(String id, String currentUserId) {
        if (!mentorshipRepository.existsById(id)) {
            throw new ResourceNotFoundException("Mentorship assignment not found with ID: " + id);
        }
        mentorshipRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyMentorshipResponse> getMentorshipsByFaculty(String facultyId) {
        return mentorshipMapper.toDtoList(mentorshipRepository.findByFacultyId(facultyId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyMentorshipResponse> getMentorsForBatch(String batchId) {
        return mentorshipMapper.toDtoList(mentorshipRepository.findByBatchId(batchId));
    }
}
