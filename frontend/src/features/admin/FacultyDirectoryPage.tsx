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
  Users,
  Search,
  Mail,
  Phone,
  Briefcase,
  UserPlus,
  Building2,
  Award,
} from 'lucide-react';


export interface FacultyMember {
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

export const FacultyDirectoryPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const [facultySearch, setFacultySearch] = useState('');
  const [facultyDeptFilter, setFacultyDeptFilter] = useState('ALL');
  const [isAddModalOpen, setIsAddModalOpen] = useState(false);

  // Form State
  const [newFacCode, setNewFacCode] = useState('');
  const [newFacName, setNewFacName] = useState('');
  const [newFacDept, setNewFacDept] = useState('Computer Science & Engineering');
  const [newFacDesignation, setNewFacDesignation] = useState('Assistant Professor');
  const [newFacEmail, setNewFacEmail] = useState('');
  const [newFacPhone, setNewFacPhone] = useState('');
  const [newFacSubjects, setNewFacSubjects] = useState('CS601: Algorithms, CS603: AI');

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

  const filteredFaculty = facultyList.filter((fac) => {
    const matchesSearch =
      fac.name.toLowerCase().includes(facultySearch.toLowerCase()) ||
      fac.empCode.toLowerCase().includes(facultySearch.toLowerCase()) ||
      fac.email.toLowerCase().includes(facultySearch.toLowerCase());
    const matchesDept = facultyDeptFilter === 'ALL' || fac.department === facultyDeptFilter;
    return matchesSearch && matchesDept;
  });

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
    dispatch(addToast({ message: `Faculty member ${newFacName} registered successfully!`, type: 'success' }));
    setIsAddModalOpen(false);
    setNewFacCode('');
    setNewFacName('');
    setNewFacEmail('');
    setNewFacPhone('');
  };

  return (
    <div className="space-y-6">
      {/* Top Banner Header */}
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4 bg-gradient-to-r from-slate-900 via-indigo-950/70 to-purple-950/60 p-6 rounded-3xl border border-indigo-500/20 shadow-2xl">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <Badge variant="purple" pulse>
              Institutional Directory
            </Badge>
            <span className="text-xs text-slate-400 font-mono">Academic Year 2026</span>
          </div>
          <h1 className="text-xl font-extrabold text-white tracking-tight">Faculty Members Directory</h1>
          <p className="text-xs text-slate-300">
            View teaching assignments, employee codes, department workloads, and register new faculty members.
          </p>
        </div>

        <Button leftIcon={<UserPlus className="w-4 h-4 text-white" />} onClick={() => setIsAddModalOpen(true)}>
          Register New Faculty
        </Button>
      </div>

      {/* KPI Cards */}
      <div className="grid grid-cols-1 sm:grid-cols-4 gap-4">
        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Total Faculty</span>
            <Users className="w-4 h-4 text-indigo-400" />
          </div>
          <div className="text-2xl font-extrabold text-white">{facultyList.length} Members</div>
          <p className="text-xs text-emerald-400 mt-1">100% Active Appointments</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Departments</span>
            <Building2 className="w-4 h-4 text-purple-400" />
          </div>
          <div className="text-2xl font-extrabold text-purple-400">4 Disciplines</div>
          <p className="text-xs text-slate-400 mt-1">CSE, IT, ECE, MECH</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Avg Workload</span>
            <Briefcase className="w-4 h-4 text-emerald-400" />
          </div>
          <div className="text-2xl font-extrabold text-emerald-400">17.2 hrs/wk</div>
          <p className="text-xs text-slate-400 mt-1">Balanced Allocation</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Senior Professors</span>
            <Award className="w-4 h-4 text-sky-400" />
          </div>
          <div className="text-2xl font-extrabold text-sky-400">3 Professors</div>
          <p className="text-xs text-sky-300 mt-1">Ph.D Qualified</p>
        </Card>
      </div>

      {/* Main Roster Directory */}
      <Card className="overflow-hidden">
        <CardHeader className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
          <div>
            <CardTitle>Teaching Faculty Members</CardTitle>
            <CardDescription>Filtered list of registered academic faculty members</CardDescription>
          </div>
          <div className="flex flex-wrap items-center gap-3">
            <Input
              placeholder="Search faculty name or code..."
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
                <th className="p-4">Department & Designation</th>
                <th className="p-4">Assigned Teaching Subjects</th>
                <th className="p-4">Contact Information</th>
                <th className="p-4 text-center">Weekly Hours</th>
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

      {/* Add New Faculty Modal */}
      <Modal
        isOpen={isAddModalOpen}
        onClose={() => setIsAddModalOpen(false)}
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
            <Button variant="outline" type="button" onClick={() => setIsAddModalOpen(false)}>
              Cancel
            </Button>
            <Button type="submit" leftIcon={<UserPlus className="w-4 h-4 text-white" />}>
              Register Faculty Member
            </Button>
          </div>
        </form>
      </Modal>
    </div>
  );
};
