package com.smartclassroom.scheduler.modules.subjectcurriculum.service;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteCreateRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.PrerequisiteResponse;

import java.util.List;

public interface PrerequisiteService {

    PrerequisiteResponse addPrerequisite(String tenantId, String currentUserId, PrerequisiteCreateRequest request);

    void removePrerequisite(String subjectId, String prerequisiteSubjectId, String currentUserId);

    List<PrerequisiteResponse> getPrerequisitesForSubject(String subjectId);

    List<PrerequisiteResponse> getDependentsForSubject(String subjectId);

    List<PrerequisiteResponse> getAllPrerequisites(String tenantId);
}
