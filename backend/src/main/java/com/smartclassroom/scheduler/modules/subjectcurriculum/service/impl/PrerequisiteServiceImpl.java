package com.smartclassroom.scheduler.modules.subjectcurriculum.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteCreateRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.entity.SubjectPrerequisiteEntity;
import com.smartclassroom.scheduler.modules.subjectcurriculum.mapper.PrerequisiteMapper;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectPrerequisiteRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.repository.SubjectRepository;
import com.smartclassroom.scheduler.modules.subjectcurriculum.service.PrerequisiteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class PrerequisiteServiceImpl implements PrerequisiteService {

    private final SubjectPrerequisiteRepository prerequisiteRepository;
    private final SubjectRepository subjectRepository;
    private final PrerequisiteMapper prerequisiteMapper;

    public PrerequisiteServiceImpl(SubjectPrerequisiteRepository prerequisiteRepository, SubjectRepository subjectRepository, PrerequisiteMapper prerequisiteMapper) {
        this.prerequisiteRepository = prerequisiteRepository;
        this.subjectRepository = subjectRepository;
        this.prerequisiteMapper = prerequisiteMapper;
    }

    /**
     * DFS Cycle Detection Algorithm to ensure DAG property.
     * Checks if adding edge (subjectId -> prereqId) creates a cycle.
     */
    private boolean createsCycle(String startNode, String targetNode, String tenantId) {
        if (startNode.equals(targetNode)) return true;

        List<SubjectPrerequisiteEntity> allRules = prerequisiteRepository.findByTenantId(tenantId);
        Map<String, List<String>> adjList = new HashMap<>();

        for (SubjectPrerequisiteEntity rule : allRules) {
            adjList.computeIfAbsent(rule.getSubjectId(), k -> new ArrayList<>()).add(rule.getPrerequisiteSubjectId());
        }

        // Add hypothetical new dependency edge
        adjList.computeIfAbsent(startNode, k -> new ArrayList<>()).add(targetNode);

        Set<String> visited = new HashSet<>();
        Set<String> recursionStack = new HashSet<>();

        for (String node : adjList.keySet()) {
            if (dfsCheckCycle(node, adjList, visited, recursionStack)) {
                return true;
            }
        }
        return false;
    }

    private boolean dfsCheckCycle(String curr, Map<String, List<String>> adjList, Set<String> visited, Set<String> recursionStack) {
        if (recursionStack.contains(curr)) return true;
        if (visited.contains(curr)) return false;

        visited.add(curr);
        recursionStack.add(curr);

        List<String> neighbors = adjList.getOrDefault(curr, Collections.emptyList());
        for (String neighbor : neighbors) {
            if (dfsCheckCycle(neighbor, adjList, visited, recursionStack)) {
                return true;
            }
        }

        recursionStack.remove(curr);
        return false;
    }

    @Override
    @Transactional
    public PrerequisiteResponse addPrerequisite(String tenantId, String currentUserId, PrerequisiteCreateRequest request) {
        if (request.getSubjectId().equals(request.getPrerequisiteSubjectId())) {
            throw new BadRequestException("A subject cannot be a prerequisite of itself");
        }

        SubjectEntity target = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Target subject not found with ID: " + request.getSubjectId()));

        SubjectEntity prereq = subjectRepository.findById(request.getPrerequisiteSubjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Prerequisite subject not found with ID: " + request.getPrerequisiteSubjectId()));

        if (prerequisiteRepository.existsBySubjectIdAndPrerequisiteSubjectId(request.getSubjectId(), request.getPrerequisiteSubjectId())) {
            throw new BadRequestException("Prerequisite mapping already exists between " + target.getCode() + " and " + prereq.getCode());
        }

        if (createsCycle(request.getSubjectId(), request.getPrerequisiteSubjectId(), tenantId)) {
            throw new BadRequestException("Circular prerequisite dependency detected! (" + target.getCode() + " -> " + prereq.getCode() + ")");
        }

        SubjectPrerequisiteEntity entity = SubjectPrerequisiteEntity.builder()
                .tenantId(tenantId)
                .subjectId(request.getSubjectId())
                .prerequisiteSubjectId(request.getPrerequisiteSubjectId())
                .prerequisiteType(request.getPrerequisiteType())
                .minimumGrade(request.getMinimumGrade() != null ? request.getMinimumGrade() : "D")
                .isMandatory(Boolean.TRUE.equals(request.getIsMandatory()))
                .description(request.getDescription())
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        return prerequisiteMapper.toDto(prerequisiteRepository.save(entity));
    }

    @Override
    @Transactional
    public void removePrerequisite(String subjectId, String prerequisiteSubjectId, String currentUserId) {
        if (!prerequisiteRepository.existsBySubjectIdAndPrerequisiteSubjectId(subjectId, prerequisiteSubjectId)) {
            throw new ResourceNotFoundException("Prerequisite mapping not found between subjects");
        }
        prerequisiteRepository.deleteBySubjectIdAndPrerequisiteSubjectId(subjectId, prerequisiteSubjectId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrerequisiteResponse> getPrerequisitesForSubject(String subjectId) {
        return prerequisiteMapper.toDtoList(prerequisiteRepository.findBySubjectId(subjectId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrerequisiteResponse> getDependentsForSubject(String subjectId) {
        return prerequisiteMapper.toDtoList(prerequisiteRepository.findByPrerequisiteSubjectId(subjectId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrerequisiteResponse> getAllPrerequisites(String tenantId) {
        return prerequisiteMapper.toDtoList(prerequisiteRepository.findByTenantId(tenantId));
    }
}
