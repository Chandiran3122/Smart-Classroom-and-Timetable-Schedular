package com.smartclassroom.scheduler.modules.infrastructure.service;

import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomCompatibilityModel;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementRequest;
import com.smartclassroom.scheduler.modules.infrastructure.dto.SubjectRoomRequirementResponse;

public interface SubjectRoomRequirementService {

    SubjectRoomRequirementResponse createOrUpdateRequirement(String tenantId, String currentUserId, SubjectRoomRequirementRequest request);

    SubjectRoomRequirementResponse getRequirementBySubject(String tenantId, String subjectId);

    SubjectRoomCompatibilityModel getSubjectRoomCompatibilityModel(String tenantId, String subjectId);
}
