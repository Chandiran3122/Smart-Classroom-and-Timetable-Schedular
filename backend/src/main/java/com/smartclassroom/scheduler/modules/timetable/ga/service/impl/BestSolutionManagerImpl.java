package com.smartclassroom.scheduler.modules.timetable.ga.service.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.event.BestSolutionUpdatedEvent;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.service.BestSolutionManager;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BestSolutionManagerImpl implements BestSolutionManager {

    private final Map<String, Chromosome> bestSolutionCache = new ConcurrentHashMap<>();
    private final Map<String, List<Chromosome>> solutionHistory = new ConcurrentHashMap<>();
    private final ApplicationEventPublisher eventPublisher;

    public BestSolutionManagerImpl(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @Override
    public void updateBestSolution(String jobId, int generationNumber, Chromosome chromosome) {
        Chromosome currentBest = bestSolutionCache.get(jobId);
        if (currentBest == null || chromosome.getFitness() > currentBest.getFitness()) {
            Chromosome copy = chromosome.deepCopy();
            bestSolutionCache.put(jobId, copy);

            solutionHistory.computeIfAbsent(jobId, k -> new ArrayList<>()).add(copy);
            eventPublisher.publishEvent(new BestSolutionUpdatedEvent(this, jobId, generationNumber, copy));
        }
    }

    @Override
    public Chromosome getBestSolution(String jobId) {
        return bestSolutionCache.get(jobId);
    }

    @Override
    public List<Chromosome> getRankedSolutions(String jobId, int topN) {
        List<Chromosome> history = solutionHistory.getOrDefault(jobId, List.of());
        List<Chromosome> sorted = new ArrayList<>(history);
        sorted.sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());
        return sorted.stream().limit(topN).toList();
    }

    @Override
    public void clearCache(String jobId) {
        bestSolutionCache.remove(jobId);
        solutionHistory.remove(jobId);
    }
}
