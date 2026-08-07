package com.smartclassroom.scheduler.modules.student.service;

import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationRequest;
import com.smartclassroom.scheduler.modules.student.dto.ElectiveRegistrationResponse;

import java.util.List;

public interface ElectiveRegistrationService {

    ElectiveRegistrationResponse registerElective(String studentId, String currentUserId, ElectiveRegistrationRequest request);

    void cancelElectiveRegistration(String studentId, String electiveGroupId, String subjectId, String currentUserId);

    List<ElectiveRegistrationResponse> getElectiveRegistrationsForStudent(String studentId);

    List<ElectiveRegistrationResponse> getRegistrationsByElectiveGroup(String electiveGroupId);
}
