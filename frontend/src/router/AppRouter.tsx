import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import { ProtectedRoute } from '../components/guards/ProtectedRoute';
import { DashboardLayout } from '../layouts/DashboardLayout';
import { LoginPage } from '../features/auth/LoginPage';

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
      <Route path="/login" element={<LoginPage />} />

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

                {/* Admin Management & Attendance */}
                <Route path="/admin/departments" element={<DepartmentManager />} />
                <Route path="/admin/programs" element={<ProgramCourseManager />} />
                <Route path="/admin/subjects" element={<SubjectCurriculumManager />} />
                <Route path="/admin/rooms" element={<RoomResourceManager />} />
                <Route path="/admin/settings" element={<SystemSettingsView />} />
                <Route path="/admin/attendance" element={<AttendanceMonitoringPage />} />
                <Route path="/admin/faculty" element={<FacultyDirectoryPage />} />
                <Route path="/admin/students" element={<StudentDirectoryPage />} />



                {/* Timetable Engine */}
                <Route path="/timetable/planner" element={<TimetablePlannerPage />} />

                {/* Faculty & Student Portals */}
                <Route path="/faculty/workload" element={<FacultyWorkloadPage />} />
                <Route path="/faculty/substitutions" element={<SubstitutionManagerPage />} />
                <Route path="/student/electives" element={<ElectiveRegistrationPage />} />
                <Route path="/admin/electives" element={<ElectiveRegistrationPage />} />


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

