import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import { ProtectedRoute } from '../components/guards/ProtectedRoute';
import { DashboardLayout } from '../layouts/DashboardLayout';
import { LoginPage, SignUpPage } from '../features/auth/LoginPage';

import { AdminDashboardView } from '../features/dashboard/AdminDashboardView';
import { FacultyDashboardView } from '../features/dashboard/FacultyDashboardView';
import { StudentDashboardView } from '../features/dashboard/StudentDashboardView';
import { DeptHeadDashboardView } from '../features/dashboard/DeptHeadDashboardView';

import { DepartmentManager } from '../features/admin/DepartmentManager';
import { ProgramCourseManager } from '../features/admin/ProgramCourseManager';
import { SubjectCurriculumManager } from '../features/admin/SubjectCurriculumManager';
import { RoomResourceManager } from '../features/admin/RoomResourceManager';
import { SystemSettingsView } from '../features/admin/SystemSettingsView';

import { TimetablePlannerPage } from '../features/timetable/TimetablePlannerPage';
import { FacultyWorkloadPage } from '../features/faculty/FacultyWorkloadPage';
import { SubstitutionManagerPage } from '../features/faculty/SubstitutionManagerPage';
import { ElectiveRegistrationPage } from '../features/student/ElectiveRegistrationPage';

import { AnalyticsDashboardPage } from '../features/analytics/AnalyticsDashboardPage';
import { ReportingCenterPage } from '../features/reporting/ReportingCenterPage';
import { AttendanceMonitoringPage } from '../features/attendance/AttendanceMonitoringPage';
import { FacultyDirectoryPage } from '../features/admin/FacultyDirectoryPage';
import { StudentDirectoryPage } from '../features/admin/StudentDirectoryPage';
import { UserProfilePage } from '../features/profile/UserProfilePage';

// Student Panel Features
import { StudentClassesView } from '../features/student/StudentClassesView';
import { StudentAttendanceView } from '../features/student/StudentAttendanceView';
import { StudentSubjectsView } from '../features/student/StudentSubjectsView';
import { StudentAnnouncementsView } from '../features/student/StudentAnnouncementsView';
import { StudentNotificationsView } from '../features/student/StudentNotificationsView';
import { StudentLeaveRequestView } from '../features/student/StudentLeaveRequestView';
import { StudentReportsView } from '../features/student/StudentReportsView';
import { StudentSettingsView } from '../features/student/StudentSettingsView';
import { StudyMaterialsView } from '../features/student/StudyMaterialsView';

// Faculty Panel Features
import { FacultyClassesView } from '../features/faculty/FacultyClassesView';
import { FacultyStudentsView } from '../features/faculty/FacultyStudentsView';
import { FacultyAttendanceView } from '../features/faculty/FacultyAttendanceView';
import { FacultySubjectsView } from '../features/faculty/FacultySubjectsView';
import { FacultyMaterialsView } from '../features/faculty/FacultyMaterialsView';
import { FacultyLeaveRequestView } from '../features/faculty/FacultyLeaveRequestView';
import { FacultyReportsView } from '../features/faculty/FacultyReportsView';
import { FacultyNotificationsView } from '../features/faculty/FacultyNotificationsView';
import { FacultySettingsView } from '../features/faculty/FacultySettingsView';

// Department Head & Admin Extra Features
import { DeptNotificationsView } from '../features/admin/DeptNotificationsView';
import { DeptSettingsView } from '../features/admin/DeptSettingsView';
import { ClassManagementPage } from '../features/admin/ClassManagementPage';
import { AITimetableGeneratorPage } from '../features/admin/AITimetableGeneratorPage';
import { AdminNotificationsPage } from '../features/admin/AdminNotificationsPage';

import { useAppSelector } from '../store';

const RoleBasedRedirect: React.FC = () => {
  const { activeRole } = useAppSelector((state) => state.auth);
  if (activeRole === 'STUDENT') return <Navigate to="/student/dashboard" replace />;
  if (activeRole === 'FACULTY') return <Navigate to="/faculty/dashboard" replace />;
  if (activeRole === 'DEPT_HEAD') return <Navigate to="/department/dashboard" replace />;
  return <Navigate to="/admin/dashboard" replace />;
};

