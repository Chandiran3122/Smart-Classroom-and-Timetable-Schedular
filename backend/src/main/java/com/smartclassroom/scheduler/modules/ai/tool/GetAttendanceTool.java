package com.smartclassroom.scheduler.modules.ai.tool;

import com.smartclassroom.scheduler.modules.attendance.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * AI Tool for fetching attendance metrics by delegating to AttendanceRepository.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class GetAttendanceTool implements AITool {

    private final AttendanceRepository attendanceRepository;

    @Override
    public String getToolName() {
        return "getAttendance";
    }

    @Override
    public String getDescription() {
        return "Retrieve student or class attendance records";
    }

    @Override
    public Object execute(String tenantId, String userId, Map<String, Object> params) {
        String studentId = (String) params.get("studentId");
        log.info("Tool getAttendance executing for studentId={}", studentId);
        if (studentId != null) {
            return attendanceRepository.findByStudentIdAndIsDeletedFalse(studentId);
        }
        return attendanceRepository.findByTenantIdAndIsDeletedFalse(tenantId);
    }
}
