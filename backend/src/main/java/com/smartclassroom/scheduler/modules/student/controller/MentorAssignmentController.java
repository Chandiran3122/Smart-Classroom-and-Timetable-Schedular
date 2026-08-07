package com.smartclassroom.scheduler.modules.student.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentRequest;
import com.smartclassroom.scheduler.modules.student.dto.MentorAssignmentResponse;
import com.smartclassroom.scheduler.modules.student.service.MentorAssignmentService;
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
@RequestMapping("/api/v1/students/mentors")
@Tag(name = "Student Mentor Management", description = "Endpoints for faculty mentor assignments, student mentee rosters, and reassignment tracking")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
public class MentorAssignmentController {

    private final MentorAssignmentService mentorAssignmentService;

    public MentorAssignmentController(MentorAssignmentService mentorAssignmentService) {
        this.mentorAssignmentService = mentorAssignmentService;
    }

    @PostMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Assign a faculty mentor to a student")
    public ResponseEntity<ApiResponse<MentorAssignmentResponse>> assignMentorToStudent(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String studentId,
            @Valid @RequestBody MentorAssignmentRequest request) {
        MentorAssignmentResponse response = mentorAssignmentService.assignMentorToStudent(studentId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Faculty mentor assigned to student", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Update mentor assignment details")
    public ResponseEntity<ApiResponse<MentorAssignmentResponse>> updateMentorAssignment(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody MentorAssignmentRequest request) {
        MentorAssignmentResponse response = mentorAssignmentService.updateMentorAssignment(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Mentor assignment updated", null));
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get active mentor assignment for a student")
    public ResponseEntity<ApiResponse<List<MentorAssignmentResponse>>> getMentorForStudent(@PathVariable String studentId) {
        List<MentorAssignmentResponse> response = mentorAssignmentService.getMentorForStudent(studentId);
        return ResponseEntity.ok(ApiResponse.success(response, "Student mentor assignment retrieved", null));
    }

    @GetMapping("/faculty/{facultyId}")
    @Operation(summary = "Get active student mentees assigned to a faculty member")
    public ResponseEntity<ApiResponse<List<MentorAssignmentResponse>>> getStudentsForMentor(@PathVariable String facultyId) {
        List<MentorAssignmentResponse> response = mentorAssignmentService.getStudentsForMentor(facultyId);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty mentee roster retrieved", null));
    }
}
