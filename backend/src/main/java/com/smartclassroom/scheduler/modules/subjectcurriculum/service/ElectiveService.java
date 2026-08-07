package com.smartclassroom.scheduler.modules.subjectcurriculum.service;

import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupRequest;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupResponse;
import com.smartclassroom.scheduler.modules.subjectcurriculum.dto.ElectiveGroupSearchRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ElectiveService {

    ElectiveGroupResponse createElectiveGroup(String tenantId, String currentUserId, ElectiveGroupRequest request);

    ElectiveGroupResponse updateElectiveGroup(String id, String currentUserId, ElectiveGroupRequest request);

    void softDeleteElectiveGroup(String id, String currentUserId);

    ElectiveGroupResponse restoreElectiveGroup(String id, String currentUserId);

    ElectiveGroupResponse getElectiveGroupById(String id);

    ElectiveGroupResponse getElectiveGroupByCode(String tenantId, String code);

    List<ElectiveGroupResponse> getAllElectiveGroups(String tenantId);

    List<ElectiveGroupResponse> getElectiveGroupsByCurriculum(String curriculumId);

    Page<ElectiveGroupResponse> searchElectiveGroups(String tenantId, ElectiveGroupSearchRequest request);
}
