package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultySubjectResponse;

import java.util.List;

public interface FacultySubjectService {

    FacultySubjectResponse mapSubjectToFaculty(String facultyId, String currentUserId, FacultySubjectRequest request);

    FacultySubjectResponse updateFacultySubjectMapping(String id, String currentUserId, FacultySubjectRequest request);

    void removeSubjectFromFaculty(String facultyId, String subjectId, String currentUserId);

    List<FacultySubjectResponse> getSubjectsForFaculty(String facultyId);

    List<FacultySubjectResponse> getFacultyForSubject(String subjectId);
}
