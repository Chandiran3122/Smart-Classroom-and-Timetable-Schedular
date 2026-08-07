package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyMentorshipResponse;
import com.smartclassroom.scheduler.modules.faculty.service.MentorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/faculty/mentorship")
@Tag(name = "Faculty Mentorship Management", description = "Endpoints for assigning faculty advisors/mentors to student batches and sections")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class MentorController {

    private final MentorService mentorService;

    public MentorController(MentorService mentorService) {
        this.mentorService = mentorService;
    }

    @PostMapping("/faculty/{facultyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Assign mentorship role to faculty member for a batch or section")
    public ResponseEntity<ApiResponse<FacultyMentorshipResponse>> assignMentorship(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @Valid @RequestBody FacultyMentorshipRequest request) {
        FacultyMentorshipResponse response = mentorService.assignMentorship(facultyId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Mentorship assigned successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update mentorship assignment details")
    public ResponseEntity<ApiResponse<FacultyMentorshipResponse>> updateMentorship(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody FacultyMentorshipRequest request) {
        FacultyMentorshipResponse response = mentorService.updateMentorship(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Mentorship updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Remove mentorship assignment")
    public ResponseEntity<ApiResponse<Void>> removeMentorship(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        mentorService.removeMentorship(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Mentorship removed successfully", null));
    }

    @GetMapping("/faculty/{facultyId}")
    @Operation(summary = "Get all mentorship assignments for a faculty member")
    public ResponseEntity<ApiResponse<List<FacultyMentorshipResponse>>> getMentorshipsByFaculty(@PathVariable String facultyId) {
        List<FacultyMentorshipResponse> response = mentorService.getMentorshipsByFaculty(facultyId);
        return ResponseEntity.ok(ApiResponse.success(response, "Mentorship assignments retrieved successfully", null));
    }

    @GetMapping("/batch/{batchId}")
    @Operation(summary = "Get all faculty mentors assigned to a student batch")
    public ResponseEntity<ApiResponse<List<FacultyMentorshipResponse>>> getMentorsForBatch(@PathVariable String batchId) {
        List<FacultyMentorshipResponse> response = mentorService.getMentorsForBatch(batchId);
        return ResponseEntity.ok(ApiResponse.success(response, "Mentors for batch retrieved successfully", null));
    }
}
