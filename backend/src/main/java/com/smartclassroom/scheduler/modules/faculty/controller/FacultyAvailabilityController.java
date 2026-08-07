package com.smartclassroom.scheduler.modules.faculty.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityRequest;
import com.smartclassroom.scheduler.modules.faculty.dto.FacultyAvailabilityResponse;
import com.smartclassroom.scheduler.modules.faculty.service.AvailabilityService;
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
@RequestMapping("/api/v1/faculty/availability")
@Tag(name = "Faculty Availability", description = "Endpoints for faculty weekly time slots, blocked hours, and leave schedules")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
public class FacultyAvailabilityController {

    private final AvailabilityService availabilityService;

    public FacultyAvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    @PostMapping("/faculty/{facultyId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Add an availability or blocked time slot for faculty member")
    public ResponseEntity<ApiResponse<FacultyAvailabilityResponse>> addAvailabilitySlot(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId,
            @Valid @RequestBody FacultyAvailabilityRequest request) {
        FacultyAvailabilityResponse response = availabilityService.addAvailabilitySlot(facultyId, userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Availability slot added successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Update availability slot details")
    public ResponseEntity<ApiResponse<FacultyAvailabilityResponse>> updateAvailabilitySlot(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody FacultyAvailabilityRequest request) {
        FacultyAvailabilityResponse response = availabilityService.updateAvailabilitySlot(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Availability slot updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
    @Operation(summary = "Remove availability slot")
    public ResponseEntity<ApiResponse<Void>> removeAvailabilitySlot(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        availabilityService.removeAvailabilitySlot(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Availability slot removed successfully", null));
    }

    @GetMapping("/faculty/{facultyId}")
    @Operation(summary = "Get full availability grid for a faculty member")
    public ResponseEntity<ApiResponse<List<FacultyAvailabilityResponse>>> getAvailabilityForFaculty(@PathVariable String facultyId) {
        List<FacultyAvailabilityResponse> response = availabilityService.getAvailabilityForFaculty(facultyId);
        return ResponseEntity.ok(ApiResponse.success(response, "Faculty availability grid retrieved successfully", null));
    }

    @DeleteMapping("/faculty/{facultyId}/clear")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Clear all availability slots for a faculty member")
    public ResponseEntity<ApiResponse<Void>> clearAllAvailability(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String facultyId) {
        availabilityService.clearAllAvailability(facultyId, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "All availability slots cleared successfully", null));
    }
}
