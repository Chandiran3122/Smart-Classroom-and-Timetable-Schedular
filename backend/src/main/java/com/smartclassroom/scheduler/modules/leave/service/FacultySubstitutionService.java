package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationRequestDto;
import com.smartclassroom.scheduler.modules.leave.dto.DynamicRegenerationResponseDto;
import com.smartclassroom.scheduler.modules.leave.dto.SubstitutionAssignmentDto;

import java.util.List;

public interface FacultySubstitutionService {

    SubstitutionAssignmentDto assignSubstitute(String tenantId, String userId, SubstitutionAssignmentDto dto);

    List<SubstitutionAssignmentDto> getSubstitutionsForLeave(String leaveRequestId);
}