export const AppRouter: React.FC = () => {
  return (
    <Routes>
      {/* Public Routes */}
      <Route path="/login" element={<LoginPage initialMode="signin" />} />
      <Route path="/signup" element={<SignUpPage />} />
      <Route path="/register" element={<SignUpPage />} />

      {/* Protected Routes wrapped in DashboardLayout */}
      <Route element={<ProtectedRoute />}>
        <Route
          path="/*"
          element={
            <DashboardLayout>
              <Routes>
                <Route path="/" element={<RoleBasedRedirect />} />

                {/* Dashboard Views */}
                <Route path="/admin/dashboard" element={<AdminDashboardView />} />
                <Route path="/faculty/dashboard" element={<FacultyDashboardView />} />
                <Route path="/student/dashboard" element={<StudentDashboardView />} />
                <Route path="/department/dashboard" element={<DeptHeadDashboardView />} />

                {/* User Profile Route */}
                <Route path="/profile" element={<UserProfilePage />} />

                {/* Admin Management & Directory */}
                <Route path="/admin/departments" element={<DepartmentManager />} />
                <Route path="/admin/programs" element={<ProgramCourseManager />} />
                <Route path="/admin/classes" element={<ClassManagementPage />} />
                <Route path="/admin/subjects" element={<SubjectCurriculumManager />} />
                <Route path="/admin/rooms" element={<RoomResourceManager />} />
                <Route path="/admin/settings" element={<SystemSettingsView />} />
                <Route path="/admin/attendance" element={<AttendanceMonitoringPage />} />
                <Route path="/admin/faculty" element={<FacultyDirectoryPage />} />
                <Route path="/admin/students" element={<StudentDirectoryPage />} />
                <Route path="/admin/ai-generator" element={<AITimetableGeneratorPage />} />
                <Route path="/admin/notifications" element={<AdminNotificationsPage />} />

                {/* Timetable Engine */}
                <Route path="/timetable/planner" element={<TimetablePlannerPage />} />

                {/* Student Panel Routes */}
                <Route path="/student/timetable" element={<TimetablePlannerPage />} />
                <Route path="/student/classes" element={<StudentClassesView />} />
                <Route path="/student/attendance" element={<StudentAttendanceView />} />
                <Route path="/student/subjects" element={<StudentSubjectsView />} />
                <Route path="/student/announcements" element={<StudentAnnouncementsView />} />
                <Route path="/student/notifications" element={<StudentNotificationsView />} />
                <Route path="/student/leave-request" element={<StudentLeaveRequestView />} />
                <Route path="/student/reports" element={<StudentReportsView />} />
                <Route path="/student/settings" element={<StudentSettingsView />} />
                <Route path="/student/study-materials" element={<StudyMaterialsView />} />
                <Route path="/student/electives" element={<ElectiveRegistrationPage />} />

                {/* Faculty Panel Routes */}
                <Route path="/faculty/timetable" element={<TimetablePlannerPage />} />
                <Route path="/faculty/classes" element={<FacultyClassesView />} />
                <Route path="/faculty/students" element={<FacultyStudentsView />} />
                <Route path="/faculty/attendance" element={<FacultyAttendanceView />} />
                <Route path="/faculty/subjects" element={<FacultySubjectsView />} />
                <Route path="/faculty/materials" element={<FacultyMaterialsView />} />
                <Route path="/faculty/leave-request" element={<FacultyLeaveRequestView />} />
                <Route path="/faculty/reports" element={<FacultyReportsView />} />
                <Route path="/faculty/notifications" element={<FacultyNotificationsView />} />
                <Route path="/faculty/settings" element={<FacultySettingsView />} />
                <Route path="/faculty/workload" element={<FacultyWorkloadPage />} />
                <Route path="/faculty/substitutions" element={<SubstitutionManagerPage />} />

                {/* Department Head Routes */}
                <Route path="/department/timetable" element={<TimetablePlannerPage />} />
                <Route path="/department/notifications" element={<DeptNotificationsView />} />
                <Route path="/department/settings" element={<DeptSettingsView />} />

                {/* Analytics & Reporting */}
                <Route path="/analytics" element={<AnalyticsDashboardPage />} />
                <Route path="/reports" element={<ReportingCenterPage />} />

                {/* Fallback */}
                <Route path="*" element={<RoleBasedRedirect />} />
              </Routes>
            </DashboardLayout>
          }
        />
      </Route>
    </Routes>
  );
};


