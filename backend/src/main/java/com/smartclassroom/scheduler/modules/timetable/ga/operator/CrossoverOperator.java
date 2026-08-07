package com.smartclassroom.scheduler.modules.timetable.ga.operator;

import com.smartclassroom.scheduler.modules.timetable.ga.model.Chromosome;

public interface CrossoverOperator {
    Chromosome crossover(Chromosome parent1, Chromosome parent2, double crossoverRate);
}
