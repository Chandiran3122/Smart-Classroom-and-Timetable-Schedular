package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyQualificationResponse;

import java.util.List;

public interface QualificationService {

    FacultyQualificationResponse addQualification(String facultyId, String currentUserId, FacultyQualificationRequest request);

    FacultyQualificationResponse updateQualification(String id, String currentUserId, FacultyQualificationRequest request);

    void deleteQualification(String id, String currentUserId);

    List<FacultyQualificationResponse> getQualificationsByFaculty(String facultyId);
}
