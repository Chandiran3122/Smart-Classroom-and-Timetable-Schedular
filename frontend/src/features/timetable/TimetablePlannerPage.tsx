import React, { useState, useEffect } from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { setViewMode, setGaModalOpen, setConflictModalOpen } from '../../store/slices/timetableSlice';
import { addToast } from '../../store/slices/notificationSlice';
import { timetableService } from '../../services/timetableService';
import { TimetableEntry } from '../../types/api';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { GeneticAlgorithmConsoleModal } from './GeneticAlgorithmConsoleModal';
import { ConflictInspectorModal } from './ConflictInspectorModal';
import { Zap, AlertTriangle, Printer, Download, MapPin, Users, Lock, ShieldCheck, Eye, Trash2, Edit3, BookOpen, Building2, GraduationCap } from 'lucide-react';

export const TimetablePlannerPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const { viewMode, selectedTimetableId, isGaModalOpen, isConflictModalOpen } = useAppSelector((state) => state.timetable);
  const { activeRole } = useAppSelector((state) => state.auth);

  // RBAC Permission Check: Admin and HOD have full edit/delete control; Faculty can switch perspectives; Student is Student Class view-only
  const canManageTimetable = activeRole === 'ADMIN' || activeRole === 'DEPT_HEAD';
  const canSwitchPerspective = activeRole === 'ADMIN' || activeRole === 'DEPT_HEAD' || activeRole === 'FACULTY';


  // Schedule Perspective: STUDENT_CLASS, FACULTY_PERSONAL, or ROOM_ALLOCATION
  const [perspective, setPerspective] = useState<'STUDENT_CLASS' | 'FACULTY_PERSONAL' | 'ROOM_ALLOCATION'>(
    activeRole === 'FACULTY' ? 'FACULTY_PERSONAL' : 'STUDENT_CLASS'
  );

  // Dynamic Department & Academic Year to Class Section Mapping
  const departmentSectionsMap: Record<string, { label: string; value: string; year: string }[]> = {
    'Computer Science & Engineering': [
      { label: 'CS-2A (1st Year • Sem 2)', value: 'CS-2A', year: '1ST_YEAR' },
      { label: 'CS-4A (2nd Year • Sem 4)', value: 'CS-4A', year: '2ND_YEAR' },
      { label: 'CS-4B (2nd Year • Sem 4)', value: 'CS-4B', year: '2ND_YEAR' },
      { label: 'CS-6A (3rd Year • Sem 6)', value: 'CS-6A', year: '3RD_YEAR' },
      { label: 'CS-6B (3rd Year • Sem 6)', value: 'CS-6B', year: '3RD_YEAR' },
      { label: 'CS-8A (4th Year • Sem 8)', value: 'CS-8A', year: '4TH_YEAR' },
    ],
    'Information Technology': [
      { label: 'IT-2A (1st Year • Sem 2)', value: 'IT-2A', year: '1ST_YEAR' },
      { label: 'IT-4A (2nd Year • Sem 4)', value: 'IT-4A', year: '2ND_YEAR' },
      { label: 'IT-4B (2nd Year • Sem 4)', value: 'IT-4B', year: '2ND_YEAR' },
      { label: 'IT-6A (3rd Year • Sem 6)', value: 'IT-6A', year: '3RD_YEAR' },
      { label: 'IT-6B (3rd Year • Sem 6)', value: 'IT-6B', year: '3RD_YEAR' },
    ],
    'Electronics & Communication': [
      { label: 'EC-2A (1st Year • Sem 2)', value: 'EC-2A', year: '1ST_YEAR' },
      { label: 'EC-4A (2nd Year • Sem 4)', value: 'EC-4A', year: '2ND_YEAR' },
      { label: 'EC-6A (3rd Year • Sem 6)', value: 'EC-6A', year: '3RD_YEAR' },
      { label: 'EC-6B (3rd Year • Sem 6)', value: 'EC-6B', year: '3RD_YEAR' },
    ],
    'Mechanical Engineering': [
      { label: 'ME-2A (1st Year • Sem 2)', value: 'ME-2A', year: '1ST_YEAR' },
      { label: 'ME-4A (2nd Year • Sem 4)', value: 'ME-4A', year: '2ND_YEAR' },
      { label: 'ME-6A (3rd Year • Sem 6)', value: 'ME-6A', year: '3RD_YEAR' },
    ],
  };

  // Year -> Department -> Section Sequential Cascade Selectors
  const [selectedYear, setSelectedYear] = useState<string>('3RD_YEAR');
  const [selectedDept, setSelectedDept] = useState<string>('Computer Science & Engineering');
  const [selectedSection, setSelectedSection] = useState<string>('CS-6A');

  const getFilteredSections = (dept: string, year: string) => {
    if (!dept) return [];
    const sections = departmentSectionsMap[dept] || [];
    if (!year || year === 'ALL') return sections;
    return sections.filter((s) => s.year === year);
  };

  const handleYearChange = (newYear: string) => {
    setSelectedYear(newYear);
    setSelectedDept('');
    setSelectedSection('');
  };

  const handleDepartmentChange = (newDept: string) => {
    setSelectedDept(newDept);
    setSelectedSection('');
  };

  const handleSectionChange = (newSection: string) => {
    setSelectedSection(newSection);
  };



  const [selectedFaculty, setSelectedFaculty] = useState<string>('Dr. Sarah Jenkins');
  const [selectedRoom, setSelectedRoom] = useState<string>('LH-101');

  const [entries, setEntries] = useState<TimetableEntry[]>([]);


  // Modal States for Slot Editing / Viewing
  const [selectedEntry, setSelectedEntry] = useState<TimetableEntry | null>(null);
  const [isSlotModalOpen, setIsSlotModalOpen] = useState(false);
  const [isEditing, setIsEditing] = useState(false);

  // Modal State for Creating New Timetable Slot (Admin & HOD Only)
  const [isCreateModalOpen, setIsCreateModalOpen] = useState(false);
  const [createDept, setCreateDept] = useState('Computer Science & Engineering');
  const [createSection, setCreateSection] = useState('CS-6A');
  const [createDay, setCreateDay] = useState('MONDAY');
  const [createTimeSlotId, setCreateTimeSlotId] = useState('ts-1');
  const [createSubjectCode, setCreateSubjectCode] = useState('CS-601');
  const [createSubjectName, setCreateSubjectName] = useState('Design & Analysis of Algorithms');
  const [createFacultyName, setCreateFacultyName] = useState('Dr. Sarah Jenkins');
  const [createRoomCode, setCreateRoomCode] = useState('LH-101');
  const [createEntryType, setCreateEntryType] = useState<'LECTURE' | 'LAB'>('LECTURE');

  // Form State for Editing/Adding
  const [editSubjectCode, setEditSubjectCode] = useState('');
  const [editSubjectName, setEditSubjectName] = useState('');
  const [editFacultyName, setEditFacultyName] = useState('');
  const [editRoomCode, setEditRoomCode] = useState('');
  const [editSectionName, setEditSectionName] = useState('');

  useEffect(() => {
    timetableService.getTimetableEntries(selectedTimetableId).then(setEntries);
  }, [selectedTimetableId]);

  const days = ['MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY'];

  const timeSlots = [
    { id: 'ts-1', periodName: 'Period 1', time: '08:45 - 09:35 AM', isBreak: false },
    { id: 'ts-2', periodName: 'Period 2', time: '09:35 - 10:25 AM', isBreak: false },
    { id: 'break-1', periodName: 'Tea Break', time: '10:25 - 10:45 AM', isBreak: true, breakTitle: '☕ Morning Refreshment Break (20 Mins)' },
    { id: 'ts-3', periodName: 'Period 3', time: '10:45 - 11:35 AM', isBreak: false },
    { id: 'ts-4', periodName: 'Period 4', time: '11:35 - 12:25 PM', isBreak: false },
    { id: 'lunch-break', periodName: 'Lunch Break', time: '12:25 - 01:25 PM', isBreak: true, breakTitle: '🍽️ Institutional Midday Lunch Recess (60 Mins)' },
    { id: 'ts-5', periodName: 'Period 5', time: '01:25 - 02:15 PM', isBreak: false },
    { id: 'ts-6', periodName: 'Period 6', time: '02:15 - 03:05 PM', isBreak: false },
    { id: 'break-2', periodName: 'Tea Break', time: '03:05 - 03:20 PM', isBreak: true, breakTitle: '🍵 Afternoon Tea & Recess (15 Mins)' },
    { id: 'ts-7', periodName: 'Period 7', time: '03:20 - 04:10 PM', isBreak: false },
  ];

  const getEntryForSlot = (day: string, slotId: string) => {
    if (perspective === 'FACULTY_PERSONAL') {
      return entries.find(
        (e) => e.dayOfWeek === day && e.timeSlotId === slotId && e.facultyName?.toLowerCase().includes(selectedFaculty.toLowerCase())
      );
    }
    if (perspective === 'ROOM_ALLOCATION') {
      return entries.find(
        (e) => e.dayOfWeek === day && e.timeSlotId === slotId && e.roomCode?.toLowerCase() === selectedRoom.toLowerCase()
      );
    }
    return entries.find(
      (e) => e.dayOfWeek === day && e.timeSlotId === slotId && (e.sectionName === selectedSection || !e.sectionName)
    );
  };

  const handleCellClick = (day: string, slotId: string, isBreak: boolean) => {
    if (isBreak) return;
    const existing = getEntryForSlot(day, slotId);
    if (existing) {
      handleOpenSlotModal(existing);
    } else if (canManageTimetable) {
      // Open Create Modal pre-filled for this empty day & time slot
      setCreateDay(day);
      setCreateTimeSlotId(slotId);
      setCreateDept(selectedDept);
      setCreateSection(selectedSection);
      setIsCreateModalOpen(true);
    } else {
      dispatch(addToast({ message: `Period slot on ${day} (${slotId}) is currently unassigned.`, type: 'info' }));
    }
  };

  const handleOpenSlotModal = (entry: TimetableEntry) => {
    setSelectedEntry(entry);
    setEditSubjectCode(entry.subjectCode || '');
    setEditSubjectName(entry.subjectName || '');
    setEditFacultyName(entry.facultyName || '');
    setEditRoomCode(entry.roomCode || '');
    setEditSectionName(entry.sectionName || selectedSection);
    setIsEditing(false);
    setIsSlotModalOpen(true);
  };

  const handleSaveSlot = (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedEntry || !canManageTimetable) return;

    setEntries((prev) =>
      prev.map((item) =>
        item.id === selectedEntry.id
          ? {
              ...item,
              subjectCode: editSubjectCode,
              subjectName: editSubjectName,
              facultyName: editFacultyName,
              roomCode: editRoomCode,
              sectionName: editSectionName,
            }
          : item
      )
    );

    dispatch(addToast({ message: `Timetable slot ${editSubjectCode} updated successfully!`, type: 'success' }));
    setIsSlotModalOpen(false);
  };

  const handleDeleteSlot = () => {
    if (!selectedEntry || !canManageTimetable) return;

    setEntries((prev) => prev.filter((item) => item.id !== selectedEntry.id));
    dispatch(addToast({ message: `Slot ${selectedEntry.subjectCode} removed from timetable schedule.`, type: 'warning' }));
    setIsSlotModalOpen(false);
  };

  const handleCreateNewSlot = (e: React.FormEvent) => {
    e.preventDefault();
    if (!canManageTimetable) return;

    const newEntry: TimetableEntry = {
      id: `entry-${Date.now()}`,
      timetableId: selectedTimetableId,
      dayOfWeek: createDay,
      timeSlotId: createTimeSlotId,
      subjectCode: createSubjectCode,
      subjectName: createSubjectName,
      facultyName: createFacultyName,
      roomCode: createRoomCode,
      sectionName: createSection,
      colorCode: createEntryType === 'LAB' ? 'border-purple-500 bg-purple-950/40 text-purple-200' : 'border-indigo-500 bg-indigo-950/40 text-indigo-200',
    };

    setEntries((prev) => [...prev, newEntry]);
    dispatch(
      addToast({
        message: `New slot ${createSubjectCode} (${createDay}) created successfully for ${createSection}!`,
        type: 'success',
      })
    );
    setIsCreateModalOpen(false);
  };


  return (
    <div className="space-y-6">
      {/* Top Header & Actions */}
      <div className="flex flex-col lg:flex-row lg:items-center justify-between gap-4 bg-slate-900/80 p-6 rounded-3xl border border-slate-800 shadow-xl">
        <div>
          <div className="flex flex-wrap items-center gap-2 mb-1">
            <Badge variant="success">Version 1.0 Published</Badge>
            {canManageTimetable ? (
              <Badge variant="purple">
                <span className="flex items-center gap-1">
                  <ShieldCheck className="w-3 h-3 text-purple-300" /> Full Control (Admin / HOD)
                </span>
              </Badge>
            ) : (
              <Badge variant="info">
                <span className="flex items-center gap-1">
                  <Eye className="w-3 h-3 text-cyan-300" /> View-Only Access (Faculty / Student)
                </span>
              </Badge>
            )}
            <span className="text-xs text-slate-400 font-mono">B.Tech CS Semester 5 • Fall 2026</span>
          </div>

          <h1 className="text-xl font-extrabold text-white tracking-tight">
            {perspective === 'STUDENT_CLASS'
              ? 'Student Master Class Timetable'
              : perspective === 'FACULTY_PERSONAL'
              ? `Faculty Personal Teaching Schedule (${selectedFaculty})`
              : `Room Allocation Schedule (${selectedRoom})`}
          </h1>
          <p className="text-xs text-slate-400">
            {perspective === 'FACULTY_PERSONAL'
              ? 'View individual faculty teaching slots, lecture halls, free periods, and weekly workload.'
              : perspective === 'ROOM_ALLOCATION'
              ? 'View physical classroom occupancy, lab allocations, and open room availability.'
              : 'Official published class timetable schedule view for course allocations and faculty timing.'}
          </p>
        </div>

        <div className="flex flex-wrap items-center gap-2">
          {/* View Mode Buttons */}
          <div className="flex bg-slate-950 p-1 rounded-xl border border-slate-800">
            {(['WEEKLY', 'DAILY', 'MATRIX'] as const).map((mode) => (
              <button
                key={mode}
                onClick={() => dispatch(setViewMode(mode))}
                className={`px-3 py-1.5 rounded-lg text-xs font-semibold transition-all ${
                  viewMode === mode ? 'bg-indigo-600 text-white shadow-md' : 'text-slate-400 hover:text-slate-200'
                }`}
              >
                {mode}
              </button>
            ))}
          </div>

          <Button variant="outline" size="sm" leftIcon={<Printer className="w-3.5 h-3.5" />} onClick={() => window.print()}>
            Print
          </Button>
          <Button
            variant="outline"
            size="sm"
            leftIcon={<Download className="w-3.5 h-3.5" />}
            onClick={() => {
              dispatch(addToast({ message: 'Generating Master Timetable PDF...', type: 'info' }));
              setTimeout(() => {
                const element = document.createElement('a');
                const file = new Blob([`Smart Classroom Timetable Export\nPerspective: ${perspective}\nGenerated: ${new Date().toISOString()}`], { type: 'text/plain' });
                element.href = URL.createObjectURL(file);
                element.download = `${perspective}_Timetable.pdf`;
                document.body.appendChild(element);
                element.click();
                document.body.removeChild(element);
                dispatch(addToast({ message: 'Timetable exported to PDF successfully!', type: 'success' }));
              }, 800);
            }}
          >
            Export PDF
          </Button>

          {/* Admin & HOD Only Controls */}
          {canManageTimetable && (
            <>
              <Button size="sm" leftIcon={<Zap className="w-3.5 h-3.5 text-yellow-300" />} onClick={() => setIsCreateModalOpen(true)}>
                Create Timetable Slot
              </Button>
              <Button variant="danger" size="sm" leftIcon={<AlertTriangle className="w-3.5 h-3.5" />} onClick={() => dispatch(setConflictModalOpen(true))}>
                Conflicts (0)
              </Button>
              <Button size="sm" variant="outline" leftIcon={<Zap className="w-3.5 h-3.5 text-purple-300" />} onClick={() => dispatch(setGaModalOpen(true))}>
                GA Optimizer
              </Button>
            </>
          )}
        </div>
      </div>

      {/* Perspective Switcher & Department / Class Section Selector */}
      {canSwitchPerspective && (
        <div className="flex flex-wrap items-center justify-between gap-3 p-4 bg-slate-900/80 rounded-2xl border border-slate-800 shadow-lg">
          <div className="flex flex-wrap items-center gap-3">
            {/* 1st: Academic Year Selector (Step 1) */}
            <div className="flex items-center gap-1.5">
              <span className="text-xs font-bold text-purple-400 uppercase tracking-wider font-mono">1. Select Year:</span>
              <select
                value={selectedYear}
                onChange={(e) => handleYearChange(e.target.value)}
                className="px-3 py-1.5 bg-slate-950 border border-purple-500/50 rounded-xl text-xs font-bold text-white focus:outline-none focus:ring-1 focus:ring-purple-500 shadow-inner font-mono"
              >
                <option value="">-- Select Year --</option>
                <option value="1ST_YEAR">1st Year (Semesters 1 & 2)</option>
                <option value="2ND_YEAR">2nd Year (Semesters 3 & 4)</option>
                <option value="3RD_YEAR">3rd Year (Semesters 5 & 6)</option>
                <option value="4TH_YEAR">4th Year (Semesters 7 & 8)</option>
                <option value="ALL">All Academic Years</option>
              </select>
            </div>

            {/* 2nd: Department Selector (Step 2 - Only shown after Year is selected) */}
            {selectedYear ? (
              <div className="flex items-center gap-1.5">
                <span className="text-xs font-bold text-indigo-400 uppercase tracking-wider font-mono">2. Select Department:</span>
                <select
                  value={selectedDept}
                  onChange={(e) => handleDepartmentChange(e.target.value)}
                  className="px-3 py-1.5 bg-slate-950 border border-indigo-500/50 rounded-xl text-xs font-bold text-white focus:outline-none focus:ring-1 focus:ring-indigo-500 shadow-inner"
                >
                  <option value="">-- Select Department --</option>
                  <option value="Computer Science & Engineering">Computer Science & Engineering (CSE)</option>
                  <option value="Information Technology">Information Technology (IT)</option>
                  <option value="Electronics & Communication">Electronics & Communication (ECE)</option>
                  <option value="Mechanical Engineering">Mechanical Engineering (MECH)</option>
                </select>
              </div>
            ) : null}

            {/* 3rd: Section Selector (Step 3 - Only shown after Department is selected) */}
            {selectedYear && selectedDept ? (
              <div className="flex items-center gap-1.5">
                <span className="text-xs font-bold text-emerald-400 uppercase tracking-wider font-mono">3. Select Section:</span>
                <select
                  value={selectedSection}
                  onChange={(e) => handleSectionChange(e.target.value)}
                  className="px-3 py-1.5 bg-slate-950 border border-emerald-500/50 rounded-xl text-xs font-bold text-white focus:outline-none focus:ring-1 focus:ring-emerald-500 shadow-inner font-mono"
                >
                  <option value="">-- Select Section --</option>
                  {getFilteredSections(selectedDept, selectedYear).map((sec) => (
                    <option key={sec.value} value={sec.value}>
                      {sec.label}
                    </option>
                  ))}
                </select>
              </div>
            ) : null}
          </div>




          <div className="flex items-center gap-2">
            <span className="text-xs font-bold text-slate-400 uppercase tracking-wider font-mono">Perspective:</span>
            <div className="flex bg-slate-950 p-1 rounded-xl border border-slate-800">
              <button
                onClick={() => setPerspective('STUDENT_CLASS')}
                className={`px-3 py-1 rounded-lg text-xs font-bold transition-all flex items-center gap-1.5 ${
                  perspective === 'STUDENT_CLASS'
                    ? 'bg-indigo-600 text-white shadow-md shadow-indigo-600/30'
                    : 'text-slate-400 hover:text-slate-200'
                }`}
              >
                <GraduationCap className="w-3.5 h-3.5" />
                <span>Student Timetable</span>
              </button>
              <button
                onClick={() => setPerspective('FACULTY_PERSONAL')}
                className={`px-3 py-1 rounded-lg text-xs font-bold transition-all flex items-center gap-1.5 ${
                  perspective === 'FACULTY_PERSONAL'
                    ? 'bg-gradient-to-r from-purple-600 to-indigo-600 text-white shadow-md shadow-purple-600/30'
                    : 'text-slate-400 hover:text-slate-200'
                }`}
              >
                <Users className="w-3.5 h-3.5" />
                <span>Faculty Schedule</span>
              </button>
              <button
                onClick={() => setPerspective('ROOM_ALLOCATION')}
                className={`px-3 py-1 rounded-lg text-xs font-bold transition-all flex items-center gap-1.5 ${
                  perspective === 'ROOM_ALLOCATION'
                    ? 'bg-emerald-600 text-white shadow-md shadow-emerald-600/30'
                    : 'text-slate-400 hover:text-slate-200'
                }`}
              >
                <Building2 className="w-3.5 h-3.5" />
                <span>Room Schedule</span>
              </button>
            </div>
          </div>

          {/* Select Faculty Member when in Faculty Timetable View */}
          {perspective === 'FACULTY_PERSONAL' && (
            <div className="flex items-center gap-2">
              <span className="text-xs font-semibold text-purple-300 flex items-center gap-1">
                <Users className="w-3.5 h-3.5 text-purple-400" /> Faculty Member:
              </span>
              <select
                value={selectedFaculty}
                onChange={(e) => setSelectedFaculty(e.target.value)}
                className="px-3 py-1.5 bg-slate-950 border border-purple-500/40 rounded-xl text-xs font-semibold text-white focus:outline-none focus:ring-1 focus:ring-purple-500 font-mono shadow-inner"
              >
                <option value="Dr. Sarah Jenkins">Dr. Sarah Jenkins (DBMS & AI)</option>
                <option value="Prof. Alan Vance">Prof. Alan Vance (Algorithms & Math)</option>
                <option value="Dr. Michael Chang">Dr. Michael Chang (Deep Learning)</option>
                <option value="Dr. Robert Hill">Dr. Robert Hill (Networks & Systems)</option>
              </select>
            </div>
          )}

          {/* Select Room when in Room Allocation View */}
          {perspective === 'ROOM_ALLOCATION' && (
            <div className="flex items-center gap-2">
              <span className="text-xs font-semibold text-emerald-300 flex items-center gap-1">
                <Building2 className="w-3.5 h-3.5 text-emerald-400" /> Target Room:
              </span>
              <select
                value={selectedRoom}
                onChange={(e) => setSelectedRoom(e.target.value)}
                className="px-3 py-1.5 bg-slate-950 border border-emerald-500/40 rounded-xl text-xs font-semibold text-white focus:outline-none focus:ring-1 focus:ring-emerald-500 font-mono shadow-inner"
              >
                <option value="LH-101">LH-101 (Main Lecture Hall)</option>
                <option value="CR-204">CR-204 (Classroom Block A)</option>
                <option value="LAB-AI">LAB-AI (AI & Data Science Lab)</option>
                <option value="LAB-NET">LAB-NET (Networking Laboratory)</option>
                <option value="AUD-01">AUD-01 (Main Auditorium)</option>
              </select>
            </div>
          )}
        </div>
      )}

      {/* Role View Notice for Faculty and Students */}
      {!canManageTimetable && (
        <div className="p-3.5 bg-indigo-950/40 border border-indigo-500/20 rounded-2xl flex items-center gap-3 text-xs text-indigo-200 shadow-inner">
          <Lock className="w-4 h-4 text-indigo-400 flex-shrink-0" />
          <span>
            <strong>View-Only Schedule Mode:</strong> As a <strong>{activeRole}</strong>, you have full view access to your class timetables. Creating, editing, slot deletions, and AI optimization functions are restricted to Administrators and Department Heads.
          </span>
        </div>
      )}

      {/* Sequential Disclosure Guidance / Master Grid Rendering */}
      {perspective === 'STUDENT_CLASS' && !selectedYear ? (
        <div className="p-8 text-center bg-slate-900/60 border border-slate-800 rounded-3xl space-y-3 shadow-xl">
          <div className="w-12 h-12 mx-auto rounded-2xl bg-purple-500/10 border border-purple-500/20 flex items-center justify-center text-purple-400 font-bold text-lg">
            1
          </div>
          <h3 className="text-base font-bold text-white">Step 1: Select Academic Year</h3>
          <p className="text-xs text-slate-400 max-w-md mx-auto">
            Please select an Academic Year from the dropdown above to reveal available Department choices.
          </p>
        </div>
      ) : perspective === 'STUDENT_CLASS' && !selectedDept ? (
        <div className="p-8 text-center bg-slate-900/60 border border-slate-800 rounded-3xl space-y-3 shadow-xl">
          <div className="w-12 h-12 mx-auto rounded-2xl bg-indigo-500/10 border border-indigo-500/20 flex items-center justify-center text-indigo-400 font-bold text-lg">
            2
          </div>
          <h3 className="text-base font-bold text-white">Step 2: Select Department</h3>
          <p className="text-xs text-slate-400 max-w-md mx-auto">
            Academic Year selected. Now choose a Department to filter available class sections.
          </p>
        </div>
      ) : perspective === 'STUDENT_CLASS' && !selectedSection ? (
        <div className="p-8 text-center bg-slate-900/60 border border-slate-800 rounded-3xl space-y-3 shadow-xl">
          <div className="w-12 h-12 mx-auto rounded-2xl bg-emerald-500/10 border border-emerald-500/20 flex items-center justify-center text-emerald-400 font-bold text-lg">
            3
          </div>
          <h3 className="text-base font-bold text-white">Step 3: Select Class Section</h3>
          <p className="text-xs text-slate-400 max-w-md mx-auto">
            Department selected. Now select a Class Section (e.g. CS-6A) to display the master timetable grid.
          </p>
        </div>
      ) : (
        /* Timetable Master Grid: Days on Left, Periods on Top */
        <Card className="overflow-hidden">
          <CardHeader className="flex flex-row items-center justify-between">
            <div>
              <CardTitle>
                {perspective === 'STUDENT_CLASS'
                  ? `${selectedDept} - ${selectedSection} Timetable Grid`
                  : perspective === 'FACULTY_PERSONAL'
                  ? `Faculty Schedule: ${selectedFaculty}`
                  : `Room Schedule: ${selectedRoom}`}
              </CardTitle>
              <CardDescription>
                {canManageTimetable
                  ? 'Days listed on left • Periods 1 to 7 & Breaks across top • Click any slot to edit or create entries'
                  : 'Days listed on left • Periods 1 to 7 & Breaks across top • View-only course schedule'}
              </CardDescription>
            </div>
            {canManageTimetable && (
              <Badge variant="purple" className="hidden sm:inline-flex">
                Full Creation & Edit Control Enabled
              </Badge>
            )}
          </CardHeader>
        <CardContent className="p-0 overflow-x-auto">
          <table className="w-full border-collapse text-left text-xs min-w-[1100px]">
            <thead>
              <tr className="bg-slate-950/90 border-b border-slate-800 text-slate-400 font-semibold uppercase">
                <th className="p-3.5 w-32 border-r border-slate-800 text-center bg-slate-950">
                  <span className="text-[11px] font-extrabold text-slate-300 font-mono">DAY \ PERIOD</span>
                </th>
                {timeSlots.map((slot) => (
                  <th
                    key={slot.id}
                    className={`p-3.5 border-r border-slate-800 last:border-r-0 text-center min-w-[130px] ${
                      slot.isBreak ? 'bg-amber-500/10 text-amber-300' : 'bg-slate-950/60'
                    }`}
                  >
                    <div className={`font-mono text-xs font-extrabold ${slot.isBreak ? 'text-amber-400' : 'text-indigo-400'}`}>
                      {slot.periodName}
                    </div>
                    <div className={`text-[10px] font-mono normal-case mt-0.5 ${slot.isBreak ? 'text-amber-300/80' : 'text-slate-400'}`}>
                      {slot.time}
                    </div>
                  </th>
                ))}
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60">
              {days.map((day) => (
                <tr key={day} className="hover:bg-slate-900/30 transition-colors">
                  {/* Left Side: Day Header */}
                  <td className="p-3.5 font-mono text-xs font-bold text-slate-200 bg-slate-950/80 border-r border-slate-800 text-center align-middle uppercase tracking-wider">
                    {day}
                  </td>

                  {/* Top Columns: Periods & Breaks */}
                  {timeSlots.map((slot) => {
                    if (slot.isBreak) {
                      return (
                        <td key={slot.id} className="p-2 border-r border-slate-800 bg-amber-500/5 text-center align-middle">
                          <div className="p-2.5 rounded-2xl bg-amber-500/10 border border-amber-500/20 text-amber-300 text-[10px] font-bold flex flex-col items-center justify-center gap-1 h-full min-h-[90px]">
                            <span className="text-center leading-tight">{slot.breakTitle}</span>
                          </div>
                        </td>
                      );
                    }

                    const entry = getEntryForSlot(day, slot.id);

                    return (
                      <td
                        key={slot.id}
                        onClick={() => handleCellClick(day, slot.id, slot.isBreak)}
                        className="p-2 border-r border-slate-800 last:border-r-0 align-top min-w-[140px] cursor-pointer hover:bg-indigo-950/20 transition-colors"
                      >
                        {entry ? (
                          <div
                            className="p-3 rounded-2xl border transition-all hover:scale-[1.02] shadow-lg space-y-1.5 cursor-pointer group relative overflow-hidden h-full min-h-[90px]"
                            style={{
                              backgroundColor: `${entry.colorCode}15`,
                              borderColor: `${entry.colorCode}40`,
                            }}
                          >

                            <div className="flex items-center justify-between">
                              <span className="font-mono font-bold text-xs" style={{ color: entry.colorCode }}>
                                {entry.subjectCode}
                              </span>
                              <Badge variant={entry.roomType === 'LABORATORY' ? 'purple' : 'info'}>
                                {entry.roomCode}
                              </Badge>
                            </div>
                            <h5 className="font-bold text-white text-xs leading-tight line-clamp-1">{entry.subjectName}</h5>
                            <div className="text-[11px] text-slate-400 space-y-0.5">
                              <p className="flex items-center gap-1"><Users className="w-3 h-3 text-slate-400" /> {entry.facultyName}</p>
                              <p className="flex items-center gap-1 text-[10px] text-slate-500 font-mono"><MapPin className="w-3 h-3 text-emerald-400" /> {entry.sectionName}</p>
                            </div>

                            {/* Subtle Action Hover Hint */}
                            <div className="absolute inset-0 bg-slate-950/70 opacity-0 group-hover:opacity-100 transition-opacity flex items-center justify-center gap-1 text-[10px] font-bold text-white">
                              {canManageTimetable ? (
                                <>
                                  <Edit3 className="w-3.5 h-3.5 text-indigo-400" />
                                  <span>Edit / Delete</span>
                                </>
                              ) : (
                                <>
                                  <Eye className="w-3.5 h-3.5 text-cyan-400" />
                                  <span>View Details</span>
                                </>
                              )}
                            </div>
                          </div>
                        ) : (
                          <div className="h-full min-h-[90px] rounded-2xl border border-dashed border-slate-800/60 flex items-center justify-center text-slate-600 text-[11px]">
                            Vacant Slot
                          </div>
                        )}
                      </td>
                    );
                  })}
                </tr>
              ))}
            </tbody>
          </table>
        </CardContent>
      </Card>
      )}

      {/* Class Slot View / Edit Modal */}

      {selectedEntry && (
        <Modal
          isOpen={isSlotModalOpen}
          onClose={() => setIsSlotModalOpen(false)}
          title={
            canManageTimetable
              ? isEditing
                ? `Edit Schedule Entry (${selectedEntry.subjectCode})`
                : `Class Details & Control (${selectedEntry.subjectCode})`
              : `Class Details (${selectedEntry.subjectCode})`
          }
        >

          {canManageTimetable && isEditing ? (
            /* ADMIN / HOD EDIT FORM */
            <form onSubmit={handleSaveSlot} className="space-y-4 pt-1">
              <Input
                label="Subject Code"
                value={editSubjectCode}
                onChange={(e) => setEditSubjectCode(e.target.value)}
                required
              />
              <Input
                label="Subject Name"
                value={editSubjectName}
                onChange={(e) => setEditSubjectName(e.target.value)}
                required
              />
              <Input
                label="Assigned Faculty"
                value={editFacultyName}
                onChange={(e) => setEditFacultyName(e.target.value)}
                required
              />
              <div className="grid grid-cols-2 gap-3">
                <Input
                  label="Room Allocation"
                  value={editRoomCode}
                  onChange={(e) => setEditRoomCode(e.target.value)}
                  required
                />
                <Input
                  label="Section / Batch"
                  value={editSectionName}
                  onChange={(e) => setEditSectionName(e.target.value)}
                  required
                />
              </div>

              <div className="flex justify-between items-center pt-3 border-t border-slate-800">
                <Button type="button" variant="danger" leftIcon={<Trash2 className="w-3.5 h-3.5" />} onClick={handleDeleteSlot}>
                  Delete Entry
                </Button>
                <div className="flex gap-2">
                  <Button type="button" variant="ghost" onClick={() => setIsEditing(false)}>
                    Cancel
                  </Button>
                  <Button type="submit" variant="primary">
                    Save Changes
                  </Button>
                </div>
              </div>
            </form>
          ) : (
            /* READ-ONLY VIEW (FACULTY / STUDENT) OR ADMIN DETAIL OVERVIEW */
            <div className="space-y-4 pt-1">
              <div className="p-4 bg-slate-950 rounded-2xl border border-slate-800 space-y-3">
                <div className="flex items-center justify-between">
                  <span className="font-mono text-sm font-bold text-indigo-400">{selectedEntry.subjectCode}</span>
                  <Badge variant="purple">{selectedEntry.roomType || 'CLASSROOM'}</Badge>
                </div>
                <h3 className="text-base font-extrabold text-white">{selectedEntry.subjectName}</h3>
                
                <div className="grid grid-cols-2 gap-3 pt-2 text-xs border-t border-slate-800/80">
                  <div>
                    <span className="text-slate-500 font-medium block">Faculty Instructor</span>
                    <span className="text-slate-200 font-semibold flex items-center gap-1 mt-0.5">
                      <Users className="w-3.5 h-3.5 text-indigo-400" /> {selectedEntry.facultyName}
                    </span>
                  </div>
                  <div>
                    <span className="text-slate-500 font-medium block">Room Location</span>
                    <span className="text-slate-200 font-semibold flex items-center gap-1 mt-0.5">
                      <Building2 className="w-3.5 h-3.5 text-emerald-400" /> {selectedEntry.roomCode}
                    </span>
                  </div>
                  <div>
                    <span className="text-slate-500 font-medium block">Target Section</span>
                    <span className="text-slate-200 font-semibold flex items-center gap-1 mt-0.5">
                      <MapPin className="w-3.5 h-3.5 text-cyan-400" /> {selectedEntry.sectionName}
                    </span>
                  </div>
                  <div>
                    <span className="text-slate-500 font-medium block">Day & Time</span>
                    <span className="text-slate-200 font-semibold flex items-center gap-1 mt-0.5">
                      <BookOpen className="w-3.5 h-3.5 text-purple-400" /> {selectedEntry.dayOfWeek}
                    </span>
                  </div>
                </div>
              </div>

              {canManageTimetable ? (
                <div className="flex justify-between items-center pt-2">
                  <Button variant="danger" leftIcon={<Trash2 className="w-3.5 h-3.5" />} onClick={handleDeleteSlot}>
                    Delete Entry
                  </Button>
                  <Button variant="primary" leftIcon={<Edit3 className="w-3.5 h-3.5" />} onClick={() => setIsEditing(true)}>
                    Edit Class Slot
                  </Button>
                </div>
              ) : (
                <div className="p-3 bg-slate-950/60 rounded-xl border border-slate-800 text-[11px] text-slate-400 flex items-center justify-between">
                  <span>View-Only Schedule Access</span>
                  <Badge variant="info">ReadOnly</Badge>
                </div>
              )}
            </div>
          )}
        </Modal>
      )}

      {/* CREATE NEW TIMETABLE SLOT MODAL (ADMIN & HOD ONLY) */}
      {canManageTimetable && (
        <Modal
          isOpen={isCreateModalOpen}
          onClose={() => setIsCreateModalOpen(false)}
          title={`Create Timetable Slot (${createDay})`}
        >
          <form onSubmit={handleCreateNewSlot} className="space-y-4 pt-1">
            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="text-xs font-semibold text-slate-300 mb-1 block">Target Department</label>
                <select
                  value={createDept}
                  onChange={(e) => {
                    setCreateDept(e.target.value);
                    const avail = departmentSectionsMap[e.target.value] || [];
                    if (avail.length > 0) setCreateSection(avail[0].value);
                  }}
                  className="w-full px-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs font-semibold text-white focus:outline-none focus:border-indigo-500"
                >
                  <option value="Computer Science & Engineering">Computer Science & Engg</option>
                  <option value="Information Technology">Information Technology</option>
                  <option value="Electronics & Communication">Electronics & Comm</option>
                  <option value="Mechanical Engineering">Mechanical Engineering</option>
                </select>
              </div>

              <div>
                <label className="text-xs font-semibold text-slate-300 mb-1 block">Target Class Section</label>
                <select
                  value={createSection}
                  onChange={(e) => setCreateSection(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs font-semibold text-white font-mono focus:outline-none focus:border-indigo-500"
                >
                  {(departmentSectionsMap[createDept] || []).map((sec) => (
                    <option key={sec.value} value={sec.value}>
                      {sec.label}
                    </option>
                  ))}
                </select>
              </div>
            </div>


            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="text-xs font-semibold text-slate-300 mb-1 block">Day of Week</label>
                <select
                  value={createDay}
                  onChange={(e) => setCreateDay(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs text-white focus:outline-none focus:border-indigo-500"
                >
                  {days.map((d) => (
                    <option key={d} value={d}>
                      {d}
                    </option>
                  ))}
                </select>
              </div>

              <div>
                <label className="text-xs font-semibold text-slate-300 mb-1 block">Period Slot</label>
                <select
                  value={createTimeSlotId}
                  onChange={(e) => setCreateTimeSlotId(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs text-white focus:outline-none focus:border-indigo-500"
                >
                  {timeSlots
                    .filter((s) => !s.isBreak)
                    .map((s) => (
                      <option key={s.id} value={s.id}>
                        {s.periodName} ({s.time})
                      </option>
                    ))}
                </select>
              </div>
            </div>

            <Input
              label="Subject Code"
              placeholder="e.g. CS-601"
              value={createSubjectCode}
              onChange={(e) => setCreateSubjectCode(e.target.value)}
              required
            />

            <Input
              label="Subject Name / Course Title"
              placeholder="e.g. Design & Analysis of Algorithms"
              value={createSubjectName}
              onChange={(e) => setCreateSubjectName(e.target.value)}
              required
            />

            <Input
              label="Assigned Faculty Instructor"
              placeholder="e.g. Dr. Sarah Jenkins"
              value={createFacultyName}
              onChange={(e) => setCreateFacultyName(e.target.value)}
              required
            />

            <div className="grid grid-cols-2 gap-3">
              <Input
                label="Room Location / Lab"
                placeholder="e.g. LH-101"
                value={createRoomCode}
                onChange={(e) => setCreateRoomCode(e.target.value)}
                required
              />

              <div>
                <label className="text-xs font-semibold text-slate-300 mb-1 block">Slot Type</label>
                <select
                  value={createEntryType}
                  onChange={(e) => setCreateEntryType(e.target.value as 'LECTURE' | 'LAB')}
                  className="w-full px-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs text-white focus:outline-none focus:border-indigo-500"
                >
                  <option value="LECTURE">Lecture Theory</option>
                  <option value="LAB">Practical Laboratory</option>
                </select>
              </div>
            </div>

            <div className="flex justify-end gap-2 pt-2 border-t border-slate-800">
              <Button type="button" variant="outline" onClick={() => setIsCreateModalOpen(false)}>
                Cancel
              </Button>
              <Button type="submit" variant="primary" leftIcon={<Zap className="w-3.5 h-3.5 text-yellow-300" />}>
                Create Period Slot
              </Button>
            </div>
          </form>
        </Modal>
      )}

      {/* GA & Conflict Modals (Only rendered if Admin or HOD) */}
      {canManageTimetable && (

        <>
          <GeneticAlgorithmConsoleModal isOpen={isGaModalOpen} onClose={() => dispatch(setGaModalOpen(false))} />
          <ConflictInspectorModal isOpen={isConflictModalOpen} onClose={() => dispatch(setConflictModalOpen(false))} />
        </>
      )}
    </div>
  );
};

