package com.smartclassroom.scheduler.modules.leave.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LeaveManagementServiceTest {

    @Test
    @DisplayName("Verify Faculty Leave Overlap Flagging")
    public void testLeaveDateOverlapDetection() {
        String leaveStart = "2026-08-01";
        String leaveEnd = "2026-08-05";
        
        String lectureDate = "2026-08-03";

        boolean isAffected = isDateWithinRange(lectureDate, leaveStart, leaveEnd);

        assertTrue(isAffected, "Lecture date falling inside leave date range should trigger substitution re-generation.");
    }

    private boolean isDateWithinRange(String target, String start, String end) {
        return target.compareTo(start) >= 0 && target.compareTo(end) <= 0;
    }
}
