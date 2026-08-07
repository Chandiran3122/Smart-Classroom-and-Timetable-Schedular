package com.smartclassroom.scheduler.modules.leave.service.impl;

import com.smartclassroom.scheduler.modules.faculty.entity.FacultyEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultySubjectEntity;
import com.smartclassroom.scheduler.modules.faculty.entity.FacultyWorkloadEntity;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultySubjectRepository;
import com.smartclassroom.scheduler.modules.faculty.repository.FacultyWorkloadRepository;
import com.smartclassroom.scheduler.modules.leave.dto.SubstituteCandidateDto;
import com.smartclassroom.scheduler.modules.leave.entity.FacultySubstitutionEntity;
import com.smartclassroom.scheduler.modules.leave.repository.FacultySubstitutionRepository;
import com.smartclassroom.scheduler.modules.leave.service.SubstituteFinderEngine;
import com.smartclassroom.scheduler.modules.timetable.entity.TimetableEntryEntity;
import com.smartclassroom.scheduler.modules.timetable.repository.TimetableEntryRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SubstituteFinderEngineImpl implements SubstituteFinderEngine {

    private final FacultyRepository facultyRepository;
    private final FacultySubjectRepository facultySubjectRepository;
    private final FacultyWorkloadRepository facultyWorkloadRepository;
    private final TimetableEntryRepository timetableEntryRepository;
    private final FacultySubstitutionRepository substitutionRepository;

    public SubstituteFinderEngineImpl(FacultyRepository facultyRepository,
                                      FacultySubjectRepository facultySubjectRepository,
                                      FacultyWorkloadRepository facultyWorkloadRepository,
                                      TimetableEntryRepository timetableEntryRepository,
                                      FacultySubstitutionRepository substitutionRepository) {
        this.facultyRepository = facultyRepository;
        this.facultySubjectRepository = facultySubjectRepository;
        this.facultyWorkloadRepository = facultyWorkloadRepository;
        this.timetableEntryRepository = timetableEntryRepository;
        this.substitutionRepository = substitutionRepository;
    }

    @Override
    public List<SubstituteCandidateDto> findQualifiedSubstitutes(String tenantId, String subjectId, String timeSlotId, LocalDate targetDate, String originalFacultyId) {
        DayOfWeek dayOfWeek = targetDate.getDayOfWeek();
        
        // Fetch original faculty to check department
        Optional<FacultyEntity> originalFacultyOpt = facultyRepository.findById(originalFacultyId);
        String originalDeptId = originalFacultyOpt.map(FacultyEntity::getDepartmentId).orElse(null);

        List<FacultyEntity> allFaculties = facultyRepository.findByTenantIdAndIsDeletedFalse(tenantId);
        List<SubstituteCandidateDto> candidates = new ArrayList<>();

        for (FacultyEntity faculty : allFaculties) {
            // 1. Exclude the original faculty
            if (faculty.getId().equals(originalFacultyId)) {
                continue;
            }

            String facultyId = faculty.getId();

            // 2. Eligibility Rule: Subject Expertise
            Optional<FacultySubjectEntity> subjectMapping = facultySubjectRepository.findByFacultyIdAndSubjectId(facultyId, subjectId);
            boolean isQualified = subjectMapping.map(FacultySubjectEntity::getIsQualified).orElse(false);
            if (!isQualified) {
                continue; // Must be qualified for the subject
            }

            // 3. Eligibility Rule: Slot Availability
            // Check if faculty has scheduled classes in their normal timetable in this slot
            List<TimetableEntryEntity> normalSchedule = timetableEntryRepository.findByFacultyIdAndDayOfWeekAndTimeSlotId(facultyId, dayOfWeek, timeSlotId);
            if (!normalSchedule.isEmpty()) {
                continue; // Has class conflict in base timetable
            }

            // Check if faculty has an active substitute assignment in this slot on this date
            List<FacultySubstitutionEntity> dateSubstitutions = substitutionRepository.findBySubstituteFacultyIdAndSubstitutionDate(facultyId, targetDate);
            boolean hasSubOverlap = false;
            for (FacultySubstitutionEntity sub : dateSubstitutions) {
                Optional<TimetableEntryEntity> entry = timetableEntryRepository.findById(sub.getTimetableEntryId());
                if (entry.isPresent() && entry.get().getTimeSlotId().equals(timeSlotId)) {
                    hasSubOverlap = true;
                    break;
                }
            }
            if (hasSubOverlap) {
                continue; // Already substituted another class during this timeslot
            }

            // 4. Eligibility Rule: Workload Limit
            Optional<FacultyWorkloadEntity> workloadOpt = facultyWorkloadRepository.findByFacultyId(facultyId);
            int maxHours = workloadOpt.map(FacultyWorkloadEntity::getMaxWeeklyHours).orElse(16);
            int currentHours = workloadOpt.map(FacultyWorkloadEntity::getCurrentAssignedHours).orElse(0);
            
            // Assume 1 hour for this slot substitution
            if (currentHours + 1 > maxHours) {
                continue; // Exceeds weekly workload cap
            }

            // 5. Suitability Ranking Score calculation
            double score = 70.0; // Base eligibility score
            
            // Priority boost if in same department
            if (originalDeptId != null && originalDeptId.equals(faculty.getDepartmentId())) {
                score += 15.0;
            }

            // Priority boost if high priority subject teaching mapped
            if (subjectMapping.isPresent()) {
                var priority = subjectMapping.get().getTeachingPriority();
                if (priority != null && priority.name().equals("PRIMARY")) {
                    score += 15.0;
                } else if (priority != null && priority.name().equals("SECONDARY")) {
                    score += 7.0;
                }
            }

            candidates.add(SubstituteCandidateDto.builder()
                    .facultyId(facultyId)
                    .facultyName(faculty.getFullName())
                    .departmentId(faculty.getDepartmentId())
                    .isQualifiedForSubject(true)
                    .isAvailableInSlot(true)
                    .currentWeeklyWorkloadHours(currentHours)
                    .suitabilityScore(score)
                    .build());
        }

        // Sort candidates by score descending
        candidates.sort((c1, c2) -> Double.compare(c2.getSuitabilityScore(), c1.getSuitabilityScore()));
        return candidates;
    }
}
