package com.smartclassroom.scheduler.modules.admin.dto;

import java.util.List;

public class AdminDashboardStatsDto {
    private long totalColleges;
    private long totalDepartments;
    private long totalCourses;
    private long totalPrograms;
    private long totalFaculty;
    private long totalStudents;
    private long totalClassrooms;
    private long totalLaboratories;
    private long totalSubjects;
    private long totalActiveUsers;
    private long pendingApprovals;
    private String currentAcademicYear;
    private List<RecentActivityDto> recentActivities;

    public AdminDashboardStatsDto() {
    }

    public AdminDashboardStatsDto(long totalColleges, long totalDepartments, long totalCourses, long totalPrograms, long totalFaculty, long totalStudents, long totalClassrooms, long totalLaboratories, long totalSubjects, long totalActiveUsers, long pendingApprovals, String currentAcademicYear, List<RecentActivityDto> recentActivities) {
        this.totalColleges = totalColleges;
        this.totalDepartments = totalDepartments;
        this.totalCourses = totalCourses;
        this.totalPrograms = totalPrograms;
        this.totalFaculty = totalFaculty;
        this.totalStudents = totalStudents;
        this.totalClassrooms = totalClassrooms;
        this.totalLaboratories = totalLaboratories;
        this.totalSubjects = totalSubjects;
        this.totalActiveUsers = totalActiveUsers;
        this.pendingApprovals = pendingApprovals;
        this.currentAcademicYear = currentAcademicYear;
        this.recentActivities = recentActivities;
    }

    public long getTotalColleges() { return totalColleges; }
    public void setTotalColleges(long totalColleges) { this.totalColleges = totalColleges; }

    public long getTotalDepartments() { return totalDepartments; }
    public void setTotalDepartments(long totalDepartments) { this.totalDepartments = totalDepartments; }

    public long getTotalCourses() { return totalCourses; }
    public void setTotalCourses(long totalCourses) { this.totalCourses = totalCourses; }

    public long getTotalPrograms() { return totalPrograms; }
    public void setTotalPrograms(long totalPrograms) { this.totalPrograms = totalPrograms; }

    public long getTotalFaculty() { return totalFaculty; }
    public void setTotalFaculty(long totalFaculty) { this.totalFaculty = totalFaculty; }

    public long getTotalStudents() { return totalStudents; }
    public void setTotalStudents(long totalStudents) { this.totalStudents = totalStudents; }

    public long getTotalClassrooms() { return totalClassrooms; }
    public void setTotalClassrooms(long totalClassrooms) { this.totalClassrooms = totalClassrooms; }

    public long getTotalLaboratories() { return totalLaboratories; }
    public void setTotalLaboratories(long totalLaboratories) { this.totalLaboratories = totalLaboratories; }

    public long getTotalSubjects() { return totalSubjects; }
    public void setTotalSubjects(long totalSubjects) { this.totalSubjects = totalSubjects; }

    public long getTotalActiveUsers() { return totalActiveUsers; }
    public void setTotalActiveUsers(long totalActiveUsers) { this.totalActiveUsers = totalActiveUsers; }

    public long getPendingApprovals() { return pendingApprovals; }
    public void setPendingApprovals(long pendingApprovals) { this.pendingApprovals = pendingApprovals; }

    public String getCurrentAcademicYear() { return currentAcademicYear; }
    public void setCurrentAcademicYear(String currentAcademicYear) { this.currentAcademicYear = currentAcademicYear; }

    public List<RecentActivityDto> getRecentActivities() { return recentActivities; }
    public void setRecentActivities(List<RecentActivityDto> recentActivities) { this.recentActivities = recentActivities; }
}
