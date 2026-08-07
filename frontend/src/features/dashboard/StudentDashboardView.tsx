import React, { useState } from 'react';
import { useAppSelector } from '../../store';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { QrCode, BookOpen, GraduationCap, Award, CheckCircle2, MapPin } from 'lucide-react';
import { StudentQRAttendanceModal } from '../student/StudentQRAttendanceModal';

export const StudentDashboardView: React.FC = () => {
  const { firstName, lastName } = useAppSelector((state) => state.auth);
  const [isCheckinModalOpen, setIsCheckinModalOpen] = useState(false);
  const [attendanceCount, setAttendanceCount] = useState(92.5);

  const displayName = `${firstName || 'Student'} ${lastName || ''}`.trim();

  return (
    <div className="space-y-6">
      {/* Header Banner */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 bg-gradient-to-r from-indigo-950/80 via-slate-900 to-purple-950/60 p-6 rounded-3xl border border-indigo-500/20 shadow-2xl">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <Badge variant="success" pulse>Good Standing</Badge>
            <span className="text-xs text-slate-400 font-mono">B.Tech Computer Science • Semester 5</span>
          </div>
          <h1 className="text-xl font-extrabold text-white">Welcome back, {displayName} (Roll #: 2024-CS-089)</h1>
          <p className="text-xs text-slate-300">Live attendance check-in ready for current classroom lecture.</p>
        </div>
        <Button
          leftIcon={<QrCode className="w-4 h-4 text-white" />}
          onClick={() => setIsCheckinModalOpen(true)}
          className="shadow-lg shadow-indigo-600/30"
        >
          Scan Attendance QR / Enter Passcode
        </Button>
      </div>

      {/* Student Metrics */}
      <div className="grid grid-cols-1 sm:grid-cols-4 gap-4">
        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Overall CGPA</span>
            <Award className="w-4 h-4 text-emerald-400" />
          </div>
          <div className="text-2xl font-extrabold text-emerald-400">3.88</div>
          <p className="text-xs text-slate-400 mt-1">Rank #4 in Department</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Attendance %</span>
            <CheckCircle2 className="w-4 h-4 text-indigo-400" />
          </div>
          <div className="text-2xl font-extrabold text-indigo-400">{attendanceCount.toFixed(1)}%</div>
          <p className="text-xs text-emerald-400 mt-1">Above 75% threshold</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Registered Courses</span>
            <BookOpen className="w-4 h-4 text-purple-400" />
          </div>
          <div className="text-2xl font-extrabold text-white">6 Courses</div>
          <p className="text-xs text-slate-400 mt-1">22 Weekly Credits</p>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Elective Bidding</span>
            <GraduationCap className="w-4 h-4 text-sky-400" />
          </div>
          <div className="text-2xl font-extrabold text-sky-400">CS-401</div>
          <p className="text-xs text-sky-400 mt-1">Deep Learning Allocated</p>
        </Card>
      </div>

      {/* Upcoming Class Schedule */}
      <Card>
        <CardHeader>
          <div>
            <CardTitle>My Today's Class Schedule</CardTitle>
            <CardDescription>Section CS-5A • Lecture & Laboratory Allocations</CardDescription>
          </div>
          <Badge variant="purple">Live Updates</Badge>
        </CardHeader>
        <CardContent className="space-y-3">
          {[
            { subject: 'CS-301: Database Management Systems', faculty: 'Dr. Sarah Jenkins', time: '08:45 - 09:35 AM', room: 'LH-101', type: 'THEORY' },
            { subject: 'CS-302: Design & Analysis of Algorithms', faculty: 'Prof. Alan Vance', time: '09:35 - 10:25 AM', room: 'CR-204', type: 'THEORY' },
            { subject: 'CS-303: DBMS Laboratory (Batch 1)', faculty: 'Dr. Sarah Jenkins', time: '10:45 - 12:25 PM', room: 'LAB-AI', type: 'LAB' },
          ].map((cls, idx) => (
            <div key={idx} className="flex items-center justify-between p-4 rounded-2xl bg-slate-950/70 border border-slate-800 hover:border-indigo-500/40 transition-colors">
              <div className="space-y-1">
                <div className="flex items-center gap-2">
                  <h4 className="text-sm font-bold text-white">{cls.subject}</h4>
                  <Badge variant={cls.type === 'LAB' ? 'purple' : 'info'}>{cls.type}</Badge>
                </div>
                <div className="flex items-center gap-3 text-xs text-slate-400">
                  <span>Faculty: <strong className="text-slate-200">{cls.faculty}</strong></span>
                  <span>•</span>
                  <span>Time: <strong className="text-indigo-300">{cls.time}</strong></span>
                  <span>•</span>
                  <span className="flex items-center gap-1"><MapPin className="w-3 h-3 text-emerald-400" /> {cls.room}</span>
                </div>
              </div>
              <Button
                size="sm"
                variant="outline"
                leftIcon={<QrCode className="w-3.5 h-3.5 text-indigo-400" />}
                onClick={() => setIsCheckinModalOpen(true)}
              >
                Mark Attendance
              </Button>
            </div>
          ))}
        </CardContent>
      </Card>

      {/* Interactive QR & Faculty Session Code Attendance Check-In Modal */}
      <StudentQRAttendanceModal
        isOpen={isCheckinModalOpen}
        onClose={() => setIsCheckinModalOpen(false)}
        onSuccess={() => setAttendanceCount((prev) => Math.min(100, prev + 0.5))}
      />
    </div>
  );
};

