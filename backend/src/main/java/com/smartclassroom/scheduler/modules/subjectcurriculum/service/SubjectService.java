package com.smartclassroom.scheduler.modules.subjectcurriculum.service;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SubjectService {

    SubjectResponse createSubject(String tenantId, String currentUserId, SubjectCreateRequest request);

    SubjectResponse updateSubject(String id, String currentUserId, SubjectUpdateRequest request);

    void softDeleteSubject(String id, String currentUserId);

    SubjectResponse restoreSubject(String id, String currentUserId);

    SubjectResponse activateSubject(String id, String currentUserId);

    SubjectResponse deactivateSubject(String id, String currentUserId);

    SubjectResponse getSubjectById(String id);

    SubjectResponse getSubjectByCode(String tenantId, String code);

    List<SubjectResponse> getAllSubjects(String tenantId);

    List<SubjectResponse> getSubjectsByDepartment(String tenantId, String departmentId);

    Page<SubjectResponse> searchSubjects(String tenantId, SubjectSearchRequest request);
}
