package com.smartclassroom.scheduler.modules.ai.tool;

import com.smartclassroom.scheduler.modules.timetable.dto.TimetableSearchRequest;
import com.smartclassroom.scheduler.modules.timetable.service.TimetableService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * AI Tool for querying timetable details by delegating to TimetableService.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class GetTimetableTool implements AITool {

    private final TimetableService timetableService;

    @Override
    public String getToolName() {
        return "getTimetable";
    }

    @Override
    public String getDescription() {
        return "Fetch active timetable schedule for a section or semester";
    }

    @Override
    public Object execute(String tenantId, String userId, Map<String, Object> params) {
        String semesterId = (String) params.get("semesterId");
        log.info("Tool getTimetable executing for semesterId={}", semesterId);
        if (semesterId != null) {
            return timetableService.getTimetablesBySemester(tenantId, semesterId);
        }
        return timetableService.searchTimetables(tenantId, new TimetableSearchRequest());
    }
}
