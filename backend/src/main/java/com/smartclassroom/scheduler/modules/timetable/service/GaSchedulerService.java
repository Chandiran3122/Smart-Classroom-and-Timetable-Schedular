package com.smartclassroom.scheduler.modules.timetable.service;

import com.smartclassroom.scheduler.modules.timetable.dto.GaScheduleJobRequest;
import com.smartclassroom.scheduler.modules.timetable.dto.GaScheduleJobResponse;

import java.util.List;

public interface GaSchedulerService {

    GaScheduleJobResponse triggerScheduleGeneration(String tenantId, String userId, GaScheduleJobRequest request);

    GaScheduleJobResponse getJobStatus(String jobId);

    List<GaScheduleJobResponse> getJobsByTimetable(String timetableId);

    void applyBestChromosomeToTimetable(String jobId, String userId);
}
