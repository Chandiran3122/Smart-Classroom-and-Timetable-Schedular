package com.smartclassroom.scheduler.modules.timetable.ga.model;

import com.smartclassroom.scheduler.modules.timetable.entity.TimeSlotEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;

/**
 * Encapsulates all scheduling context & domain inputs required by the GA solver
 * to construct initial population and evaluate constraints.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SchedulingContext {

    private String tenantId;
    private String timetableId;
    private String semesterId;
    private String sectionId;

    /** Working days available for scheduling */
    private List<DayOfWeek> workingDays;

    /** Available time slots per day */
    private Map<DayOfWeek, List<TimeSlotEntity>> timeSlotsPerDay;

    /** List of subject IDs to be scheduled and their required hours/sessions */
    private List<SubjectRequirement> subjectRequirements;

    /** Available room IDs for lectures */
    private List<String> availableRoomIds;

    /** Available lab IDs for lab sessions */
    private List<String> availableLabIds;

    /** Mapping from Subject ID -> List of qualified Faculty IDs */
    private Map<String, List<String>> subjectFacultyMapping;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SubjectRequirement {
        private String subjectId;
        private String subjectCode;
        private int requiredLectureSessions;
        private int requiredLabSessions;
        private boolean isLabRequired;
        private String defaultFacultyId;
        private String preferredRoomId;
    }
}
