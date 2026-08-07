import React, { useState, useEffect } from 'react';
import { studentService, ElectiveGroupOption } from '../../services/studentService';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { useAppDispatch, useAppSelector } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';
import {
  Sparkles,
  Users,
  Play,
  Pause,
  Plus,
  BookOpen,
  Award,
  ShieldCheck,
} from 'lucide-react';

interface ElectiveBidRecord {
  id: string;
  studentName: string;
  rollNumber: string;
  cgpa: number;
  firstPreference: string;
  secondPreference: string;
  allocatedSubject: string;
  status: 'ALLOCATED' | 'WAITLISTED' | 'PENDING';
}

export const ElectiveRegistrationPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const { activeRole } = useAppSelector((state) => state.auth);

  const isAdminOrFaculty = activeRole === 'ADMIN' || activeRole === 'DEPT_HEAD' || activeRole === 'FACULTY';


  const [groups, setGroups] = useState<ElectiveGroupOption[]>([]);
  const [biddingWindowOpen, setBiddingWindowOpen] = useState(true);
  const [isAllocating, setIsAllocating] = useState(false);

  // Modal State for Adding New Elective Subject
  const [isAddSubjectModalOpen, setIsAddSubjectModalOpen] = useState(false);
  const [newSubjCode, setNewSubjCode] = useState('');
  const [newSubjName, setNewSubjName] = useState('');
  const [newFacultyName, setNewFacultyName] = useState('');
  const [newTotalSeats, setNewTotalSeats] = useState('60');

  // Student Bids Roster (Admin View)
  const [bidRecords] = useState<ElectiveBidRecord[]>([

    {
      id: 'bid-1',
      studentName: 'Velan S',
      rollNumber: '2024-CS-089',
      cgpa: 3.88,
      firstPreference: 'CS-401: Deep Learning',
      secondPreference: 'CS-402: Cloud Architecture',
      allocatedSubject: 'CS-401: Deep Learning',
      status: 'ALLOCATED',
    },
    {
      id: 'bid-2',
      studentName: 'Alex Mercer',
      rollNumber: '2024-CS-042',
      cgpa: 3.65,
      firstPreference: 'CS-401: Deep Learning',
      secondPreference: 'CS-403: Cybersecurity & Forensics',
      allocatedSubject: 'CS-401: Deep Learning',
      status: 'ALLOCATED',
    },
    {
      id: 'bid-3',
      studentName: 'Priya Sharma',
      rollNumber: '2024-CS-104',
      cgpa: 3.42,
      firstPreference: 'CS-402: Cloud Architecture',
      secondPreference: 'CS-401: Deep Learning',
      allocatedSubject: 'CS-402: Cloud Architecture',
      status: 'ALLOCATED',
    },
    {
      id: 'bid-4',
      studentName: 'David Miller',
      rollNumber: '2024-IT-015',
      cgpa: 3.78,
      firstPreference: 'CS-403: Cybersecurity & Forensics',
      secondPreference: 'CS-402: Cloud Architecture',
      allocatedSubject: 'CS-403: Cybersecurity & Forensics',
      status: 'ALLOCATED',
    },
    {
      id: 'bid-5',
      studentName: 'Ananya Roy',
      rollNumber: '2024-IT-088',
      cgpa: 3.25,
      firstPreference: 'CS-401: Deep Learning',
      secondPreference: 'CS-402: Cloud Architecture',
      allocatedSubject: 'CS-402: Cloud Architecture',
      status: 'ALLOCATED',
    },
  ]);

  useEffect(() => {
    studentService.getElectiveGroups().then(setGroups);
  }, []);

  const handleSelectElective = (groupId: string, subjectId: string, subjectName: string) => {
    setGroups((prevGroups) =>
      prevGroups.map((g) => {
        if (g.groupId !== groupId) return g;
        return {
          ...g,
          subjects: g.subjects.map((s) => {
            if (s.subjectId === subjectId) {
              return { ...s, isEnrolled: true, availableSeats: Math.max(0, s.availableSeats - 1) };
            }
            return { ...s, isEnrolled: false };
          }),
        };
      })
    );
    dispatch(addToast({ message: `Successfully enrolled in elective: ${subjectName}`, type: 'success' }));
  };

  // Admin Action: Run AI Bidding Allocation Engine
  const handleRunAIAllocation = () => {
    setIsAllocating(true);
    dispatch(addToast({ message: 'Running AI Preference Allocation Engine based on CGPA & Bidding Priority...', type: 'info' }));

    setTimeout(() => {
      setIsAllocating(false);
      dispatch(addToast({ message: 'AI Elective Allocation completed! 100% student bids resolved with 0 seat capacity conflicts.', type: 'success' }));
    }, 1600);
  };

  // Admin Action: Toggle Bidding Period
  const handleToggleBiddingWindow = () => {
    setBiddingWindowOpen((prev) => !prev);
    dispatch(
      addToast({
        message: biddingWindowOpen ? 'Elective bidding window paused by Administrator.' : 'Elective bidding window is now LIVE for students.',
        type: biddingWindowOpen ? 'warning' : 'success',
      })
    );
  };

  // Admin Action: Add New Elective Subject
  const handleAddElectiveSubject = (e: React.FormEvent) => {
    e.preventDefault();
    if (!newSubjCode || !newSubjName || !newFacultyName) return;

    const newSubject = {
      subjectId: `subj-${Date.now()}`,
      code: newSubjCode,
      name: newSubjName,
      credits: 4,
      totalSeats: parseInt(newTotalSeats) || 60,
      availableSeats: parseInt(newTotalSeats) || 60,
      isEnrolled: false,
      facultyName: newFacultyName,
    };

    setGroups((prev) =>
      prev.map((group) => ({
        ...group,
        subjects: [...group.subjects, newSubject],
      }))
    );

    dispatch(addToast({ message: `New elective subject ${newSubjCode} - ${newSubjName} added successfully!`, type: 'success' }));
    setNewSubjCode('');
    setNewSubjName('');
    setNewFacultyName('');
    setIsAddSubjectModalOpen(false);
  };

  return (
    <div className="space-y-6">
      {/* Top Banner Header */}
      <div className="flex flex-col lg:flex-row lg:items-center justify-between gap-4 bg-gradient-to-r from-slate-900 via-indigo-950/70 to-purple-950/60 p-6 rounded-3xl border border-indigo-500/20 shadow-2xl">
        <div>
          <div className="flex flex-wrap items-center gap-2 mb-1">
            <Badge variant={biddingWindowOpen ? 'success' : 'warning'} pulse={biddingWindowOpen}>
              {biddingWindowOpen ? 'Bidding Window Active' : 'Bidding Window Paused'}
            </Badge>
            <span className="text-xs text-slate-400 font-mono">Fall 2026 • Semester 5 Domain Electives</span>
          </div>
          <h1 className="text-xl font-extrabold text-white tracking-tight">
            {isAdminOrFaculty ? 'Elective Bidding Management & Allocation Console' : 'Elective Course Registration & Priority Bidding'}
          </h1>
          <p className="text-xs text-slate-300">
            {isAdminOrFaculty
              ? 'Configure elective course offerings, set seat capacities, monitor student preferences, and run AI allocation algorithms.'
              : 'Select domain specialization electives with real-time class capacity checks and preference priority rankings.'}
          </p>
        </div>

        {/* Admin Controls Header Actions */}
        {isAdminOrFaculty && (
          <div className="flex flex-wrap items-center gap-2">
            <Button
              variant={biddingWindowOpen ? 'secondary' : 'primary'}
              size="sm"
              leftIcon={biddingWindowOpen ? <Pause className="w-3.5 h-3.5 text-amber-300" /> : <Play className="w-3.5 h-3.5 text-emerald-300" />}
              onClick={handleToggleBiddingWindow}
            >
              {biddingWindowOpen ? 'Pause Bidding Window' : 'Open Bidding Window'}
            </Button>

            <Button
              variant="outline"
              size="sm"
              leftIcon={<Plus className="w-3.5 h-3.5 text-indigo-400" />}
              onClick={() => setIsAddSubjectModalOpen(true)}
            >
              Add Elective Course
            </Button>

            <Button
              size="sm"
              leftIcon={<Sparkles className="w-3.5 h-3.5 text-yellow-300" />}
              isLoading={isAllocating}
              onClick={handleRunAIAllocation}
              className="shadow-lg shadow-indigo-600/30"
            >
              Run AI Allocation Engine
            </Button>
          </div>
        )}
      </div>

      {/* Admin KPI Summary Gauges */}
      {isAdminOrFaculty && (
        <div className="grid grid-cols-1 sm:grid-cols-4 gap-4">
          <Card hoverEffect>
            <div className="flex items-center justify-between text-slate-400 mb-1">
              <span className="text-xs font-semibold uppercase tracking-wider">Total Elective Pool</span>
              <BookOpen className="w-4 h-4 text-indigo-400" />
            </div>
            <div className="text-2xl font-extrabold text-white">
              {groups.reduce((acc, g) => acc + g.subjects.length, 0)} Courses
            </div>
            <p className="text-xs text-slate-400 mt-1">Across 2 Discipline Tracks</p>
          </Card>

          <Card hoverEffect>
            <div className="flex items-center justify-between text-slate-400 mb-1">
              <span className="text-xs font-semibold uppercase tracking-wider">Bids Received</span>
              <Users className="w-4 h-4 text-purple-400" />
            </div>
            <div className="text-2xl font-extrabold text-purple-400">{bidRecords.length} Students</div>
            <p className="text-xs text-emerald-400 mt-1">100% Student Participation</p>
          </Card>

          <Card hoverEffect>
            <div className="flex items-center justify-between text-slate-400 mb-1">
              <span className="text-xs font-semibold uppercase tracking-wider">Seat Utilization</span>
              <Award className="w-4 h-4 text-emerald-400" />
            </div>
            <div className="text-2xl font-extrabold text-emerald-400">84.5%</div>
            <p className="text-xs text-slate-400 mt-1">Balanced Capacity Spread</p>
          </Card>

          <Card hoverEffect>
            <div className="flex items-center justify-between text-slate-400 mb-1">
              <span className="text-xs font-semibold uppercase tracking-wider">Allocation Status</span>
              <ShieldCheck className="w-4 h-4 text-sky-400" />
            </div>
            <div className="text-2xl font-extrabold text-sky-400">100% Resolved</div>
            <p className="text-xs text-sky-300 mt-1">0 Seat Capacity Conflicts</p>
          </Card>
        </div>
      )}

      {/* Main Elective Groups & Course Registration Pool */}
      {groups.map((group) => (
        <Card key={group.groupId}>
          <CardHeader className="flex flex-row items-center justify-between">
            <div>
              <CardTitle>{group.groupName}</CardTitle>
              <CardDescription>Must select {group.minSelections} subject from pool</CardDescription>
            </div>
            <Badge variant="purple">Semester 5 Elective Pool</Badge>
          </CardHeader>
          <CardContent className="space-y-3">
            {group.subjects.map((subj) => (
              <div
                key={subj.subjectId}
                className="flex flex-col sm:flex-row sm:items-center justify-between p-4 bg-slate-950/70 border border-slate-800 rounded-2xl gap-3 hover:border-slate-700 transition-colors"
              >
                <div>
                  <div className="flex items-center gap-2">
                    <span className="font-mono font-bold text-indigo-400">{subj.code}</span>
                    <h4 className="text-sm font-bold text-white">{subj.name}</h4>
                  </div>
                  <p className="text-xs text-slate-400 mt-0.5">Faculty: <strong className="text-slate-200">{subj.facultyName}</strong> • {subj.credits} Credits</p>
                </div>
                <div className="flex items-center gap-3">
                  <span className="text-xs text-slate-400 font-mono">
                    <strong className="text-indigo-300">{subj.availableSeats}</strong> / {subj.totalSeats} seats available
                  </span>
                  {subj.isEnrolled ? (
                    <Badge variant="success">ENROLLED</Badge>
                  ) : (
                    <Button
                      size="sm"
                      disabled={!biddingWindowOpen || subj.availableSeats === 0}
                      onClick={() => handleSelectElective(group.groupId, subj.subjectId, subj.name)}
                    >
                      {subj.availableSeats === 0 ? 'Seats Full' : 'Select Elective'}
                    </Button>
                  )}
                </div>
              </div>
            ))}
          </CardContent>
        </Card>
      ))}

      {/* Admin Student Bidding Roster & Allocation Table */}
      {isAdminOrFaculty && (
        <Card className="overflow-hidden">
          <CardHeader className="flex flex-row items-center justify-between">
            <div>
              <CardTitle>Student Elective Bidding Roster & Preference Allocations</CardTitle>
              <CardDescription>Real-time bid requests, CGPA priority ranking, and AI allocation status</CardDescription>
            </div>
            <Badge variant="success">CGPA Priority Algorithm Active</Badge>
          </CardHeader>
          <CardContent className="p-0 overflow-x-auto">
            <table className="w-full border-collapse text-left text-xs min-w-[800px]">
              <thead>
                <tr className="bg-slate-950/90 border-b border-slate-800 text-slate-400 font-semibold uppercase">
                  <th className="p-3.5">Student Details</th>
                  <th className="p-3.5">1st Priority Choice</th>
                  <th className="p-3.5">2nd Priority Choice</th>
                  <th className="p-3.5">Allocated Subject</th>
                  <th className="p-3.5 text-center">Status</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60">
                {bidRecords.map((bid) => (
                  <tr key={bid.id} className="hover:bg-slate-900/40 transition-colors">
                    <td className="p-3.5">
                      <div className="font-bold text-white">{bid.studentName}</div>
                      <div className="text-[10px] text-slate-400 font-mono">
                        {bid.rollNumber} • CGPA: <span className="text-emerald-400 font-bold">{bid.cgpa}</span>
                      </div>
                    </td>
                    <td className="p-3.5 text-indigo-300 font-medium">{bid.firstPreference}</td>
                    <td className="p-3.5 text-slate-400">{bid.secondPreference}</td>
                    <td className="p-3.5 font-bold text-emerald-300">{bid.allocatedSubject}</td>
                    <td className="p-3.5 text-center">
                      <Badge variant="success" className="font-mono">
                        {bid.status}
                      </Badge>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </CardContent>
        </Card>
      )}

      {/* Admin Modal: Add New Elective Subject */}
      <Modal
        isOpen={isAddSubjectModalOpen}
        onClose={() => setIsAddSubjectModalOpen(false)}
        title="Add New Elective Course to Discipline Pool"
      >
        <form onSubmit={handleAddElectiveSubject} className="space-y-4">
          <Input
            label="Subject Code"
            placeholder="e.g. CS-404"
            value={newSubjCode}
            onChange={(e) => setNewSubjCode(e.target.value)}
            required
          />

          <Input
            label="Elective Course Title"
            placeholder="e.g. Quantum Computing & Information"
            value={newSubjName}
            onChange={(e) => setNewSubjName(e.target.value)}
            required
          />

          <Input
            label="Assigned Faculty Instructor"
            placeholder="e.g. Dr. Michael Chang"
            value={newFacultyName}
            onChange={(e) => setNewFacultyName(e.target.value)}
            required
          />

          <Input
            label="Total Seat Capacity"
            type="number"
            placeholder="60"
            value={newTotalSeats}
            onChange={(e) => setNewTotalSeats(e.target.value)}
            required
          />

          <div className="pt-2 flex justify-end gap-2">
            <Button variant="outline" type="button" onClick={() => setIsAddSubjectModalOpen(false)}>
              Cancel
            </Button>
            <Button type="submit" leftIcon={<Plus className="w-4 h-4 text-white" />}>
              Add Elective Course
            </Button>
          </div>
        </form>
      </Modal>
    </div>
  );
};

