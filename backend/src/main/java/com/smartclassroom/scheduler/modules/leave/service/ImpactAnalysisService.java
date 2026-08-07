package com.smartclassroom.scheduler.modules.leave.service;

import com.smartclassroom.scheduler.modules.leave.dto.ImpactAnalysisResponse;

import java.time.LocalDate;

public interface ImpactAnalysisService {

    ImpactAnalysisResponse analyzeImpact(String timetableId, LocalDate targetDate);
}
