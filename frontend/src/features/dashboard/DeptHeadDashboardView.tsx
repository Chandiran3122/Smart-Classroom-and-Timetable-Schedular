import React, { useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { Card } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { addToast } from '../../store/slices/notificationSlice';
import { useNavigate } from 'react-router-dom';
import { CheckCircle } from 'lucide-react';

export const DeptHeadDashboardView: React.FC = () => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const { firstName, lastName, department } = useAppSelector((state) => state.auth);

  const [isLeaveModalOpen, setIsLeaveModalOpen] = useState(false);
  const [isApproved, setIsApproved] = useState(true);
  const [pendingLeaves, setPendingLeaves] = useState([
    { id: 'leave-101', faculty: 'Dr. Sarah Jenkins', subject: 'Database Systems (CS-301)', date: '2026-07-28', reason: 'Attending IEEE AI Conference', substitute: 'Prof. Alan Vance' }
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

  const displayName = `${firstName || 'HOD'} ${lastName || ''}`.trim();

  return (
    <div className="space-y-6">
      {/* Banner */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 bg-gradient-to-r from-purple-950/80 via-slate-900 to-indigo-950/60 p-6 rounded-3xl border border-purple-500/20 shadow-xl">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <Badge variant="purple">HOD Control Console</Badge>
            <span className="text-xs text-slate-400 font-mono">Department of {department || 'Computer Science & Engineering'}</span>
          </div>
          <h1 className="text-xl font-extrabold text-white">Welcome back, {displayName}</h1>
          <p className="text-xs text-slate-300"></p>
        </div>


        <div className="flex gap-2">
          <Button variant="glass" size="sm" onClick={() => setIsLeaveModalOpen(true)}>
            Review Leave Approvals ({pendingLeaves.length})
          </Button>
          <Button size="sm" onClick={handleApproveTimetable}>
            {isApproved ? 'Timetable Approved ✓' : 'Approve Department Timetable'}
          </Button>
        </div>
      </div>

      {/* Department KPIs */}
      <div className="grid grid-cols-1 sm:grid-cols-4 gap-4">
        <Card hoverEffect>
          <span className="text-xs font-semibold uppercase text-slate-400">Total CS Students</span>
          <div className="text-2xl font-extrabold text-white mt-1">680</div>
          <p className="text-xs text-emerald-400 mt-1">across 12 sections</p>
        </Card>
        <Card hoverEffect>
          <span className="text-xs font-semibold uppercase text-slate-400">CS Faculty Strength</span>
          <div className="text-2xl font-extrabold text-white mt-1">38</div>
          <p className="text-xs text-slate-400 mt-1">100% Workload Allocated</p>
        </Card>
        <Card hoverEffect>
          <span className="text-xs font-semibold uppercase text-slate-400">Lab Occupancy</span>
          <div className="text-2xl font-extrabold text-indigo-400 mt-1">94.2%</div>
          <p className="text-xs text-indigo-400 mt-1">R&D AI Lab & Network Lab</p>
        </Card>
        <Card hoverEffect>
          <span className="text-xs font-semibold uppercase text-slate-400">Timetable Status</span>
          <div className="text-2xl font-extrabold text-emerald-400 mt-1">{isApproved ? 'APPROVED' : 'PENDING'}</div>
          <p className="text-xs text-emerald-400 mt-1">Fitness score: 0.998</p>
        </Card>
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
