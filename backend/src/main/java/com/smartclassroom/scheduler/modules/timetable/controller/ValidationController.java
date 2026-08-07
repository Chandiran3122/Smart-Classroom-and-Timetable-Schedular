package com.smartclassroom.scheduler.modules.timetable.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.timetable.dto.ValidationResponse;
import com.smartclassroom.scheduler.modules.timetable.service.ValidationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/timetables/validation")
@Tag(name = "Timetable Validation Engine", description = "Endpoints for validating time slot integrity, constraint compliance, and publishability of a timetable")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class ValidationController {

    private final ValidationService validationService;

    public ValidationController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping("/{timetableId}")
    @Operation(summary = "Run full validation pipeline on a timetable — returns validity status, hard violations, and soft penalty score")
    public ResponseEntity<ApiResponse<ValidationResponse>> validateTimetable(@PathVariable String timetableId) {
        ValidationResponse response = validationService.validateTimetable(timetableId);
        String msg = response.isValid()
                ? "Timetable passed all hard constraint checks"
                : "Timetable has unresolved hard constraint violations";
        return ResponseEntity.ok(ApiResponse.success(response, msg, null));
    }
}
