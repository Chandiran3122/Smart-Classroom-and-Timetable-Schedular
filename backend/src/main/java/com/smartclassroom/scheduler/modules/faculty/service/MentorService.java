package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipResponse;

import java.util.List;

public interface MentorService {

    FacultyMentorshipResponse assignMentorship(String facultyId, String currentUserId, FacultyMentorshipRequest request);

    FacultyMentorshipResponse updateMentorship(String id, String currentUserId, FacultyMentorshipRequest request);

    void removeMentorship(String id, String currentUserId);

    List<FacultyMentorshipResponse> getMentorshipsByFaculty(String facultyId);

    List<FacultyMentorshipResponse> getMentorsForBatch(String batchId);
}
