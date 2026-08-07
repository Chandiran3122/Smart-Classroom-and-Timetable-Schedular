package com.smartclassroom.scheduler.modules.timetable.ga.evaluator.impl;

import com.smartclassroom.scheduler.modules.timetable.ga.config.PenaltyConfig;
import com.smartclassroom.scheduler.modules.timetable.ga.evaluator.SoftConstraintScoringService;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Gene;
import com.smartclassroom.scheduler.modules.timetable.ga.model.SchedulingContext;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftConstraintScoringServiceImpl implements SoftConstraintScoringService {

    @Override
    public int scoreSoftConstraints(Chromosome chromosome, SchedulingContext context, PenaltyConfig config, List<String> detailsOut) {
        if (config == null) config = new PenaltyConfig();
        int totalSoftPenalty = 0;

        for (Gene gene : chromosome.getGenes()) {
            // SC-004: Preferred Room Check
            SchedulingContext.SubjectRequirement req = context.getSubjectRequirements().stream()
                    .filter(r -> r.getSubjectId().equals(gene.getSubjectId()))
                    .findFirst().orElse(null);

            if (req != null && req.getPreferredRoomId() != null && !req.getPreferredRoomId().equals(gene.getRoomId())) {
                totalSoftPenalty += config.getPreferredRoomPenalty();
                if (detailsOut != null) detailsOut.add("SC-004: Non-preferred room assigned for " + gene.getSubjectId());
            }
        }
        return totalSoftPenalty;
    }
}
