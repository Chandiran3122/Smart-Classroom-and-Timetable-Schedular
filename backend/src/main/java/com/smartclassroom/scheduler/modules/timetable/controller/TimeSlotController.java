package com.smartclassroom.scheduler.modules.timetable.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.TimeSlotResponse;
import com.smartclassroom.scheduler.modules.timetable.service.TimeSlotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.util.List;

@RestController
@RequestMapping("/api/v1/timetables/slots")
@Tag(name = "Time Slot Management", description = "Endpoints for configuring weekly time slot grids, working day slots, break slots, and lunch slots")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class TimeSlotController {

    private final TimeSlotService timeSlotService;

    public TimeSlotController(TimeSlotService timeSlotService) {
        this.timeSlotService = timeSlotService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Create a new time slot for a specific working day")
    public ResponseEntity<ApiResponse<TimeSlotResponse>> createTimeSlot(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody TimeSlotRequest request) {
        TimeSlotResponse response = timeSlotService.createTimeSlot(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Time slot created successfully", null));
    }

    @PostMapping("/bulk")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Bulk create time slots for a full week academic timetable grid")
    public ResponseEntity<ApiResponse<List<TimeSlotResponse>>> bulkCreateTimeSlots(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody List<TimeSlotRequest> requests) {
        List<TimeSlotResponse> response = timeSlotService.bulkCreateTimeSlots(userDetails.getTenantId(), userDetails.getId(), requests);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Time slots bulk created successfully", null));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Update an existing time slot")
    public ResponseEntity<ApiResponse<TimeSlotResponse>> updateTimeSlot(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id,
            @RequestBody TimeSlotRequest request) {
        TimeSlotResponse response = timeSlotService.updateTimeSlot(id, userDetails.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(response, "Time slot updated successfully", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Delete a time slot")
    public ResponseEntity<ApiResponse<Void>> deleteTimeSlot(@PathVariable String id) {
        timeSlotService.deleteTimeSlot(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Time slot deleted successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get time slot by ID")
    public ResponseEntity<ApiResponse<TimeSlotResponse>> getTimeSlotById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.getTimeSlotById(id), "Time slot retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all time slots for the tenant")
    public ResponseEntity<ApiResponse<List<TimeSlotResponse>>> getAllTimeSlots(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.getAllTimeSlots(userDetails.getTenantId()), "All time slots retrieved", null));
    }

    @GetMapping("/day/{day}")
    @Operation(summary = "Get time slots for a specific working day")
    public ResponseEntity<ApiResponse<List<TimeSlotResponse>>> getTimeSlotsByDay(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable DayOfWeek day) {
        return ResponseEntity.ok(ApiResponse.success(timeSlotService.getTimeSlotsByDay(userDetails.getTenantId(), day), "Time slots by day retrieved", null));
    }
}
