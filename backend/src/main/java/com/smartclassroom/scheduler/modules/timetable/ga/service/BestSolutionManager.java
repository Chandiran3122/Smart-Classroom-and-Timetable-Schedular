package com.smartclassroom.scheduler.modules.timetable.ga.service;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;

import java.util.List;

public interface BestSolutionManager {

    void updateBestSolution(String jobId, int generationNumber, Chromosome chromosome);

    Chromosome getBestSolution(String jobId);

    List<Chromosome> getRankedSolutions(String jobId, int topN);

    void clearCache(String jobId);
}
