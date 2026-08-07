package com.smartclassroom.scheduler.modules.timetable.conflict.enums;

public enum ConflictSeverityLevel {
    CRITICAL(100),
    HIGH(75),
    MEDIUM(50),
    LOW(25),
    INFORMATIONAL(10);

    private final int priorityWeight;

    ConflictSeverityLevel(int priorityWeight) {
        this.priorityWeight = priorityWeight;
    }

    public int getPriorityWeight() {
        return priorityWeight;
    }
}
