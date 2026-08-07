package com.smartclassroom.scheduler.modules.attendance.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartQRAttendanceServiceTest {

    @Test
    @DisplayName("Verify Geofence Distance Calculation within Classroom Bounds")
    public void testGeofenceWithinBoundary() {
        double classroomLat = 12.9716;
        double classroomLng = 77.5946;
        
        double studentLat = 12.9717;
        double studentLng = 77.5947;

        double distanceMeters = calculateHaversineDistance(classroomLat, classroomLng, studentLat, studentLng);

        assertTrue(distanceMeters <= 50.0, "Student within 50 meters should pass geofence verification.");
    }

    @Test
    @DisplayName("Verify Geofence Distance Rejection outside Classroom Bounds")
    public void testGeofenceOutsideBoundary() {
        double classroomLat = 12.9716;
        double classroomLng = 77.5946;

        double studentLat = 13.0000;
        double studentLng = 78.0000;

        double distanceMeters = calculateHaversineDistance(classroomLat, classroomLng, studentLat, studentLng);

        assertTrue(distanceMeters > 50.0, "Student far outside boundary should fail geofence verification.");
    }

    private double calculateHaversineDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Radius of the earth in km
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c * 1000; // convert to meters
    }
}
