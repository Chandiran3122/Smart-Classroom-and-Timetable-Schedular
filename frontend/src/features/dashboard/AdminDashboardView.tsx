import React, { useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { setGaModalOpen, setConflictModalOpen } from '../../store/slices/timetableSlice';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Select } from '../../components/ui/Select';
import { addToast } from '../../store/slices/notificationSlice';
import {
  Users,
  Building2,
  Activity,
  Zap,
  AlertTriangle,
  TrendingUp,
  ShieldCheck,
  Search,
  Mail,
  Phone,
  GraduationCap,
  Briefcase,
  UserPlus
} from 'lucide-react';

import { ResponsiveContainer, AreaChart, Area, XAxis, YAxis, Tooltip, BarChart, Bar } from 'recharts';

interface FacultyMember {
  id: string;
  empCode: string;
  name: string;
  department: string;
  designation: string;
  email: string;
  phone: string;
  subjects: string[];
  workloadHours: number;
  status: 'ACTIVE' | 'ON_LEAVE';
}

interface StudentMember {
  id: string;
  rollNumber: string;
  name: string;
  department: string;
  semester: string;
  section: string;
  email: string;
  phone: string;
  cgpa: number;
  attendancePercent: number;
  status: 'ACTIVE' | 'WARNING';
}

