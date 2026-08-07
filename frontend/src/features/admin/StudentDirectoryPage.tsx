import React, { useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Select } from '../../components/ui/Select';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';
import {
  Search,
  Mail,
  Phone,
  UserPlus,
} from 'lucide-react';


export interface StudentMember {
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

export const StudentDirectoryPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const [studentSearch, setStudentSearch] = useState('');
  const [studentDeptFilter, setStudentDeptFilter] = useState('ALL');
  const [isAddModalOpen, setIsAddModalOpen] = useState(false);

  // Form State
  const [newStuRoll, setNewStuRoll] = useState('');
  const [newStuName, setNewStuName] = useState('');
  const [newStuDept, setNewStuDept] = useState('Computer Science & Engineering');
  const [newStuSem, setNewStuSem] = useState('Semester 6');
  const [newStuSec, setNewStuSec] = useState('CS-6A');
  const [newStuEmail, setNewStuEmail] = useState('');
  const [newStuPhone, setNewStuPhone] = useState('');
  const [newStuCgpa, setNewStuCgpa] = useState('3.75');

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

  const filteredStudents = studentList.filter((stu) => {
    const matchesSearch =
      stu.name.toLowerCase().includes(studentSearch.toLowerCase()) ||
      stu.rollNumber.toLowerCase().includes(studentSearch.toLowerCase()) ||
      stu.email.toLowerCase().includes(studentSearch.toLowerCase());
    const matchesDept = studentDeptFilter === 'ALL' || stu.department === studentDeptFilter;
    return matchesSearch && matchesDept;
  });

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
    dispatch(addToast({ message: `Student member ${newStuName} registered successfully!`, type: 'success' }));
    setIsAddModalOpen(false);
    setNewStuRoll('');
    setNewStuName('');
    setNewStuEmail('');
    setNewStuPhone('');
  };

  return (
    <div className="space-y-6">
      {/* Top Banner Header */}
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4 bg-gradient-to-r from-slate-900 via-indigo-950/70 to-purple-950/60 p-6 rounded-3xl border border-indigo-500/20 shadow-2xl">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <Badge variant="purple" pulse>
              Department-Wise Roster
            </Badge>
            <span className="text-xs text-slate-400 font-mono">Fall 2026 Academic Batch</span>
          </div>
          <h1 className="text-xl font-extrabold text-white tracking-tight">Department-Wise Student Directory</h1>
          <p className="text-xs text-slate-300">
            View student enrollments, academic performance (CGPA), attendance metrics, and register new student scholars.
          </p>
        </div>

        <Button leftIcon={<UserPlus className="w-4 h-4 text-white" />} onClick={() => setIsAddModalOpen(true)}>
          Enroll New Student
        </Button>
      </div>

      {/* Department Filter Bar */}
      <div className="flex items-center gap-2 p-2 bg-slate-900/80 rounded-2xl border border-slate-800 overflow-x-auto">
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
            className={`px-4 py-2 rounded-xl text-xs font-bold whitespace-nowrap transition-all ${
              studentDeptFilter === dept.value
                ? 'bg-gradient-to-r from-indigo-600 to-purple-600 text-white shadow-lg shadow-indigo-500/20'
                : 'text-slate-400 hover:text-white hover:bg-slate-800'
            }`}
          >
            {dept.label}
          </button>
        ))}
      </div>

      {/* Main Student Directory Table */}
      <Card className="overflow-hidden">
        <CardHeader className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
          <div>
            <CardTitle>Enrolled Student Roster</CardTitle>
            <CardDescription>Academic standing and attendance profiles</CardDescription>
          </div>
          <Input
            placeholder="Search by student name or roll..."
            value={studentSearch}
            onChange={(e) => setStudentSearch(e.target.value)}
            leftIcon={<Search className="w-4 h-4 text-slate-400" />}
            className="w-64"
          />
        </CardHeader>
        <CardContent className="p-0 overflow-x-auto">
          <table className="w-full border-collapse text-left text-xs min-w-[900px]">
            <thead>
              <tr className="bg-slate-950/90 border-b border-slate-800 text-slate-400 font-semibold uppercase">
                <th className="p-4">Student Details</th>
                <th className="p-4">Department & Class Section</th>
                <th className="p-4">Contact Information</th>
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

      {/* Add New Student Modal */}
      <Modal
        isOpen={isAddModalOpen}
        onClose={() => setIsAddModalOpen(false)}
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
            <Button variant="outline" type="button" onClick={() => setIsAddModalOpen(false)}>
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
