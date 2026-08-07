package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.*;

public interface OptimizationService {

    OptimizationProgressResponse startOptimization(String tenantId, String userId, OptimizationRequest request);

    OptimizationProgressResponse getOptimizationProgress(String jobId);

    OptimizationResultResponse getOptimizationResult(String jobId);

    void cancelOptimization(String jobId);

    TimetableGenerationResponse generateBestTimetable(String jobId, String userId);
}
