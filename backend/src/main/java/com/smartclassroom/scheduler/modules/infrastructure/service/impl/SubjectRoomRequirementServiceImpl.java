package com.smartclassroom.scheduler.modules.infrastructure.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomCompatibilityModel;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementResponse;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomEntity;
import com.smartclassroom.scheduler.modules.infrastructure.entity.RoomType;
import com.smartclassroom.scheduler.modules.infrastructure.entity.SubjectRoomRequirementEntity;
import com.smartclassroom.scheduler.modules.infrastructure.mapper.SubjectRoomRequirementMapper;
import com.smartclassroom.scheduler.modules.infrastructure.repository.RoomRepository;
import com.smartclassroom.scheduler.modules.infrastructure.repository.SubjectRoomRequirementRepository;
import com.smartclassroom.scheduler.modules.infrastructure.service.SubjectRoomRequirementService;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SubjectRoomRequirementServiceImpl implements SubjectRoomRequirementService {

    private final SubjectRoomRequirementRepository requirementRepository;
    private final SubjectRepository subjectRepository;
    private final RoomRepository roomRepository;
    private final SubjectRoomRequirementMapper requirementMapper;

    public SubjectRoomRequirementServiceImpl(SubjectRoomRequirementRepository requirementRepository, SubjectRepository subjectRepository, RoomRepository roomRepository, SubjectRoomRequirementMapper requirementMapper) {
        this.requirementRepository = requirementRepository;
        this.subjectRepository = subjectRepository;
        this.roomRepository = roomRepository;
        this.requirementMapper = requirementMapper;
    }

    @Override
    @Transactional
    public SubjectRoomRequirementResponse createOrUpdateRequirement(String tenantId, String currentUserId, SubjectRoomRequirementRequest request) {
        SubjectEntity subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + request.getSubjectId()));

        Optional<SubjectRoomRequirementEntity> existingOpt = requirementRepository.findByTenantIdAndSubjectId(tenantId, request.getSubjectId());
        SubjectRoomRequirementEntity entity;

        if (existingOpt.isPresent()) {
            entity = existingOpt.get();
            entity.setRequiredRoomType(request.getRequiredRoomType());
            entity.setRequiresLaboratory(request.getRequiresLaboratory() != null ? request.getRequiresLaboratory() : false);
            entity.setRequiredEquipmentCategory(request.getRequiredEquipmentCategory());
            entity.setMinSeatingCapacity(request.getMinSeatingCapacity() != null ? request.getMinSeatingCapacity() : 30);
            entity.setUpdatedBy(currentUserId);
        } else {
            entity = SubjectRoomRequirementEntity.builder()
                    .tenantId(tenantId)
                    .subjectId(request.getSubjectId())
                    .requiredRoomType(request.getRequiredRoomType())
                    .requiresLaboratory(request.getRequiresLaboratory() != null ? request.getRequiresLaboratory() : false)
                    .requiredEquipmentCategory(request.getRequiredEquipmentCategory())
                    .minSeatingCapacity(request.getMinSeatingCapacity() != null ? request.getMinSeatingCapacity() : 30)
                    .createdBy(currentUserId)
                    .updatedBy(currentUserId)
                    .build();
        }

        return requirementMapper.toDto(requirementRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectRoomRequirementResponse getRequirementBySubject(String tenantId, String subjectId) {
        SubjectRoomRequirementEntity entity = requirementRepository.findByTenantIdAndSubjectId(tenantId, subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Room requirement not found for subject ID: " + subjectId));
        return requirementMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectRoomCompatibilityModel getSubjectRoomCompatibilityModel(String tenantId, String subjectId) {
        SubjectEntity subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + subjectId));

        Optional<SubjectRoomRequirementEntity> reqOpt = requirementRepository.findByTenantIdAndSubjectId(tenantId, subjectId);
        RoomType reqType = reqOpt.map(SubjectRoomRequirementEntity::getRequiredRoomType).orElse(RoomType.CLASSROOM);
        int minCap = reqOpt.map(SubjectRoomRequirementEntity::getMinSeatingCapacity).orElse(30);

        List<RoomEntity> rooms = roomRepository.findByTenantIdAndRoomTypeAndIsDeletedFalse(tenantId, reqType);
        List<String> compatibleIds = rooms.stream()
                .filter(r -> r.getCapacity() >= minCap)
                .map(RoomEntity::getId)
                .collect(Collectors.toList());

        return SubjectRoomCompatibilityModel.builder()
                .subjectId(subjectId)
                .subjectCode(subject.getCode())
                .requiredRoomType(reqType)
                .compatibleRoomIds(compatibleIds)
                .build();
    }
}
