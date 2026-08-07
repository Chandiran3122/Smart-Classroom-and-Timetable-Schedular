package com.smartclassroom.scheduler.modules.student.service;

import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentResponse;

import java.util.List;

public interface MentorAssignmentService {

    MentorAssignmentResponse assignMentorToStudent(String studentId, String currentUserId, MentorAssignmentRequest request);

    MentorAssignmentResponse updateMentorAssignment(String id, String currentUserId, MentorAssignmentRequest request);

    List<MentorAssignmentResponse> getMentorForStudent(String studentId);

    List<MentorAssignmentResponse> getStudentsForMentor(String facultyId);
}
