import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAppSelector } from '../../store';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { QrCode, Clock, BookOpen, Users } from 'lucide-react';
import { facultyService, DynamicQRCodeToken } from '../../services/facultyService';

export const FacultyDashboardView: React.FC = () => {
  const navigate = useNavigate();
  const { firstName, lastName, department } = useAppSelector((state) => state.auth);


  const [isQrModalOpen, setIsQrModalOpen] = useState(false);
  const [qrTokenData, setQrTokenData] = useState<DynamicQRCodeToken | null>(null);
  const [isGenerating, setIsGenerating] = useState(false);
  const [countdown, setCountdown] = useState(15);

  const todayClasses = [
    { time: '09:00 - 10:00 AM', subject: 'CS-301: Database Management Systems', room: 'LH-101', section: 'CS-5A (62 Students)', status: 'UPCOMING' },
    { time: '11:15 - 01:15 PM', subject: 'CS-303: DBMS Laboratory', room: 'LAB-AI', section: 'CS-5A Batch 1 (30 Students)', status: 'SCHEDULED' },
    { time: '02:00 - 03:00 PM', subject: 'CS-401: Deep Learning Specialization', room: 'CR-204', section: 'CS-7A Elective', status: 'SCHEDULED' },
  ];

  const handleGenerateQR = async () => {
    setIsGenerating(true);
    try {
      const data = await facultyService.generateQRTendingSession('CS-301', 'LH-101');
      setQrTokenData(data);
      setCountdown(15);
      setIsQrModalOpen(true);
    } finally {
      setIsGenerating(false);
    }
  };

  const displayName = `${firstName || 'Faculty'} ${lastName || ''}`.trim();

  return (
    <div className="space-y-6">
      {/* Header Banner */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 bg-gradient-to-r from-slate-900 via-indigo-950/60 to-purple-950/40 p-6 rounded-3xl border border-slate-800 shadow-xl">
        <div>
          <div className="flex items-center gap-2 mb-1">
            <Badge variant="purple">Faculty Portal</Badge>
            <span className="text-xs text-slate-400 font-mono">Dept of {department || 'Computer Science & Engineering'}</span>
          </div>
          <h1 className="text-xl font-extrabold text-white">Welcome back, {displayName}</h1>
          <p className="text-xs text-slate-300"></p>
        </div>

        <div className="flex flex-wrap items-center gap-2">
          <Button
            variant="outline"
            leftIcon={<Users className="w-4 h-4 text-indigo-400" />}
            onClick={() => navigate('/admin/attendance')}
          >
            View Student Roster
          </Button>
          <Button leftIcon={<QrCode className="w-4 h-4 text-purple-300" />} onClick={handleGenerateQR} isLoading={isGenerating}>
            Start Smart QR Attendance
          </Button>
        </div>
      </div>



      {/* Workload Metric Gauges */}
      <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Weekly Lecture Hours</span>
            <BookOpen className="w-4 h-4 text-indigo-400" />
          </div>
          <div className="text-2xl font-extrabold text-white">12 / 14 hrs</div>
          <div className="w-full bg-slate-800 rounded-full h-1.5 mt-2">
            <div className="bg-indigo-500 h-1.5 rounded-full" style={{ width: '85%' }}></div>
          </div>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Lab & Tutorial Hours</span>
            <Clock className="w-4 h-4 text-purple-400" />
          </div>
          <div className="text-2xl font-extrabold text-white">8 / 10 hrs</div>
          <div className="w-full bg-slate-800 rounded-full h-1.5 mt-2">
            <div className="bg-purple-500 h-1.5 rounded-full" style={{ width: '80%' }}></div>
          </div>
        </Card>

        <Card hoverEffect>
          <div className="flex items-center justify-between text-slate-400 mb-1">
            <span className="text-xs font-semibold uppercase tracking-wider">Avg Student Attendance</span>
            <Users className="w-4 h-4 text-emerald-400" />
          </div>
          <div className="text-2xl font-extrabold text-emerald-400">93.8%</div>
          <p className="text-xs text-slate-400 mt-1">High engagement rate</p>
        </Card>
      </div>

      {/* Today's Schedule Table */}
      <Card>
        <CardHeader>
          <div>
            <CardTitle>Today's Teaching Timetable</CardTitle>
            <CardDescription>26th July 2026 • Synchronized with AI Scheduler</CardDescription>
          </div>
          <Badge variant="info">3 Classes Scheduled</Badge>
        </CardHeader>
        <CardContent className="space-y-3">
          {todayClasses.map((cls, idx) => (
            <div key={idx} className="flex flex-col sm:flex-row sm:items-center justify-between p-4 rounded-2xl bg-slate-950/70 border border-slate-800/80 gap-3">
              <div className="flex items-start gap-3">
                <div className="p-2.5 bg-indigo-600/10 text-indigo-400 rounded-xl border border-indigo-500/20 shrink-0">
                  <Clock className="w-5 h-5" />
                </div>
                <div>
                  <h4 className="text-sm font-bold text-white">{cls.subject}</h4>
                  <div className="flex items-center gap-3 text-xs text-slate-400 mt-1">
                    <span className="font-semibold text-slate-200">{cls.time}</span>
                    <span>•</span>
                    <span>Room: <strong className="text-indigo-300">{cls.room}</strong></span>
                    <span>•</span>
                    <span>{cls.section}</span>
                  </div>
                </div>
              </div>
              <Button size="sm" variant="outline" leftIcon={<QrCode className="w-3.5 h-3.5" />} onClick={handleGenerateQR}>
                QR Scanner
              </Button>
            </div>
          ))}
        </CardContent>
      </Card>

      {/* Dynamic QR Code Modal */}
      <Modal isOpen={isQrModalOpen} onClose={() => setIsQrModalOpen(false)} title="Smart QR Attendance Verification" subtitle="Live 15-second decaying token for geofenced student check-in">
        <div className="flex flex-col items-center justify-center p-6 space-y-4 text-center">
          {qrTokenData && (
            <div className="p-4 bg-white rounded-2xl shadow-2xl border-4 border-indigo-600">
              <img src={qrTokenData.qrDataUrl} alt="Dynamic QR Code" className="w-56 h-56" />
            </div>
          )}
          <div className="space-y-1">
            <span className="inline-block px-3 py-1 bg-amber-500/10 text-amber-400 text-xs font-mono font-bold rounded-full border border-amber-500/20">
              Token Token: {qrTokenData?.token} (Decays in {countdown}s)
            </span>
            <p className="text-xs text-slate-400">Students must scan via Student Portal within LH-101 geofence radius.</p>
          </div>
        </div>
      </Modal>
    </div>
  );
};