export const AdminDashboardView: React.FC = () => {
  const dispatch = useAppDispatch();
  const { firstName, lastName } = useAppSelector((state) => state.auth);

  // Active Main Tab on Admin Console
  const [activeTab, setActiveTab] = useState<'TELEMETRY' | 'FACULTY' | 'STUDENTS'>('TELEMETRY');

  // Search & Filter States
  const [facultySearch, setFacultySearch] = useState('');
  const [facultyDeptFilter, setFacultyDeptFilter] = useState('ALL');

  const [studentSearch, setStudentSearch] = useState('');
  const [studentDeptFilter, setStudentDeptFilter] = useState('ALL');

  // Modal States
  const [isAddFacultyModalOpen, setIsAddFacultyModalOpen] = useState(false);
  const [isAddStudentModalOpen, setIsAddStudentModalOpen] = useState(false);

  // New Faculty Form State
  const [newFacCode, setNewFacCode] = useState('');
  const [newFacName, setNewFacName] = useState('');
  const [newFacDept, setNewFacDept] = useState('Computer Science & Engineering');
  const [newFacDesignation, setNewFacDesignation] = useState('Assistant Professor');
  const [newFacEmail, setNewFacEmail] = useState('');
  const [newFacPhone, setNewFacPhone] = useState('');
  const [newFacSubjects, setNewFacSubjects] = useState('CS601, CS603');

  // New Student Form State
  const [newStuRoll, setNewStuRoll] = useState('');
  const [newStuName, setNewStuName] = useState('');
  const [newStuDept, setNewStuDept] = useState('Computer Science & Engineering');
  const [newStuSem, setNewStuSem] = useState('Semester 6');
  const [newStuSec, setNewStuSec] = useState('CS-6A');
  const [newStuEmail, setNewStuEmail] = useState('');
  const [newStuPhone, setNewStuPhone] = useState('');
  const [newStuCgpa, setNewStuCgpa] = useState('3.75');

  // Initial Faculty Roster Data
  const [facultyList, setFacultyList] = useState<FacultyMember[]>([
    {
      id: 'fac-1',
      empCode: 'EMP-FAC-101',
      name: 'Dr. Sarah Jenkins',
      department: 'Computer Science & Engineering',
      designation: 'Senior Professor',
      email: 'sarah.jenkins@institution.edu',
      phone: '+1 (555) 234-5678',
      subjects: ['CS601: Algorithms', 'CS603: Artificial Intelligence'],
      workloadHours: 18,
      status: 'ACTIVE',
    },
    {
      id: 'fac-2',
      empCode: 'EMP-FAC-102',
      name: 'Prof. Alan Vance',
      department: 'Computer Science & Engineering',
      designation: 'Associate Professor',
      email: 'alan.vance@institution.edu',
      phone: '+1 (555) 345-6789',
      subjects: ['CS402: Cloud Architecture', 'CS401: Deep Learning'],
      workloadHours: 16,
      status: 'ACTIVE',
    },
    {
      id: 'fac-3',
      empCode: 'EMP-FAC-103',
      name: 'Dr. Michael Chang',
      department: 'Information Technology',
      designation: 'Assistant Professor',
      email: 'michael.chang@institution.edu',
      phone: '+1 (555) 456-7890',
      subjects: ['IT501: Web Engineering', 'IT504: Computer Networks'],
      workloadHours: 20,
      status: 'ACTIVE',
    },
    {
      id: 'fac-4',
      empCode: 'EMP-FAC-104',
      name: 'Dr. Robert Hill',
      department: 'Electronics & Communication',
      designation: 'Professor',
      email: 'robert.hill@institution.edu',
      phone: '+1 (555) 567-8901',
      subjects: ['EC301: Digital Signal Processing', 'EC305: Microcontrollers'],
      workloadHours: 15,
      status: 'ACTIVE',
    },
    {
      id: 'fac-5',
      empCode: 'EMP-FAC-105',
      name: 'Dr. Emily Watson',
      department: 'Mechanical Engineering',
      designation: 'Associate Professor',
      email: 'emily.watson@institution.edu',
      phone: '+1 (555) 678-9012',
      subjects: ['ME401: Thermodynamics', 'ME405: Fluid Mechanics'],
      workloadHours: 17,
      status: 'ACTIVE',
    },
  ]);

  // Initial Department-Wise Student Roster Data
  const [studentList, setStudentList] = useState<StudentMember[]>([
    {
      id: 'stu-1',
      rollNumber: '2024-CS-089',
      name: 'Velan S',
      department: 'Computer Science & Engineering',
      semester: 'Semester 6',
      section: 'CS-6A',
      email: 'velan.s@student.edu',
      phone: '+1 (555) 111-2222',
      cgpa: 3.88,
      attendancePercent: 96.5,
      status: 'ACTIVE',
    },
    {
      id: 'stu-2',
      rollNumber: '2024-CS-042',
      name: 'Alex Mercer',
      department: 'Computer Science & Engineering',
      semester: 'Semester 6',
      section: 'CS-6A',
      email: 'alex.mercer@student.edu',
      phone: '+1 (555) 222-3333',
      cgpa: 3.65,
      attendancePercent: 92.0,
      status: 'ACTIVE',
    },
    {
      id: 'stu-3',
      rollNumber: '2024-CS-112',
      name: 'Rohan Gupta',
      department: 'Computer Science & Engineering',
      semester: 'Semester 6',
      section: 'CS-6B',
      email: 'rohan.gupta@student.edu',
      phone: '+1 (555) 333-4444',
      cgpa: 3.91,
      attendancePercent: 98.0,
      status: 'ACTIVE',
    },
    {
      id: 'stu-4',
      rollNumber: '2024-IT-104',
      name: 'Priya Sharma',
      department: 'Information Technology',
      semester: 'Semester 4',
      section: 'IT-4A',
      email: 'priya.sharma@student.edu',
      phone: '+1 (555) 444-5555',
      cgpa: 3.42,
      attendancePercent: 88.5,
      status: 'ACTIVE',
    },
    {
      id: 'stu-5',
      rollNumber: '2024-ECE-015',
      name: 'David Miller',
      department: 'Electronics & Communication',
      semester: 'Semester 6',
      section: 'EC-6B',
      email: 'david.miller@student.edu',
      phone: '+1 (555) 555-6666',
      cgpa: 3.78,
      attendancePercent: 94.0,
      status: 'ACTIVE',
    },
    {
      id: 'stu-6',
      rollNumber: '2024-ME-088',
      name: 'Ananya Roy',
      department: 'Mechanical Engineering',
      semester: 'Semester 4',
      section: 'ME-4A',
      email: 'ananya.roy@student.edu',
      phone: '+1 (555) 666-7777',
      cgpa: 3.25,
      attendancePercent: 91.2,
      status: 'ACTIVE',
    },
  ]);

  const utilizationData = [
    { name: 'Mon', utilization: 90 },
    { name: 'Tue', utilization: 85 },
    { name: 'Wed', utilization: 88 },
    { name: 'Thu', utilization: 92 },
    { name: 'Fri', utilization: 78 },
  ];

  const conflictHistoryData = [
    { generation: 'Gen 10', hard: 14, soft: 28 },
    { generation: 'Gen 50', hard: 5, soft: 12 },
    { generation: 'Gen 100', hard: 1, soft: 4 },
    { generation: 'Gen 150', hard: 0, soft: 2 },
    { generation: 'Gen 200', hard: 0, soft: 0 },
  ];

  const displayName = `${firstName || 'Admin'} ${lastName || ''}`.trim();

  // Filtered Faculty Members
  const filteredFaculty = facultyList.filter((fac) => {
    const matchesSearch =
      fac.name.toLowerCase().includes(facultySearch.toLowerCase()) ||
      fac.empCode.toLowerCase().includes(facultySearch.toLowerCase()) ||
      fac.email.toLowerCase().includes(facultySearch.toLowerCase());
    const matchesDept = facultyDeptFilter === 'ALL' || fac.department === facultyDeptFilter;
    return matchesSearch && matchesDept;
  });

  // Filtered Student Members
  const filteredStudents = studentList.filter((stu) => {
    const matchesSearch =
      stu.name.toLowerCase().includes(studentSearch.toLowerCase()) ||
      stu.rollNumber.toLowerCase().includes(studentSearch.toLowerCase()) ||
      stu.email.toLowerCase().includes(studentSearch.toLowerCase());
    const matchesDept = studentDeptFilter === 'ALL' || stu.department === studentDeptFilter;
    return matchesSearch && matchesDept;
  });

  // Action: Add New Faculty Member
  const handleAddFaculty = (e: React.FormEvent) => {
    e.preventDefault();
    if (!newFacName || !newFacCode) return;

    const newFaculty: FacultyMember = {
      id: `fac-${Date.now()}`,
      empCode: newFacCode,
      name: newFacName,
      department: newFacDept,
      designation: newFacDesignation,
      email: newFacEmail || `${newFacName.toLowerCase().replace(/\s+/g, '.')}@institution.edu`,
      phone: newFacPhone || '+1 (555) 999-0000',
      subjects: newFacSubjects.split(',').map((s) => s.trim()),
      workloadHours: 18,
      status: 'ACTIVE',
    };

    setFacultyList((prev) => [newFaculty, ...prev]);
    dispatch(addToast({ message: `Faculty member ${newFacName} (${newFacCode}) registered successfully!`, type: 'success' }));
    setIsAddFacultyModalOpen(false);
    setNewFacCode('');
    setNewFacName('');
    setNewFacEmail('');
    setNewFacPhone('');
  };

  // Action: Add New Student Member
  const handleAddStudent = (e: React.FormEvent) => {
    e.preventDefault();
    if (!newStuName || !newStuRoll) return;

    const newStudent: StudentMember = {
      id: `stu-${Date.now()}`,
      rollNumber: newStuRoll,
      name: newStuName,
      department: newStuDept,
      semester: newStuSem,
      section: newStuSec,
      email: newStuEmail || `${newStuName.toLowerCase().replace(/\s+/g, '.')}@student.edu`,
      phone: newStuPhone || '+1 (555) 888-0000',
      cgpa: parseFloat(newStuCgpa) || 3.5,
      attendancePercent: 95.0,
      status: 'ACTIVE',
    };

    setStudentList((prev) => [newStudent, ...prev]);
    dispatch(addToast({ message: `Student member ${newStuName} (${newStuRoll}) registered successfully to ${newStuDept}!`, type: 'success' }));
    setIsAddStudentModalOpen(false);
    setNewStuRoll('');
    setNewStuName('');
    setNewStuEmail('');
    setNewStuPhone('');
  };

  return (
    <div className="space-y-6">
      {/* Top Banner Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 bg-gradient-to-r from-indigo-950/80 via-slate-900 to-purple-950/50 p-6 rounded-3xl border border-indigo-500/20 shadow-2xl">
        <div className="space-y-1">
          <div className="flex items-center gap-2">
            <Badge variant="purple" pulse>
              Institutional Master Control Panel
            </Badge>
            <span className="text-xs text-slate-400 font-mono">Tenant: Main Academic Campus</span>
          </div>
          <h1 className="text-xl font-extrabold text-white tracking-tight">Welcome back, {displayName}</h1>
          <p className="text-xs text-slate-300">
            Manage institutional faculty members, department-wise student rosters, smart timetables, and AI optimization rules.
          </p>
        </div>

        <div className="flex items-center gap-2">
          <Button
            variant="outline"
            leftIcon={<AlertTriangle className="w-4 h-4 text-amber-400" />}
            onClick={() => dispatch(setConflictModalOpen(true))}
          >
            Conflicts (0)
          </Button>
          <Button
            leftIcon={<Zap className="w-4 h-4 text-yellow-300" />}
            onClick={() => dispatch(setGaModalOpen(true))}
          >
            Trigger GA Optimizer
          </Button>
        </div>
      </div>

      {/* Main Console Navigation Tabs */}
      <div className="flex flex-wrap items-center justify-between gap-3 bg-slate-900/80 p-2 rounded-2xl border border-slate-800">
        <div className="flex flex-wrap items-center gap-2">
          <button
            onClick={() => setActiveTab('TELEMETRY')}
            className={`flex items-center gap-2 px-4 py-2 rounded-xl text-xs font-bold transition-all ${
              activeTab === 'TELEMETRY'
                ? 'bg-gradient-to-r from-indigo-600 to-purple-600 text-white shadow-lg shadow-indigo-500/20'
                : 'text-slate-400 hover:text-white hover:bg-slate-800'
            }`}
          >
            <Activity className="w-4 h-4" />
            Overview & Telemetry
          </button>

          <button
            onClick={() => setActiveTab('FACULTY')}
            className={`flex items-center gap-2 px-4 py-2 rounded-xl text-xs font-bold transition-all ${
              activeTab === 'FACULTY'
                ? 'bg-gradient-to-r from-indigo-600 to-purple-600 text-white shadow-lg shadow-indigo-500/20'
                : 'text-slate-400 hover:text-white hover:bg-slate-800'
            }`}
          >
            <Briefcase className="w-4 h-4 text-purple-400" />
            Faculty Members ({facultyList.length})
          </button>

          <button
            onClick={() => setActiveTab('STUDENTS')}
            className={`flex items-center gap-2 px-4 py-2 rounded-xl text-xs font-bold transition-all ${
              activeTab === 'STUDENTS'
                ? 'bg-gradient-to-r from-indigo-600 to-purple-600 text-white shadow-lg shadow-indigo-500/20'
                : 'text-slate-400 hover:text-white hover:bg-slate-800'
            }`}
          >
            <GraduationCap className="w-4 h-4 text-emerald-400" />
            Department-Wise Students ({studentList.length})
          </button>
        </div>

        {/* Tab-Specific Quick Add Actions */}
        {activeTab === 'FACULTY' && (
          <Button
            size="sm"
            leftIcon={<UserPlus className="w-4 h-4 text-white" />}
            onClick={() => setIsAddFacultyModalOpen(true)}
          >
            Add New Faculty
          </Button>
        )}

        {activeTab === 'STUDENTS' && (
          <Button
            size="sm"
            leftIcon={<UserPlus className="w-4 h-4 text-white" />}
            onClick={() => setIsAddStudentModalOpen(true)}
          >
            Add New Student
          </Button>
        )}
      </div>

      {/* KPI Cards Summary Grid */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
        <Card hoverEffect variant="glass">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-semibold uppercase tracking-wider">Department Enrolled Students</span>
            <div className="p-2 bg-indigo-500/10 rounded-xl text-indigo-400 border border-indigo-500/20">
              <GraduationCap className="w-4 h-4" />
            </div>
          </div>
          <div className="text-2xl font-extrabold text-white">{studentList.length} Students</div>
          <div className="flex items-center gap-1 mt-1 text-xs text-emerald-400 font-medium">
            <TrendingUp className="w-3.5 h-3.5" />
            <span>Across 4 Academic Departments</span>
          </div>
        </Card>

        <Card hoverEffect variant="glass">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-semibold uppercase tracking-wider">Registered Faculty Members</span>
            <div className="p-2 bg-purple-500/10 rounded-xl text-purple-400 border border-purple-500/20">
              <Users className="w-4 h-4" />
            </div>
          </div>
          <div className="text-2xl font-extrabold text-white">{facultyList.length} Faculty</div>
          <div className="flex items-center gap-1 mt-1 text-xs text-slate-400 font-medium">
            <span>100% Workload Allocated</span>
          </div>
        </Card>

        <Card hoverEffect variant="glass">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-semibold uppercase tracking-wider">Classroom Utilization</span>
            <div className="p-2 bg-emerald-500/10 rounded-xl text-emerald-400 border border-emerald-500/20">
              <Building2 className="w-4 h-4" />
            </div>
          </div>
          <div className="text-2xl font-extrabold text-white">86.4%</div>
          <div className="flex items-center gap-1 mt-1 text-xs text-emerald-400 font-medium">
            <span>+28.5% asset efficiency</span>
          </div>
        </Card>

        <Card hoverEffect variant="glass">
          <div className="flex items-center justify-between text-slate-400 mb-2">
            <span className="text-xs font-semibold uppercase tracking-wider">Hard Conflict Rate</span>
            <div className="p-2 bg-sky-500/10 rounded-xl text-sky-400 border border-sky-500/20">
              <ShieldCheck className="w-4 h-4" />
            </div>
          </div>
          <div className="text-2xl font-extrabold text-white">0.0%</div>
          <div className="flex items-center gap-1 mt-1 text-xs text-emerald-400 font-medium">
            <span>Zero schedule collisions</span>
          </div>
        </Card>
      </div>

      {/* TAB 1: OVERVIEW & TELEMETRY */}
      {activeTab === 'TELEMETRY' && (
        <div className="space-y-6">
          <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
            <Card>
              <CardHeader>
                <div>
                  <CardTitle>Classroom & Lab Utilization</CardTitle>
                  <CardDescription>Weekly percentage of physical room capacity occupied</CardDescription>
                </div>
                <Badge variant="info">Live Telemetry</Badge>
              </CardHeader>
              <CardContent className="h-64">
                <ResponsiveContainer width="100%" height="100%">
                  <AreaChart data={utilizationData}>
                    <defs>
                      <linearGradient id="utilGrad" x1="0" y1="0" x2="0" y2="1">
                        <stop offset="5%" stopColor="#6366f1" stopOpacity={0.4} />
                        <stop offset="95%" stopColor="#6366f1" stopOpacity={0} />
                      </linearGradient>
                    </defs>
                    <XAxis dataKey="name" stroke="#64748b" fontSize={12} />
                    <YAxis stroke="#64748b" fontSize={12} unit="%" />
                    <Tooltip contentStyle={{ backgroundColor: '#0f172a', borderColor: '#334155', borderRadius: '12px', color: '#fff' }} />
                    <Area type="monotone" dataKey="utilization" stroke="#6366f1" strokeWidth={3} fillOpacity={1} fill="url(#utilGrad)" />
                  </AreaChart>
                </ResponsiveContainer>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <div>
                  <CardTitle>GA Convergence Optimization</CardTitle>
                  <CardDescription>Hard & Soft constraint violations reduction across generations</CardDescription>
                </div>
                <Badge variant="success">Fitness: 0.998</Badge>
              </CardHeader>
              <CardContent className="h-64">
                <ResponsiveContainer width="100%" height="100%">
                  <BarChart data={conflictHistoryData}>
                    <XAxis dataKey="generation" stroke="#64748b" fontSize={12} />
                    <YAxis stroke="#64748b" fontSize={12} />
                    <Tooltip contentStyle={{ backgroundColor: '#0f172a', borderColor: '#334155', borderRadius: '12px', color: '#fff' }} />
                    <Bar dataKey="hard" fill="#f43f5e" name="Hard Conflicts" radius={[4, 4, 0, 0]} />
                    <Bar dataKey="soft" fill="#a855f7" name="Soft Conflicts" radius={[4, 4, 0, 0]} />
                  </BarChart>
                </ResponsiveContainer>
              </CardContent>
            </Card>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
            <Card className="md:col-span-2">
              <CardHeader>
                <CardTitle>Recent System Telemetry Events</CardTitle>
                <CardDescription>Audit logs and automatic timetable regeneration activities</CardDescription>
              </CardHeader>
              <CardContent className="space-y-3">
                {[
                  { title: 'GA Timetable Published', desc: 'Fall 2026 CS B.Tech Schedule published cleanly.', time: '10 mins ago', type: 'success' },
                  { title: 'Faculty Member Registered', desc: 'Dr. Sarah Jenkins added to Computer Science faculty roster.', time: '25 mins ago', type: 'info' },
                  { title: 'Student Roster Synchronized', desc: 'Department-wise student enrollments updated.', time: '1 hour ago', type: 'purple' },
                ].map((evt, idx) => (
                  <div key={idx} className="flex items-center justify-between p-3 rounded-xl bg-slate-950/60 border border-slate-800">
                    <div className="flex items-center gap-3">
                      <div className="p-2 bg-indigo-500/10 rounded-xl text-indigo-400">
                        <Activity className="w-4 h-4" />
                      </div>
                      <div>
                        <h5 className="text-xs font-bold text-white">{evt.title}</h5>
                        <p className="text-[11px] text-slate-400">{evt.desc}</p>
                      </div>
                    </div>
                    <span className="text-[10px] text-slate-500 font-mono">{evt.time}</span>
                  </div>
                ))}
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>Infrastructure Status</CardTitle>
                <CardDescription>Live database & Redis health</CardDescription>
              </CardHeader>
              <CardContent className="space-y-4">
                <div className="flex items-center justify-between text-xs">
                  <span className="text-slate-300 font-medium">MySQL Database</span>
                  <Badge variant="success">CONNECTED</Badge>
                </div>
                <div className="flex items-center justify-between text-xs">
                  <span className="text-slate-300 font-medium">Redis Token Blacklist</span>
                  <Badge variant="success">ACTIVE (0ms)</Badge>
                </div>
                <div className="flex items-center justify-between text-xs">
                  <span className="text-slate-300 font-medium">GA Multi-Thread Pool</span>
                  <Badge variant="info">8 Workers Idle</Badge>
                </div>
                <div className="flex items-center justify-between text-xs">
                  <span className="text-slate-300 font-medium">AI Copilot Engine</span>
                  <Badge variant="purple">READY</Badge>
                </div>
              </CardContent>
            </Card>
          </div>
        </div>
      )}

      {/* TAB 2: ALL FACULTY MEMBERS DIRECTORY */}
      {activeTab === 'FACULTY' && (
        <Card className="overflow-hidden">
          <CardHeader className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
            <div>
              <CardTitle>Institutional Faculty Members Directory</CardTitle>
              <CardDescription>View, manage, and register teaching faculty across all departments</CardDescription>
            </div>
            <div className="flex flex-wrap items-center gap-3">
              <Input
                placeholder="Search faculty by name or code..."
                value={facultySearch}
                onChange={(e) => setFacultySearch(e.target.value)}
                leftIcon={<Search className="w-4 h-4 text-slate-400" />}
                className="w-64"
              />

              <Select
                value={facultyDeptFilter}
                onChange={(e) => setFacultyDeptFilter(e.target.value)}
                options={[
                  { label: 'All Departments', value: 'ALL' },
                  { label: 'Computer Science & Engg', value: 'Computer Science & Engineering' },
                  { label: 'Information Technology', value: 'Information Technology' },
                  { label: 'Electronics & Comm', value: 'Electronics & Communication' },
                  { label: 'Mechanical Engineering', value: 'Mechanical Engineering' },
                ]}
              />
            </div>
          </CardHeader>
          <CardContent className="p-0 overflow-x-auto">
            <table className="w-full border-collapse text-left text-xs min-w-[900px]">
              <thead>
                <tr className="bg-slate-950/90 border-b border-slate-800 text-slate-400 font-semibold uppercase">
                  <th className="p-4">Faculty Member</th>
                  <th className="p-4">Department & Role</th>
                  <th className="p-4">Assigned Teaching Subjects</th>
                  <th className="p-4">Contact Info</th>
                  <th className="p-4 text-center">Weekly Workload</th>
                  <th className="p-4 text-center">Status</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60">
                {filteredFaculty.map((fac) => (
                  <tr key={fac.id} className="hover:bg-slate-900/40 transition-colors">
                    <td className="p-4">
                      <div className="font-bold text-white text-sm">{fac.name}</div>
                      <div className="text-[11px] font-mono text-indigo-400">{fac.empCode}</div>
                    </td>
                    <td className="p-4">
                      <div className="text-white font-medium">{fac.department}</div>
                      <div className="text-[11px] text-slate-400">{fac.designation}</div>
                    </td>
                    <td className="p-4">
                      <div className="flex flex-wrap gap-1">
                        {fac.subjects.map((sub, idx) => (
                          <span key={idx} className="bg-slate-800/80 text-indigo-300 text-[10px] px-2 py-0.5 rounded-full border border-slate-700">
                            {sub}
                          </span>
                        ))}
                      </div>
                    </td>
                    <td className="p-4 space-y-0.5">
                      <div className="flex items-center gap-1.5 text-slate-300">
                        <Mail className="w-3 h-3 text-slate-400" />
                        <span>{fac.email}</span>
                      </div>
                      <div className="flex items-center gap-1.5 text-slate-400">
                        <Phone className="w-3 h-3 text-slate-500" />
                        <span>{fac.phone}</span>
                      </div>
                    </td>
                    <td className="p-4 text-center font-mono font-bold text-purple-300">
                      {fac.workloadHours} hrs / wk
                    </td>
                    <td className="p-4 text-center">
                      <Badge variant={fac.status === 'ACTIVE' ? 'success' : 'warning'}>
                        {fac.status}
                      </Badge>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </CardContent>
        </Card>
      )}

      {/* TAB 3: DEPARTMENT-WISE STUDENT MEMBERS DIRECTORY */}
      {activeTab === 'STUDENTS' && (
        <Card className="overflow-hidden">
          <CardHeader className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
            <div>
              <CardTitle>Department-Wise Student Roster Directory</CardTitle>
              <CardDescription>Filter students by department, view academic performance, and enroll new students</CardDescription>
            </div>
            <div className="flex flex-wrap items-center gap-3">
              <Input
                placeholder="Search by student name or roll..."
                value={studentSearch}
                onChange={(e) => setStudentSearch(e.target.value)}
                leftIcon={<Search className="w-4 h-4 text-slate-400" />}
                className="w-64"
              />

              <Select
                value={studentDeptFilter}
                onChange={(e) => setStudentDeptFilter(e.target.value)}
                options={[
                  { label: 'All Departments', value: 'ALL' },
                  { label: 'Computer Science & Engg', value: 'Computer Science & Engineering' },
                  { label: 'Information Technology', value: 'Information Technology' },
                  { label: 'Electronics & Comm', value: 'Electronics & Communication' },
                  { label: 'Mechanical Engineering', value: 'Mechanical Engineering' },
                ]}
              />
            </div>
          </CardHeader>

          {/* Department Filter Pills Header */}
          <div className="flex items-center gap-2 px-6 pb-4 overflow-x-auto border-b border-slate-800/60">
            {[
              { label: 'All Departments', value: 'ALL' },
              { label: 'Computer Science (CSE)', value: 'Computer Science & Engineering' },
              { label: 'Information Tech (IT)', value: 'Information Technology' },
              { label: 'Electronics (ECE)', value: 'Electronics & Communication' },
              { label: 'Mechanical (MECH)', value: 'Mechanical Engineering' },
            ].map((dept) => (
              <button
                key={dept.value}
                onClick={() => setStudentDeptFilter(dept.value)}
                className={`px-3 py-1.5 rounded-xl text-xs font-semibold whitespace-nowrap transition-all ${
                  studentDeptFilter === dept.value
                    ? 'bg-indigo-600 text-white shadow-md'
                    : 'bg-slate-950 text-slate-400 hover:text-white hover:bg-slate-900 border border-slate-800'
                }`}
              >
                {dept.label}
              </button>
            ))}
          </div>

          <CardContent className="p-0 overflow-x-auto">
            <table className="w-full border-collapse text-left text-xs min-w-[900px]">
              <thead>
                <tr className="bg-slate-950/90 border-b border-slate-800 text-slate-400 font-semibold uppercase">
                  <th className="p-4">Student Details</th>
                  <th className="p-4">Department & Class Section</th>
                  <th className="p-4">Contact Info</th>
                  <th className="p-4 text-center">CGPA</th>
                  <th className="p-4 text-center">Attendance %</th>
                  <th className="p-4 text-center">Status</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60">
                {filteredStudents.map((stu) => (
                  <tr key={stu.id} className="hover:bg-slate-900/40 transition-colors">
                    <td className="p-4">
                      <div className="font-bold text-white text-sm">{stu.name}</div>
                      <div className="text-[11px] font-mono text-indigo-400">{stu.rollNumber}</div>
                    </td>
                    <td className="p-4">
                      <div className="text-white font-medium">{stu.department}</div>
                      <div className="text-[11px] text-slate-400">{stu.semester} • Section {stu.section}</div>
                    </td>
                    <td className="p-4 space-y-0.5">
                      <div className="flex items-center gap-1.5 text-slate-300">
                        <Mail className="w-3 h-3 text-slate-400" />
                        <span>{stu.email}</span>
                      </div>
                      <div className="flex items-center gap-1.5 text-slate-400">
                        <Phone className="w-3 h-3 text-slate-500" />
                        <span>{stu.phone}</span>
                      </div>
                    </td>
                    <td className="p-4 text-center font-mono font-bold text-emerald-400">
                      {stu.cgpa.toFixed(2)}
                    </td>
                    <td className="p-4 text-center font-mono font-bold text-purple-300">
                      {stu.attendancePercent}%
                    </td>
                    <td className="p-4 text-center">
                      <Badge variant={stu.attendancePercent >= 75 ? 'success' : 'warning'}>
                        {stu.attendancePercent >= 75 ? 'GOOD STANDING' : 'LOW ATTENDANCE'}
                      </Badge>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </CardContent>
        </Card>
      )}

      {/* MODAL 1: ADD NEW FACULTY MEMBER */}
      <Modal
        isOpen={isAddFacultyModalOpen}
        onClose={() => setIsAddFacultyModalOpen(false)}
        title="Register New Faculty Member"
      >
        <form onSubmit={handleAddFaculty} className="space-y-4">
          <Input
            label="Employee ID Code"
            placeholder="e.g. EMP-FAC-106"
            value={newFacCode}
            onChange={(e) => setNewFacCode(e.target.value)}
            required
          />

          <Input
            label="Full Name"
            placeholder="e.g. Dr. Alan Turing"
            value={newFacName}
            onChange={(e) => setNewFacName(e.target.value)}
            required
          />

          <Select
            label="Department"
            value={newFacDept}
            onChange={(e) => setNewFacDept(e.target.value)}
            options={[
              { label: 'Computer Science & Engg', value: 'Computer Science & Engineering' },
              { label: 'Information Technology', value: 'Information Technology' },
              { label: 'Electronics & Comm', value: 'Electronics & Communication' },
              { label: 'Mechanical Engineering', value: 'Mechanical Engineering' },
            ]}
          />

          <Select
            label="Academic Designation"
            value={newFacDesignation}
            onChange={(e) => setNewFacDesignation(e.target.value)}
            options={[
              { label: 'Senior Professor', value: 'Senior Professor' },
              { label: 'Professor', value: 'Professor' },
              { label: 'Associate Professor', value: 'Associate Professor' },
              { label: 'Assistant Professor', value: 'Assistant Professor' },
            ]}
          />

          <Input
            label="Institutional Email"
            type="email"
            placeholder="alan.turing@institution.edu"
            value={newFacEmail}
            onChange={(e) => setNewFacEmail(e.target.value)}
          />

          <Input
            label="Contact Phone"
            placeholder="+1 (555) 789-0123"
            value={newFacPhone}
            onChange={(e) => setNewFacPhone(e.target.value)}
          />

          <Input
            label="Assigned Teaching Subjects"
            placeholder="e.g. CS601: Algorithms, CS603: AI"
            value={newFacSubjects}
            onChange={(e) => setNewFacSubjects(e.target.value)}
          />

          <div className="pt-2 flex justify-end gap-2">
            <Button variant="outline" type="button" onClick={() => setIsAddFacultyModalOpen(false)}>
              Cancel
            </Button>
            <Button type="submit" leftIcon={<UserPlus className="w-4 h-4 text-white" />}>
              Register Faculty Member
            </Button>
          </div>
        </form>
      </Modal>

      {/* MODAL 2: ADD NEW STUDENT MEMBER */}
      <Modal
        isOpen={isAddStudentModalOpen}
        onClose={() => setIsAddStudentModalOpen(false)}
        title="Enroll New Student Member"
      >
        <form onSubmit={handleAddStudent} className="space-y-4">
          <Input
            label="University Roll Number"
            placeholder="e.g. 2024-CS-115"
            value={newStuRoll}
            onChange={(e) => setNewStuRoll(e.target.value)}
            required
          />

          <Input
            label="Full Name"
            placeholder="e.g. Maya Lin"
            value={newStuName}
            onChange={(e) => setNewStuName(e.target.value)}
            required
          />

          <Select
            label="Department"
            value={newStuDept}
            onChange={(e) => setNewStuDept(e.target.value)}
            options={[
              { label: 'Computer Science & Engg', value: 'Computer Science & Engineering' },
              { label: 'Information Technology', value: 'Information Technology' },
              { label: 'Electronics & Comm', value: 'Electronics & Communication' },
              { label: 'Mechanical Engineering', value: 'Mechanical Engineering' },
            ]}
          />

          <div className="grid grid-cols-2 gap-3">
            <Input
              label="Academic Semester"
              placeholder="Semester 6"
              value={newStuSem}
              onChange={(e) => setNewStuSem(e.target.value)}
            />
            <Input
              label="Class Section"
              placeholder="CS-6A"
              value={newStuSec}
              onChange={(e) => setNewStuSec(e.target.value)}
            />
          </div>

          <Input
            label="Student Email"
            type="email"
            placeholder="maya.lin@student.edu"
            value={newStuEmail}
            onChange={(e) => setNewStuEmail(e.target.value)}
          />

          <Input
            label="Contact Phone"
            placeholder="+1 (555) 456-7890"
            value={newStuPhone}
            onChange={(e) => setNewStuPhone(e.target.value)}
          />

          <Input
            label="Initial Cumulative CGPA"
            placeholder="3.85"
            value={newStuCgpa}
            onChange={(e) => setNewStuCgpa(e.target.value)}
          />

          <div className="pt-2 flex justify-end gap-2">
            <Button variant="outline" type="button" onClick={() => setIsAddStudentModalOpen(false)}>
              Cancel
            </Button>
            <Button type="submit" leftIcon={<UserPlus className="w-4 h-4 text-white" />}>
              Enroll Student Member
            </Button>
          </div>
        </form>
      </Modal>
    </div>
  );
};

