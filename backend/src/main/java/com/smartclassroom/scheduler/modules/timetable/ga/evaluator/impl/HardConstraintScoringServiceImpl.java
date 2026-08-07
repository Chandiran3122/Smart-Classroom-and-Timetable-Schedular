package com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.HardConstraintScoringService;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HardConstraintScoringServiceImpl implements HardConstraintScoringService {

    @Override
    public int scoreHardConstraints(Chromosome chromosome, SchedulingContext context, PenaltyConfig config, List<String> violationDetailsOut) {
        if (config == null) config = new PenaltyConfig();
        int totalHardPenalty = 0;

        Map<String, Integer> facultySlotMap = new HashMap<>();
        Map<String, Integer> roomSlotMap = new HashMap<>();
        Map<String, Integer> sectionSlotMap = new HashMap<>();

        for (Gene gene : chromosome.getGenes()) {
            String facKey = gene.getFacultySlotKey();
            String roomKey = gene.getRoomSlotKey();
            String secKey = gene.getSectionSlotKey();

            facultySlotMap.put(facKey, facultySlotMap.getOrDefault(facKey, 0) + 1);
            roomSlotMap.put(roomKey, roomSlotMap.getOrDefault(roomKey, 0) + 1);
            sectionSlotMap.put(secKey, sectionSlotMap.getOrDefault(secKey, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : facultySlotMap.entrySet()) {
            if (entry.getValue() > 1) {
                int penalty = (entry.getValue() - 1) * config.getFacultySimultaneousPenalty();
                totalHardPenalty += penalty;
                if (violationDetailsOut != null) violationDetailsOut.add("HC-001: Faculty double booked: " + entry.getKey());
            }
        }

        for (Map.Entry<String, Integer> entry : roomSlotMap.entrySet()) {
            if (entry.getValue() > 1) {
                int penalty = (entry.getValue() - 1) * config.getRoomOverlapPenalty();
                totalHardPenalty += penalty;
                if (violationDetailsOut != null) violationDetailsOut.add("HC-003: Room double booked: " + entry.getKey());
            }
        }

        for (Map.Entry<String, Integer> entry : sectionSlotMap.entrySet()) {
            if (entry.getValue() > 1) {
                int penalty = (entry.getValue() - 1) * config.getSectionSimultaneousPenalty();
                totalHardPenalty += penalty;
                if (violationDetailsOut != null) violationDetailsOut.add("HC-002: Section double booked: " + entry.getKey());
            }
        }

        return totalHardPenalty;
    }
}
