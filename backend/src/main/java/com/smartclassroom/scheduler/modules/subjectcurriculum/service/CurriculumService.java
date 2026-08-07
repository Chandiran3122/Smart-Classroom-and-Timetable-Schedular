package com.smartclassroom.scheduler.modules.subjectcurriculum.service;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CurriculumService {

    CurriculumResponse createCurriculum(String tenantId, String currentUserId, CurriculumCreateRequest request);

    CurriculumResponse updateCurriculum(String id, String currentUserId, CurriculumUpdateRequest request);

    void softDeleteCurriculum(String id, String currentUserId);

    CurriculumResponse restoreCurriculum(String id, String currentUserId);

    CurriculumResponse addSubjectToCurriculum(String curriculumId, String currentUserId, CurriculumSubjectRequest request);

    CurriculumResponse removeSubjectFromCurriculum(String curriculumId, String subjectId, String currentUserId);

    CurriculumResponse getCurriculumById(String id);

    CurriculumResponse getCurriculumByCode(String tenantId, String code);

    List<CurriculumResponse> getAllCurriculums(String tenantId);

    List<CurriculumResponse> getCurriculumsByProgram(String tenantId, String programId);

    Page<CurriculumResponse> searchCurriculums(String tenantId, CurriculumSearchRequest request);
}
