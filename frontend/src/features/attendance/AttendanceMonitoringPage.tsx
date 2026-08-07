import React, { useState } from 'react';
import { useAppDispatch } from '../../store';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { addToast } from '../../store/slices/notificationSlice';
import {
  Users,
  CheckCircle2,
  XCircle,
  AlertTriangle,
  Search,
  Building2,
  Eye,
  Bell,
  Download,
  Printer,
  BookOpen,
  Clock,
} from 'lucide-react';

interface StudentRecord {
  id: string;
  rollNumber: string;
  name: string;
  email: string;
  department: 'CS' | 'IT' | 'ECE' | 'MECH';
  section: string;
  semester: number;
  cgpa: number;
  overallAttendance: number; // percentage
  todayStatus: 'PRESENT' | 'ABSENT' | 'LATE';
  checkinTime?: string;
  checkinMethod?: string;
  absentDays: number;
  contactNumber: string;
}

export const AttendanceMonitoringPage: React.FC = () => {
  const dispatch = useAppDispatch();

  // Filters State
  const [selectedDept, setSelectedDept] = useState<string>('ALL');
  const [selectedSection, setSelectedSection] = useState<string>('ALL');
  const [selectedStatus, setSelectedStatus] = useState<string>('ALL');
  const [searchQuery, setSearchQuery] = useState<string>('');
  const [selectedDate] = useState<string>('2026-08-06');


  // Modal State for View Profile & History
  const [selectedStudent, setSelectedStudent] = useState<StudentRecord | null>(null);
  const [isProfileModalOpen, setIsProfileModalOpen] = useState(false);

  // Roster Mock Data
  const [students, setStudents] = useState<StudentRecord[]>([
    {
      id: 'stu-1',
      rollNumber: '2024-CS-089',
      name: 'Velan S',
      email: 'velan@smartclassroom.dev',
      department: 'CS',
      section: 'CS-5A',
      semester: 5,
      cgpa: 3.88,
      overallAttendance: 92.5,
      todayStatus: 'PRESENT',
      checkinTime: '08:48 AM',
      checkinMethod: 'QR Camera Scan',
      absentDays: 3,
      contactNumber: '+91 98401 23456',
    },
    {
      id: 'stu-2',
      rollNumber: '2024-CS-042',
      name: 'Alex Mercer',
      email: 'alex.mercer@smartclassroom.dev',
      department: 'CS',
      section: 'CS-5A',
      semester: 5,
      cgpa: 3.65,
      overallAttendance: 95.0,
      todayStatus: 'PRESENT',
      checkinTime: '08:45 AM',
      checkinMethod: 'Session Passcode',
      absentDays: 2,
      contactNumber: '+91 98402 34567',
    },
    {
      id: 'stu-3',
      rollNumber: '2024-CS-104',
      name: 'Priya Sharma',
      email: 'priya.sharma@smartclassroom.dev',
      department: 'CS',
      section: 'CS-5A',
      semester: 5,
      cgpa: 3.42,
      overallAttendance: 68.0,
      todayStatus: 'ABSENT',
      absentDays: 14,
      contactNumber: '+91 98403 45678',
    },
    {
      id: 'stu-4',
      rollNumber: '2024-IT-015',
      name: 'David Miller',
      email: 'david.miller@smartclassroom.dev',
      department: 'IT',
      section: 'IT-3A',
      semester: 3,
      cgpa: 3.78,
      overallAttendance: 91.2,
      todayStatus: 'PRESENT',
      checkinTime: '08:52 AM',
      checkinMethod: 'QR Camera Scan',
      absentDays: 4,
      contactNumber: '+91 98404 56789',
    },
    {
      id: 'stu-5',
      rollNumber: '2024-IT-088',
      name: 'Ananya Roy',
      email: 'ananya.roy@smartclassroom.dev',
      department: 'IT',
      section: 'IT-3A',
      semester: 3,
      cgpa: 3.25,
      overallAttendance: 64.5,
      todayStatus: 'ABSENT',
      absentDays: 16,
      contactNumber: '+91 98405 67890',
    },
    {
      id: 'stu-6',
      rollNumber: '2024-ECE-031',
      name: 'Rahul Verma',
      email: 'rahul.verma@smartclassroom.dev',
      department: 'ECE',
      section: 'ECE-7A',
      semester: 7,
      cgpa: 3.91,
      overallAttendance: 98.0,
      todayStatus: 'PRESENT',
      checkinTime: '08:42 AM',
      checkinMethod: 'QR Camera Scan',
      absentDays: 1,
      contactNumber: '+91 98406 78901',
    },
    {
      id: 'stu-7',
      rollNumber: '2024-ME-019',
      name: 'Sanjay Kumar',
      email: 'sanjay.kumar@smartclassroom.dev',
      department: 'MECH',
      section: 'ME-5B',
      semester: 5,
      cgpa: 3.50,
      overallAttendance: 88.4,
      todayStatus: 'LATE',
      checkinTime: '09:12 AM',
      checkinMethod: 'Manual Override',
      absentDays: 5,
      contactNumber: '+91 98407 89012',
    },
  ]);

  // Filter Logic
  const filteredStudents = students.filter((stu) => {
    const matchesDept = selectedDept === 'ALL' || stu.department === selectedDept;
    const matchesSec = selectedSection === 'ALL' || stu.section === selectedSection;
    const matchesStatus =
      selectedStatus === 'ALL'
        ? true
        : selectedStatus === 'LOW_ATTENDANCE'
        ? stu.overallAttendance < 75
        : stu.todayStatus === selectedStatus;
    const matchesQuery =
      stu.name.toLowerCase().includes(searchQuery.toLowerCase()) ||
      stu.rollNumber.toLowerCase().includes(searchQuery.toLowerCase()) ||
      stu.email.toLowerCase().includes(searchQuery.toLowerCase());

    return matchesDept && matchesSec && matchesStatus && matchesQuery;
  });

  // Analytics Metrics
  const totalCount = students.length;
  const presentCount = students.filter((s) => s.todayStatus === 'PRESENT' || s.todayStatus === 'LATE').length;
  const absentCount = students.filter((s) => s.todayStatus === 'ABSENT').length;
  const lowAttendanceCount = students.filter((s) => s.overallAttendance < 75).length;
  const presentPercentage = ((presentCount / totalCount) * 100).toFixed(1);

  // Manual Attendance Toggle (Present vs Absent)
  const handleToggleAttendance = (studentId: string) => {
    setStudents((prev) =>
      prev.map((stu) => {
        if (stu.id === studentId) {
          const newStatus = stu.todayStatus === 'PRESENT' ? 'ABSENT' : 'PRESENT';
          dispatch(
            addToast({
              message: `Attendance for ${stu.name} (${stu.rollNumber}) updated to ${newStatus}.`,
              type: newStatus === 'PRESENT' ? 'success' : 'warning',
            })
          );
          return {
            ...stu,
            todayStatus: newStatus,
            checkinTime: newStatus === 'PRESENT' ? new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }) : undefined,
            checkinMethod: newStatus === 'PRESENT' ? 'Manual Override (Faculty/Admin)' : undefined,
          };
        }
        return stu;
      })
    );
  };

  // Send Warning Alert for Low Attendance
  const handleSendWarning = (student: StudentRecord) => {
    dispatch(
      addToast({
        message: `Official Attendance Defaulter Warning sent to ${student.name} (${student.email})!`,
        type: 'error',
      })
    );
  };

  return (
    <div className="space-y-6">
      {/* Top Banner Header */}
      <div className="flex flex-col lg:flex-row lg:items-center justify-between gap-4 bg-slate-900/90 p-6 rounded-3xl border border-slate-800 shadow-xl">
        <div>
          <div className="flex flex-wrap items-center gap-2 mb-1">
            <Badge variant="purple">Institutional Roster Console</Badge>
            <span className="text-xs text-slate-400 font-mono">Real-Time Daily Attendance • Fall 2026</span>
          </div>
          <h1 className="text-xl font-extrabold text-white tracking-tight">
            Department & Class-Wise Attendance Monitoring
          </h1>
          <p className="text-xs text-slate-400">
            Monitor real-time present & absent student rosters across all departments, track defaulters (&lt; 75%), view profiles, and manage manual overrides.
          </p>
        </div>

        <div className="flex items-center gap-2">
          <Button variant="outline" size="sm" leftIcon={<Printer className="w-3.5 h-3.5" />} onClick={() => window.print()}>
            Print Roster
          </Button>
          <Button
            variant="outline"
            size="sm"
            leftIcon={<Download className="w-3.5 h-3.5" />}
            onClick={() => {
              dispatch(addToast({ message: 'Generating Department Attendance Excel / PDF report...', type: 'info' }));
              setTimeout(() => {
                dispatch(addToast({ message: 'Attendance report exported successfully!', type: 'success' }));
              }, 600);
            }}
          >
            Export Report
          </Button>
        </div>
      </div>

      {/* Summary KPI Cards */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Total Enrolled</span>
            <Users className="w-4 h-4 text-indigo-400" />
          </div>
          <div className="text-2xl font-extrabold text-white">{totalCount} Students</div>
          <p className="text-xs text-slate-400 mt-1">Across 4 Departments</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Present Today</span>
            <CheckCircle2 className="w-4 h-4 text-emerald-400" />
          </div>
          <div className="text-2xl font-extrabold text-emerald-400">
            {presentCount} <span className="text-xs text-emerald-300 font-normal">({presentPercentage}%)</span>
          </div>
          <p className="text-xs text-emerald-400 mt-1">Verified via QR & Passcode</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Absent Today</span>
            <XCircle className="w-4 h-4 text-rose-400" />
          </div>
          <div className="text-2xl font-extrabold text-rose-400">{absentCount} Students</div>
          <p className="text-xs text-rose-400 mt-1">Requires follow-up</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Low Attendance (&lt; 75%)</span>
            <AlertTriangle className="w-4 h-4 text-amber-400" />
          </div>
          <div className="text-2xl font-extrabold text-amber-400">{lowAttendanceCount} Defaulters</div>
          <p className="text-xs text-amber-300 mt-1">Shortage warning alerts active</p>
        </Card>
      </div>

      {/* Comprehensive Filter Controls */}
      <Card>
        <CardContent className="p-4 space-y-3">
          <div className="flex flex-wrap items-center justify-between gap-3">
            {/* Search Input */}
            <div className="relative flex-1 min-w-[240px]">
              <Search className="w-4 h-4 absolute left-3 top-2.5 text-slate-500" />
              <input
                type="text"
                placeholder="Search student name, roll number, or email..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                className="w-full pl-9 pr-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs text-slate-200 focus:outline-none focus:ring-1 focus:ring-indigo-500 font-mono"
              />
            </div>

            {/* Department Filter */}
            <div className="flex items-center gap-2">
              <span className="text-xs font-bold text-slate-400 font-mono flex items-center gap-1">
                <Building2 className="w-3.5 h-3.5 text-indigo-400" /> Dept:
              </span>
              <select
                value={selectedDept}
                onChange={(e) => setSelectedDept(e.target.value)}
                className="px-3 py-1.5 bg-slate-950 border border-slate-800 rounded-xl text-xs font-semibold text-slate-200 focus:outline-none focus:ring-1 focus:ring-indigo-500 font-mono"
              >
                <option value="ALL">All Departments</option>
                <option value="CS">Computer Science (CS)</option>
                <option value="IT">Information Tech (IT)</option>
                <option value="ECE">Electronics (ECE)</option>
                <option value="MECH">Mechanical (MECH)</option>
              </select>
            </div>

            {/* Class Section Filter */}
            <div className="flex items-center gap-2">
              <span className="text-xs font-bold text-slate-400 font-mono">Class Section:</span>
              <select
                value={selectedSection}
                onChange={(e) => setSelectedSection(e.target.value)}
                className="px-3 py-1.5 bg-slate-950 border border-slate-800 rounded-xl text-xs font-semibold text-slate-200 focus:outline-none focus:ring-1 focus:ring-indigo-500 font-mono"
              >
                <option value="ALL">All Sections</option>
                <option value="CS-5A">B.Tech CS-5A</option>
                <option value="IT-3A">B.Tech IT-3A</option>
                <option value="ECE-7A">B.Tech ECE-7A</option>
                <option value="ME-5B">B.Tech ME-5B</option>
              </select>
            </div>

            {/* Attendance Status Filter */}
            <div className="flex items-center gap-2">
              <span className="text-xs font-bold text-slate-400 font-mono">Status:</span>
              <select
                value={selectedStatus}
                onChange={(e) => setSelectedStatus(e.target.value)}
                className="px-3 py-1.5 bg-slate-950 border border-slate-800 rounded-xl text-xs font-semibold text-slate-200 focus:outline-none focus:ring-1 focus:ring-indigo-500 font-mono"
              >
                <option value="ALL">All Statuses</option>
                <option value="PRESENT">Present Only</option>
                <option value="ABSENT">Absent Only</option>
                <option value="LATE">Late Arrivals</option>
                <option value="LOW_ATTENDANCE">Low Attendance (&lt; 75%)</option>
              </select>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Main Student Attendance Roster Table */}
      <Card className="overflow-hidden">
        <CardHeader className="flex flex-row items-center justify-between">
          <div>
            <CardTitle>Daily Student Attendance Roster</CardTitle>
            <CardDescription>
              Showing {filteredStudents.length} student records for {selectedDate} • Click student to inspect full profile & attendance log
            </CardDescription>
          </div>
          <Badge variant="success" pulse>
            Live Attendance Sync Active
          </Badge>
        </CardHeader>
        <CardContent className="p-0 overflow-x-auto">
          <table className="w-full border-collapse text-left text-xs min-w-[900px]">
            <thead>
              <tr className="bg-slate-950/90 border-b border-slate-800 text-slate-400 font-semibold uppercase">
                <th className="p-3.5">Student Details</th>
                <th className="p-3.5">Department & Class</th>
                <th className="p-3.5">Today's Status</th>
                <th className="p-3.5">Overall Attendance</th>
                <th className="p-3.5 text-center">Actions & Profile</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60">
              {filteredStudents.map((stu) => (
                <tr key={stu.id} className="hover:bg-slate-900/40 transition-colors">
                  {/* Student Details */}
                  <td className="p-3.5">
                    <div className="flex items-center gap-3">
                      <div className="w-8 h-8 rounded-xl bg-gradient-to-br from-indigo-600 to-purple-600 flex items-center justify-center font-bold text-white text-xs shadow-md">
                        {stu.name[0]}
                      </div>
                      <div>
                        <h4 className="font-bold text-white text-xs flex items-center gap-1.5">
                          <span>{stu.name}</span>
                          {stu.overallAttendance < 75 && (
                            <span className="px-1.5 py-0.5 bg-rose-500/20 text-rose-400 text-[9px] font-bold rounded border border-rose-500/30">
                              Low %
                            </span>
                          )}
                        </h4>
                        <div className="flex items-center gap-2 text-[10px] text-slate-400 font-mono mt-0.5">
                          <span>Roll #: {stu.rollNumber}</span>
                          <span>•</span>
                          <span>{stu.email}</span>
                        </div>
                      </div>
                    </div>
                  </td>

                  {/* Department & Section */}
                  <td className="p-3.5">
                    <div className="space-y-0.5">
                      <Badge variant="purple" className="font-mono">
                        Dept: {stu.department}
                      </Badge>
                      <p className="text-[11px] font-semibold text-slate-300">{stu.section} (Sem {stu.semester})</p>
                    </div>
                  </td>

                  {/* Today's Status */}
                  <td className="p-3.5">
                    {stu.todayStatus === 'PRESENT' && (
                      <div className="space-y-0.5">
                        <Badge variant="success" className="flex items-center gap-1 w-fit">
                          <CheckCircle2 className="w-3 h-3 text-emerald-300" /> Present
                        </Badge>
                        <p className="text-[10px] text-slate-400 font-mono">
                          {stu.checkinTime} • {stu.checkinMethod}
                        </p>
                      </div>
                    )}
                    {stu.todayStatus === 'ABSENT' && (
                      <div className="space-y-0.5">
                        <Badge variant="danger" className="flex items-center gap-1 w-fit">
                          <XCircle className="w-3 h-3 text-rose-300" /> Absent Today
                        </Badge>
                        <p className="text-[10px] text-rose-400/80 font-mono">
                          {stu.absentDays} total absent sessions
                        </p>
                      </div>
                    )}
                    {stu.todayStatus === 'LATE' && (
                      <div className="space-y-0.5">
                        <Badge variant="warning" className="flex items-center gap-1 w-fit">
                          <Clock className="w-3 h-3 text-amber-300" /> Late Arrival
                        </Badge>
                        <p className="text-[10px] text-amber-300/80 font-mono">{stu.checkinTime}</p>
                      </div>
                    )}
                  </td>

                  {/* Overall Attendance */}
                  <td className="p-3.5 min-w-[150px]">
                    <div className="space-y-1.5">
                      <div className="flex items-center justify-between text-[11px]">
                        <span className={`font-bold font-mono ${stu.overallAttendance >= 75 ? 'text-emerald-400' : 'text-rose-400'}`}>
                          {stu.overallAttendance.toFixed(1)}%
                        </span>
                        <span className="text-[10px] text-slate-400">{stu.cgpa} CGPA</span>
                      </div>
                      <div className="w-full h-1.5 bg-slate-950 rounded-full overflow-hidden border border-slate-800">
                        <div
                          className={`h-full rounded-full transition-all ${
                            stu.overallAttendance >= 85
                              ? 'bg-emerald-500'
                              : stu.overallAttendance >= 75
                              ? 'bg-indigo-500'
                              : 'bg-rose-500'
                          }`}
                          style={{ width: `${stu.overallAttendance}%` }}
                        />
                      </div>
                    </div>
                  </td>

                  {/* Actions & Profile Inspection */}
                  <td className="p-3.5 text-center">
                    <div className="flex items-center justify-center gap-1.5">
                      {/* View Profile */}
                      <Button
                        size="sm"
                        variant="outline"
                        leftIcon={<Eye className="w-3.5 h-3.5 text-indigo-400" />}
                        onClick={() => {
                          setSelectedStudent(stu);
                          setIsProfileModalOpen(true);
                        }}
                      >
                        Profile & History
                      </Button>

                      {/* Manual Attendance Toggle */}
                      <Button
                        size="sm"
                        variant={stu.todayStatus === 'PRESENT' ? 'secondary' : 'primary'}
                        onClick={() => handleToggleAttendance(stu.id)}
                        title="Toggle Present / Absent override"
                      >
                        {stu.todayStatus === 'PRESENT' ? 'Mark Absent' : 'Mark Present'}
                      </Button>

                      {/* Send Warning if Low Attendance */}
                      {stu.overallAttendance < 75 && (
                        <Button
                          size="sm"
                          variant="danger"
                          onClick={() => handleSendWarning(stu)}
                          title="Send shortage alert warning to student"
                        >
                          <Bell className="w-3.5 h-3.5 text-rose-300" />
                        </Button>
                      )}
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </CardContent>
      </Card>

      {/* Student Profile & Attendance History Detail Modal */}
      {selectedStudent && (
        <Modal
          isOpen={isProfileModalOpen}
          onClose={() => setIsProfileModalOpen(false)}
          title={`Student Detailed Profile & Attendance Monitor (${selectedStudent.name})`}
        >
          <div className="space-y-4">
            {/* Header Badge Card */}
            <div className="flex items-center gap-4 p-4 rounded-2xl bg-slate-950 border border-slate-800">
              <div className="w-12 h-12 rounded-2xl bg-gradient-to-br from-indigo-600 to-purple-600 flex items-center justify-center font-bold text-white text-lg shadow-lg">
                {selectedStudent.name[0]}
              </div>
              <div className="space-y-1">
                <h3 className="text-base font-extrabold text-white flex items-center gap-2">
                  <span>{selectedStudent.name}</span>
                  <Badge variant={selectedStudent.overallAttendance >= 75 ? 'success' : 'danger'}>
                    {selectedStudent.overallAttendance.toFixed(1)}% Attendance
                  </Badge>
                </h3>
                <div className="flex items-center gap-3 text-xs text-slate-400 font-mono">
                  <span>Roll #: {selectedStudent.rollNumber}</span>
                  <span>•</span>
                  <span>Dept: {selectedStudent.department} ({selectedStudent.section})</span>
                  <span>•</span>
                  <span>CGPA: {selectedStudent.cgpa}</span>
                </div>
              </div>
            </div>

            {/* Quick Metrics Grid */}
            <div className="grid grid-cols-3 gap-3 text-center">
              <div className="p-3 bg-slate-950/70 border border-slate-800 rounded-xl">
                <span className="text-[10px] text-slate-400 uppercase font-bold block">Contact</span>
                <span className="text-xs font-bold text-slate-200 font-mono">{selectedStudent.contactNumber}</span>
              </div>
              <div className="p-3 bg-slate-950/70 border border-slate-800 rounded-xl">
                <span className="text-[10px] text-slate-400 uppercase font-bold block">Total Absences</span>
                <span className="text-xs font-bold text-rose-400 font-mono">{selectedStudent.absentDays} Days</span>
              </div>
              <div className="p-3 bg-slate-950/70 border border-slate-800 rounded-xl">
                <span className="text-[10px] text-slate-400 uppercase font-bold block">Academic Standing</span>
                <span className="text-xs font-bold text-emerald-400">Eligible for Exams</span>
              </div>
            </div>

            {/* Recent Course Attendance Breakdown */}
            <div className="space-y-2">
              <h4 className="text-xs font-bold text-slate-300 uppercase tracking-wider font-mono flex items-center gap-1.5">
                <BookOpen className="w-3.5 h-3.5 text-indigo-400" /> Subject-Wise Attendance Breakdown:
              </h4>
              <div className="space-y-2">
                {[
                  { course: 'CS-301 Database Management Systems', faculty: 'Dr. Sarah Jenkins', att: 94.2 },
                  { course: 'CS-302 Design & Analysis of Algorithms', faculty: 'Prof. Alan Vance', att: 90.0 },
                  { course: 'CS-303 DBMS Laboratory', faculty: 'Dr. Sarah Jenkins', att: 96.0 },
                  { course: 'CS-304 Computer Networks', faculty: 'Dr. Robert Hill', att: 88.5 },
                ].map((item, idx) => (
                  <div key={idx} className="p-3 bg-slate-950/80 border border-slate-800/80 rounded-xl flex items-center justify-between text-xs">
                    <div>
                      <span className="font-bold text-white">{item.course}</span>
                      <p className="text-[10px] text-slate-400">{item.faculty}</p>
                    </div>
                    <Badge variant={item.att >= 75 ? 'success' : 'danger'} className="font-mono">
                      {item.att}%
                    </Badge>
                  </div>
                ))}
              </div>
            </div>

            {/* Actions */}
            <div className="flex items-center justify-end gap-2 pt-2 border-t border-slate-800">
              <Button variant="outline" size="sm" onClick={() => setIsProfileModalOpen(false)}>
                Close
              </Button>
              <Button
                size="sm"
                leftIcon={<Bell className="w-3.5 h-3.5 text-white" />}
                onClick={() => {
                  handleSendWarning(selectedStudent);
                  setIsProfileModalOpen(false);
                }}
              >
                Dispatch Warning Notification
              </Button>
            </div>
          </div>
        </Modal>
      )}
    </div>
  );
};
