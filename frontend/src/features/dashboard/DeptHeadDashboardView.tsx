import React, { useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { Card } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { addToast } from '../../store/slices/notificationSlice';
import { useNavigate } from 'react-router-dom';
import { Users, GraduationCap, BookOpen, Grid, Calendar, CheckCircle, Bell } from 'lucide-react';

export const DeptHeadDashboardView: React.FC = () => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const { firstName, lastName, department } = useAppSelector((state) => state.auth);

  const [isLeaveModalOpen, setIsLeaveModalOpen] = useState(false);
  const [isApproved, setIsApproved] = useState(true);
  const [pendingLeaves, setPendingLeaves] = useState([
    { id: 'leave-101', faculty: 'Dr. Sarah Jenkins', subject: 'Database Systems (CS-301)', date: '2026-05-15', reason: 'Attending IEEE AI Conference', substitute: 'Prof. Alan Vance' }
  ]);

  const handleApproveLeave = (id: string) => {
    setPendingLeaves((prev) => prev.filter((l) => l.id !== id));
    dispatch(addToast({ message: 'Faculty leave request approved & substitute assigned.', type: 'success' }));
    setIsLeaveModalOpen(false);
  };

  const handleApproveTimetable = () => {
    setIsApproved(true);
    dispatch(addToast({ message: 'Department Timetable officially signed off & published!', type: 'success' }));
  };

  const displayName = `${firstName || 'Dr.'} ${lastName || 'Smith'}`.trim();

  return (
    <div className="space-y-6">
      {/* Top Banner */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 bg-gradient-to-r from-indigo-950 via-slate-900 to-purple-950 p-6 rounded-3xl border border-indigo-500/20 shadow-xl">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <Badge variant="purple">Department Head Panel</Badge>
            <span className="text-xs text-slate-400 font-mono">{department || 'Computer Science & Engineering'}</span>
          </div>
          <h1 className="text-xl font-extrabold text-white">Dashboard - {displayName}</h1>
          <p className="text-xs text-slate-400 mt-1">Overview of department statistics, schedules, and resource allocations.</p>
        </div>

        <div className="flex gap-2">
          <Button variant="glass" size="sm" onClick={() => setIsLeaveModalOpen(true)}>
            Pending Approvals ({pendingLeaves.length})
          </Button>
          <Button size="sm" onClick={handleApproveTimetable}>
            {isApproved ? 'Timetable Approved ✓' : 'Approve Timetable'}
          </Button>
        </div>
      </div>

      {/* 4 Stats Cards (Matching Image 3) */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
        <Card hoverEffect className="p-5">
          <div className="flex items-center justify-between">
            <span className="text-xs font-semibold uppercase text-slate-400">Total Faculty</span>
            <Users className="w-5 h-5 text-indigo-400" />
          </div>
          <div className="text-2xl font-extrabold text-white mt-2">18</div>
          <p className="text-[11px] text-emerald-400 font-medium mt-1">+2 this month</p>
        </Card>

        <Card hoverEffect className="p-5">
          <div className="flex items-center justify-between">
            <span className="text-xs font-semibold uppercase text-slate-400">Total Students</span>
            <GraduationCap className="w-5 h-5 text-emerald-400" />
          </div>
          <div className="text-2xl font-extrabold text-white mt-2">240</div>
          <p className="text-[11px] text-emerald-400 font-medium mt-1">+15 this month</p>
        </Card>

        <Card hoverEffect className="p-5">
          <div className="flex items-center justify-between">
            <span className="text-xs font-semibold uppercase text-slate-400">Total Subjects</span>
            <BookOpen className="w-5 h-5 text-purple-400" />
          </div>
          <div className="text-2xl font-extrabold text-white mt-2">24</div>
          <p className="text-[11px] text-slate-400 font-medium mt-1">+1 this month</p>
        </Card>

        <Card hoverEffect className="p-5">
          <div className="flex items-center justify-between">
            <span className="text-xs font-semibold uppercase text-slate-400">Total Rooms</span>
            <Grid className="w-5 h-5 text-cyan-400" />
          </div>
          <div className="text-2xl font-extrabold text-white mt-2">12</div>
          <p className="text-[11px] text-slate-400 font-medium mt-1">No change</p>
        </Card>
      </div>

      {/* Analytics & Schedule Overview */}
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-6">
        {/* Timetable Overview Gauge */}
        <div className="lg:col-span-5 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-6 rounded-2xl shadow-sm flex flex-col items-center justify-center space-y-3">
          <h3 className="text-sm font-bold text-slate-900 dark:text-white">Timetable Overview</h3>
          <div className="relative w-36 h-36 flex items-center justify-center">
            <div className="w-32 h-32 rounded-full border-8 border-indigo-600 border-t-slate-200 dark:border-t-slate-800 flex items-center justify-center animate-spin-slow">
              <span className="text-2xl font-black text-indigo-500 font-mono">85%</span>
            </div>
          </div>
          <div className="flex justify-around w-full text-xs pt-2">
            <span className="flex items-center gap-1.5 text-indigo-400 font-semibold">
              <span className="w-2.5 h-2.5 rounded-full bg-indigo-600 inline-block" />
              Scheduled (85%)
            </span>
            <span className="flex items-center gap-1.5 text-slate-400">
              <span className="w-2.5 h-2.5 rounded-full bg-slate-300 dark:bg-slate-700 inline-block" />
              Remaining (15%)
            </span>
          </div>
        </div>

        {/* Today's Schedule Bar Chart */}
        <div className="lg:col-span-7 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-6 rounded-2xl shadow-sm space-y-4">
          <div className="flex items-center justify-between">
            <h3 className="text-sm font-bold text-slate-900 dark:text-white">Today's Schedule Overview</h3>
            <span className="text-xs text-indigo-400 font-mono">CSE Department</span>
          </div>
          <div className="h-44 flex items-end justify-between gap-3 pt-4 px-2 border-b border-slate-200 dark:border-slate-800">
            {[
              { day: 'Mon', count: 40 },
              { day: 'Tue', count: 60 },
              { day: 'Wed', count: 50 },
              { day: 'Thu', count: 70 },
              { day: 'Fri', count: 55 },
              { day: 'Sat', count: 30 },
            ].map((bar) => (
              <div key={bar.day} className="flex-1 flex flex-col items-center gap-1.5 h-full justify-end">
                <div
                  style={{ height: `${bar.count}%` }}
                  className="w-full max-w-[32px] bg-gradient-to-t from-indigo-600 to-purple-500 rounded-t-lg transition-all hover:brightness-125"
                />
                <span className="text-[10px] text-slate-400 font-mono">{bar.day}</span>
              </div>
            ))}
          </div>
        </div>
      </div>

      {/* Notices & Events */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-5 rounded-2xl shadow-sm space-y-3">
          <div className="flex items-center justify-between">
            <h3 className="text-xs font-bold text-slate-900 dark:text-white flex items-center gap-2">
              <Bell className="w-4 h-4 text-indigo-500" />
              Department Notices
            </h3>
            <button className="text-[11px] text-indigo-500 font-semibold hover:underline">View All</button>
          </div>
          <div className="space-y-2 text-xs">
            <div className="p-3 bg-slate-50 dark:bg-slate-950 rounded-xl border border-slate-200 dark:border-slate-800/80 flex items-center justify-between">
              <div>
                <p className="font-semibold text-slate-900 dark:text-white">Faculty Meeting on 15 May 2026</p>
                <p className="text-[10px] text-slate-400">May 12, 2026</p>
              </div>
            </div>
            <div className="p-3 bg-slate-50 dark:bg-slate-950 rounded-xl border border-slate-200 dark:border-slate-800/80 flex items-center justify-between">
              <div>
                <p className="font-semibold text-slate-900 dark:text-white">Curriculum Review on 20 May 2026</p>
                <p className="text-[10px] text-slate-400">May 10, 2026</p>
              </div>
            </div>
          </div>
        </div>

        <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-5 rounded-2xl shadow-sm space-y-3">
          <div className="flex items-center justify-between">
            <h3 className="text-xs font-bold text-slate-900 dark:text-white flex items-center gap-2">
              <Calendar className="w-4 h-4 text-purple-500" />
              Upcoming Events
            </h3>
            <button className="text-[11px] text-indigo-500 font-semibold hover:underline">View Calendar</button>
          </div>
          <div className="space-y-2 text-xs">
            <div className="p-3 bg-slate-50 dark:bg-slate-950 rounded-xl border border-slate-200 dark:border-slate-800/80 flex items-center justify-between">
              <div>
                <p className="font-semibold text-slate-900 dark:text-white">Faculty Meeting</p>
                <p className="text-[10px] text-slate-400">May 15, 2026</p>
              </div>
            </div>
            <div className="p-3 bg-slate-50 dark:bg-slate-950 rounded-xl border border-slate-200 dark:border-slate-800/80 flex items-center justify-between">
              <div>
                <p className="font-semibold text-slate-900 dark:text-white">Department Workshop</p>
                <p className="text-[10px] text-slate-400">May 28, 2026</p>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Leave Approval Modal */}
      <Modal isOpen={isLeaveModalOpen} onClose={() => setIsLeaveModalOpen(false)} title="Faculty Leave & Substitution Approval">
        <div className="space-y-4">
          {pendingLeaves.length === 0 ? (
            <p className="text-xs text-slate-400 py-4 text-center">No pending leave requests for approval.</p>
          ) : (
            pendingLeaves.map((leave) => (
              <div key={leave.id} className="p-4 bg-slate-950/80 rounded-2xl border border-slate-800 space-y-2">
                <div className="flex items-center justify-between">
                  <h4 className="font-bold text-sm text-white">{leave.faculty}</h4>
                  <Badge variant="purple">{leave.date}</Badge>
                </div>
                <p className="text-xs text-slate-400">Subject: <span className="text-indigo-400 font-semibold">{leave.subject}</span></p>
                <p className="text-xs text-slate-400">Reason: {leave.reason}</p>
                <p className="text-xs text-emerald-400 font-medium">Proposed Substitute: {leave.substitute}</p>
                <div className="flex justify-end gap-2 pt-2">
                  <Button size="sm" variant="outline" onClick={() => navigate('/faculty/substitutions')}>View Full Candidates</Button>
                  <Button size="sm" leftIcon={<CheckCircle className="w-3.5 h-3.5" />} onClick={() => handleApproveLeave(leave.id)}>Approve Leave</Button>
                </div>
              </div>
            ))
          )}
        </div>
      </Modal>
    </div>
  );
};

