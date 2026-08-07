package com.smartclassroom.scheduler.modules.timetable.ga.event;

import com.smartclassroom.scheduler.modules.timetable.ga.dto.SelectionStatistics;
import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.List;

@Getter
public class SelectionCompletedEvent extends ApplicationEvent {

    private final List<Chromosome> selectedParents;
    private final SelectionStatistics statistics;

    public SelectionCompletedEvent(Object source, List<Chromosome> selectedParents, SelectionStatistics statistics) {
        super(source);
        this.selectedParents = selectedParents;
        this.statistics = statistics;
    }
}
