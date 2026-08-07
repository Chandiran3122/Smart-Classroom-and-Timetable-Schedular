package com.smartclassroom.scheduler.modules.faculty.service;

import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityResponse;

import java.util.List;

public interface AvailabilityService {

    FacultyAvailabilityResponse addAvailabilitySlot(String facultyId, String currentUserId, FacultyAvailabilityRequest request);

    FacultyAvailabilityResponse updateAvailabilitySlot(String id, String currentUserId, FacultyAvailabilityRequest request);

    void removeAvailabilitySlot(String id, String currentUserId);

    List<FacultyAvailabilityResponse> getAvailabilityForFaculty(String facultyId);

    void clearAllAvailability(String facultyId, String currentUserId);
}
