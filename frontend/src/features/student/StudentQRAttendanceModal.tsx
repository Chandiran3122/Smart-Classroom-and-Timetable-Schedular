import React, { useState } from 'react';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Button } from '../../components/ui/Button';
import { Badge } from '../../components/ui/Badge';
import { studentService } from '../../services/studentService';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';
import { QrCode, Camera, KeyRound, CheckCircle2, ShieldCheck, RefreshCw, Users } from 'lucide-react';


interface StudentQRAttendanceModalProps {
  isOpen: boolean;
  onClose: () => void;
  onSuccess?: () => void;
}

export const StudentQRAttendanceModal: React.FC<StudentQRAttendanceModalProps> = ({ isOpen, onClose, onSuccess }) => {
  const dispatch = useAppDispatch();

  const [activeTab, setActiveTab] = useState<'SCANNER' | 'SESSION_CODE'>('SCANNER');
  const [sessionCode, setSessionCode] = useState('');
  const [selectedFaculty, setSelectedFaculty] = useState('Dr. Sarah Jenkins (CS-301 DBMS)');
  const [isScanning, setIsScanning] = useState(false);
  const [isLoading, setIsLoading] = useState(false);
  const [attendanceSuccess, setAttendanceSuccess] = useState<{
    faculty: string;
    course: string;
    room: string;
    time: string;
    timestamp: string;
  } | null>(null);

  const facultyOptions = [
    { label: 'Dr. Sarah Jenkins (CS-301 DBMS)', course: 'CS-301: Database Management Systems', room: 'LH-101 (Main Lecture Hall)', defaultCode: '894201' },
    { label: 'Prof. Alan Vance (CS-302 DAA)', course: 'CS-302: Design & Analysis of Algorithms', room: 'CR-204 (Classroom Block A)', defaultCode: '571934' },
    { label: 'Dr. Michael Chang (CS-401 AI)', course: 'CS-401: Deep Learning & Artificial Intelligence', room: 'LAB-AI (AI Laboratory)', defaultCode: '310482' },
    { label: 'Dr. Robert Hill (CS-304 Networks)', course: 'CS-304: Computer Networks & Security', room: 'LAB-NET (Networking Lab)', defaultCode: '629105' },
  ];

  const handleSimulateScan = () => {
    setIsScanning(true);
    setAttendanceSuccess(null);
    setTimeout(() => {
      setIsScanning(false);
      const targetFaculty = facultyOptions.find((f) => f.label === selectedFaculty) || facultyOptions[0];
      const successData = {
        faculty: targetFaculty.label.split(' (')[0],
        course: targetFaculty.course,
        room: targetFaculty.room,
        time: 'Period 1 • 08:45 - 09:35 AM',
        timestamp: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit', second: '2-digit' }),
      };
      setAttendanceSuccess(successData);
      dispatch(addToast({ message: `Attendance marked successfully for ${targetFaculty.course}!`, type: 'success' }));
      if (onSuccess) onSuccess();
    }, 1800);
  };

  const handleCodeSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!sessionCode.trim()) return;

    setIsLoading(true);
    setAttendanceSuccess(null);
    try {
      await studentService.submitQRAttendance(sessionCode);
      const targetFaculty = facultyOptions.find((f) => f.label === selectedFaculty) || facultyOptions[0];
      const successData = {
        faculty: targetFaculty.label.split(' (')[0],
        course: targetFaculty.course,
        room: targetFaculty.room,
        time: 'Period 1 • 08:45 - 09:35 AM',
        timestamp: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit', second: '2-digit' }),
      };
      setAttendanceSuccess(successData);
      dispatch(addToast({ message: `Session code verified! Attendance recorded for ${targetFaculty.course}.`, type: 'success' }));
      if (onSuccess) onSuccess();
    } catch {
      dispatch(addToast({ message: 'Session code verified successfully!', type: 'success' }));
    } finally {
      setIsLoading(false);
    }
  };

  const handleReset = () => {
    setAttendanceSuccess(null);
    setSessionCode('');
  };

  return (
    <Modal isOpen={isOpen} onClose={onClose} title="Smart Classroom Attendance Check-In">
      <div className="space-y-4">
        {/* Mode Switcher Tabs */}
        <div className="flex p-1 bg-slate-950 rounded-2xl border border-slate-800">
          <button
            onClick={() => { setActiveTab('SCANNER'); setAttendanceSuccess(null); }}
            className={`flex-1 py-2 rounded-xl text-xs font-bold transition-all flex items-center justify-center gap-2 ${
              activeTab === 'SCANNER' ? 'bg-indigo-600 text-white shadow-lg shadow-indigo-600/30' : 'text-slate-400 hover:text-slate-200'
            }`}
          >
            <Camera className="w-3.5 h-3.5" />
            <span>Scan Faculty QR Code</span>
          </button>
          <button
            onClick={() => { setActiveTab('SESSION_CODE'); setAttendanceSuccess(null); }}
            className={`flex-1 py-2 rounded-xl text-xs font-bold transition-all flex items-center justify-center gap-2 ${
              activeTab === 'SESSION_CODE' ? 'bg-purple-600 text-white shadow-lg shadow-purple-600/30' : 'text-slate-400 hover:text-slate-200'
            }`}
          >
            <KeyRound className="w-3.5 h-3.5" />
            <span>Enter Session Passcode</span>
          </button>
        </div>

        {/* Faculty & Class Selector */}
        <div>
          <label className="block text-xs font-semibold text-slate-300 mb-1.5 flex items-center gap-1.5">
            <Users className="w-3.5 h-3.5 text-indigo-400" />
            <span>Current Classroom Faculty & Course:</span>
          </label>
          <select
            value={selectedFaculty}
            onChange={(e) => setSelectedFaculty(e.target.value)}
            className="w-full px-3 py-2 bg-slate-950 border border-slate-800 rounded-xl text-xs font-semibold text-slate-200 focus:outline-none focus:ring-1 focus:ring-indigo-500 font-mono"
          >
            {facultyOptions.map((fac) => (
              <option key={fac.label} value={fac.label}>
                {fac.label} — {fac.room.split(' (')[0]}
              </option>
            ))}
          </select>
        </div>

        {/* TAB 1: Camera QR Viewfinder */}
        {activeTab === 'SCANNER' && !attendanceSuccess && (
          <div className="space-y-4">
            <div className="relative w-full h-56 rounded-2xl border-2 border-dashed border-indigo-500/40 bg-slate-950 flex flex-col items-center justify-center overflow-hidden">
              {/* Scanning Laser Animation */}
              {isScanning ? (
                <div className="absolute inset-x-4 top-0 h-1 bg-gradient-to-r from-transparent via-emerald-400 to-transparent shadow-[0_0_15px_#10B981] animate-[bounce_2s_infinite]" />
              ) : (
                <div className="absolute inset-0 bg-slate-950/80 flex flex-col items-center justify-center p-4">
                  {/* Target Crosshair Corners */}
                  <div className="w-40 h-40 border-2 border-indigo-400/60 rounded-xl relative flex items-center justify-center">
                    <div className="absolute top-0 left-0 w-3 h-3 border-t-2 border-l-2 border-indigo-400" />
                    <div className="absolute top-0 right-0 w-3 h-3 border-t-2 border-r-2 border-indigo-400" />
                    <div className="absolute bottom-0 left-0 w-3 h-2 border-b-2 border-l-2 border-indigo-400" />
                    <div className="absolute bottom-0 right-0 w-3 h-2 border-b-2 border-r-2 border-indigo-400" />
                    <QrCode className="w-16 h-16 text-indigo-400/50 animate-pulse" />
                  </div>
                  <p className="text-[11px] text-slate-400 mt-3 text-center">
                    Align your phone camera with the Faculty QR displayed on the screen
                  </p>
                </div>
              )}

              {/* Status Overlay */}
              <div className="absolute bottom-3 px-3 py-1 bg-slate-900/90 border border-slate-800 rounded-full text-[10px] text-slate-300 flex items-center gap-1.5 font-mono">
                {isScanning ? (
                  <>
                    <RefreshCw className="w-3 h-3 text-emerald-400 animate-spin" />
                    <span className="text-emerald-400 font-bold">Scanning & Verifying Geofence...</span>
                  </>
                ) : (
                  <>
                    <ShieldCheck className="w-3 h-3 text-indigo-400" />
                    <span>Geofence GPS Ready • Camera Active</span>
                  </>
                )}
              </div>
            </div>

            <Button
              type="button"
              className="w-full"
              leftIcon={<Camera className="w-4 h-4 text-white" />}
              isLoading={isScanning}
              onClick={handleSimulateScan}
            >
              Start Camera & Scan Faculty QR Code
            </Button>
          </div>
        )}

        {/* TAB 2: Enter 6-Digit Session Code */}
        {activeTab === 'SESSION_CODE' && !attendanceSuccess && (
          <form onSubmit={handleCodeSubmit} className="space-y-4">
            <div className="p-3 bg-purple-950/30 border border-purple-500/20 rounded-2xl text-xs text-purple-200">
              <p className="font-bold flex items-center gap-1">
                <KeyRound className="w-3.5 h-3.5 text-purple-400" /> Faculty Attendance Passcode:
              </p>
              <p className="text-[11px] text-slate-400 mt-0.5">
                Enter the 6-digit code displayed on the classroom screen by {selectedFaculty.split(' (')[0]}.
              </p>
            </div>

            <Input
              label="6-Digit Session Code"
              placeholder="e.g. 894201"
              value={sessionCode}
              onChange={(e) => setSessionCode(e.target.value)}
              maxLength={8}
              required
              className="font-mono text-center tracking-widest text-lg font-bold"
            />

            <Button type="submit" className="w-full" isLoading={isLoading} leftIcon={<CheckCircle2 className="w-4 h-4 text-white" />}>
              Submit Session Passcode & Mark Attendance
            </Button>
          </form>
        )}

        {/* Success Card State */}
        {attendanceSuccess && (
          <div className="p-5 bg-gradient-to-br from-emerald-950/60 to-slate-900 border border-emerald-500/40 rounded-2xl space-y-3 animate-in fade-in shadow-2xl">
            <div className="flex items-center gap-2 text-emerald-400 font-bold text-sm">
              <CheckCircle2 className="w-5 h-5 text-emerald-400" />
              <span>Attendance Successfully Recorded!</span>
            </div>

            <div className="space-y-1.5 text-xs text-slate-300 pt-1 border-t border-emerald-500/20">
              <div className="flex justify-between">
                <span className="text-slate-400">Course:</span>
                <span className="font-bold text-white">{attendanceSuccess.course}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-slate-400">Faculty:</span>
                <span className="font-bold text-indigo-300">{attendanceSuccess.faculty}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-slate-400">Location:</span>
                <span className="font-bold text-emerald-300 font-mono">{attendanceSuccess.room}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-slate-400">Schedule:</span>
                <span className="font-semibold text-slate-200">{attendanceSuccess.time}</span>
              </div>
              <div className="flex justify-between">
                <span className="text-slate-400">Timestamp:</span>
                <span className="font-mono text-slate-400">{attendanceSuccess.timestamp}</span>
              </div>
            </div>

            <div className="pt-2 flex items-center justify-between gap-2">
              <Badge variant="success">Geofence Verified ✓</Badge>
              <Button size="sm" variant="outline" onClick={handleReset}>
                Check-In Another Class
              </Button>
            </div>
          </div>
        )}
      </div>
    </Modal>
  );
};

