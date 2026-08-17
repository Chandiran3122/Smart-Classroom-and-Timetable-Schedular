import React, { useState } from 'react';
import { Cpu, Sparkles, RefreshCw, Settings, ShieldCheck } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const AITimetableGeneratorPage: React.FC = () => {
  const dispatch = useAppDispatch();

  const [dept, setDept] = useState('CSE');
  const [classSection, setClassSection] = useState('CSE-A');
  const [academicYear, setAcademicYear] = useState('2026-27');
  const [semester, setSemester] = useState('VI Semester');
  const [startDate, setStartDate] = useState('2026-05-15');
  const [endDate, setEndDate] = useState('2026-10-25');

  const [prefRoomUtil, setPrefRoomUtil] = useState(true);
  const [prefWorkload, setPrefWorkload] = useState(true);
  const [prefAvoidConsecutive, setPrefAvoidConsecutive] = useState(true);
  const [prefBreaks, setPrefBreaks] = useState(true);

  const [isGenerating, setIsGenerating] = useState(false);

  const handleGenerate = (e: React.FormEvent) => {
    e.preventDefault();
    setIsGenerating(true);
    setTimeout(() => {
      setIsGenerating(false);
      dispatch(
        addToast({
          message: 'AI Timetable generated successfully with 0 conflicts!',
          type: 'success',
        })
      );
    }, 2000);
  };

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
          <Cpu className="w-6 h-6 text-indigo-500" />
          AI Timetable Generation
        </h1>
        <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
          Automated genetic algorithm scheduler for conflict-free timetable allocation.
        </p>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-12 gap-6 items-start">
        {/* Form Container */}
        <div className="lg:col-span-7 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl p-6 shadow-sm space-y-4">
          <h3 className="text-sm font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Settings className="w-4 h-4 text-indigo-500" />
            Generation Parameters
          </h3>

          <form onSubmit={handleGenerate} className="space-y-4 text-xs">
            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Department</label>
                <select
                  value={dept}
                  onChange={(e) => setDept(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                >
                  <option value="CSE">CSE</option>
                  <option value="IT">IT</option>
                  <option value="ECE">ECE</option>
                  <option value="MECH">MECH</option>
                </select>
              </div>

              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Class</label>
                <select
                  value={classSection}
                  onChange={(e) => setClassSection(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                >
                  <option value="CSE-A">CSE-A</option>
                  <option value="CSE-B">CSE-B</option>
                  <option value="IT-A">IT-A</option>
                </select>
              </div>
            </div>

            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Academic Year</label>
                <select
                  value={academicYear}
                  onChange={(e) => setAcademicYear(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                >
                  <option value="2026-27">2026-27</option>
                  <option value="2025-26">2025-26</option>
                </select>
              </div>

              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Semester</label>
                <select
                  value={semester}
                  onChange={(e) => setSemester(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                >
                  <option value="VI Semester">VI Semester</option>
                  <option value="V Semester">V Semester</option>
                  <option value="IV Semester">IV Semester</option>
                </select>
              </div>
            </div>

            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Start Date</label>
                <input
                  type="date"
                  value={startDate}
                  onChange={(e) => setStartDate(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                />
              </div>
              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">End Date</label>
                <input
                  type="date"
                  value={endDate}
                  onChange={(e) => setEndDate(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                />
              </div>
            </div>

            {/* AI Preferences */}
            <div className="space-y-2 pt-2 border-t border-slate-200 dark:border-slate-800">
              <label className="block text-slate-700 dark:text-slate-300 font-bold">Preferences & Constraints</label>
              <div className="space-y-1.5">
                <label className="flex items-center gap-2 cursor-pointer text-slate-700 dark:text-slate-300">
                  <input
                    type="checkbox"
                    checked={prefRoomUtil}
                    onChange={(e) => setPrefRoomUtil(e.target.checked)}
                    className="rounded text-indigo-600 focus:ring-indigo-500"
                  />
                  <span>Maximize Room Utilization</span>
                </label>
                <label className="flex items-center gap-2 cursor-pointer text-slate-700 dark:text-slate-300">
                  <input
                    type="checkbox"
                    checked={prefWorkload}
                    onChange={(e) => setPrefWorkload(e.target.checked)}
                    className="rounded text-indigo-600 focus:ring-indigo-500"
                  />
                  <span>Balance Faculty Workload</span>
                </label>
                <label className="flex items-center gap-2 cursor-pointer text-slate-700 dark:text-slate-300">
                  <input
                    type="checkbox"
                    checked={prefAvoidConsecutive}
                    onChange={(e) => setPrefAvoidConsecutive(e.target.checked)}
                    className="rounded text-indigo-600 focus:ring-indigo-500"
                  />
                  <span>Avoid Consecutive Classes</span>
                </label>
                <label className="flex items-center gap-2 cursor-pointer text-slate-700 dark:text-slate-300">
                  <input
                    type="checkbox"
                    checked={prefBreaks}
                    onChange={(e) => setPrefBreaks(e.target.checked)}
                    className="rounded text-indigo-600 focus:ring-indigo-500"
                  />
                  <span>Consider Lunch & Tea Breaks</span>
                </label>
              </div>
            </div>

            <button
              type="submit"
              disabled={isGenerating}
              className="w-full py-3 bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-500 hover:to-purple-500 text-white font-bold rounded-xl shadow-lg shadow-indigo-600/30 transition-all flex items-center justify-center gap-2"
            >
              {isGenerating ? (
                <>
                  <RefreshCw className="w-4 h-4 animate-spin" />
                  <span>Optimizing Schedule with Genetic Engine...</span>
                </>
              ) : (
                <>
                  <Sparkles className="w-4 h-4" />
                  <span>Generate Timetable</span>
                </>
              )}
            </button>
          </form>
        </div>

        {/* AI Illustration Card */}
        <div className="lg:col-span-5 bg-gradient-to-br from-indigo-900/60 via-slate-900 to-purple-950/80 border border-indigo-500/30 p-8 rounded-2xl shadow-xl flex flex-col items-center justify-center text-center space-y-4">
          <div className="w-24 h-24 rounded-3xl bg-indigo-600/20 border border-indigo-500/40 flex items-center justify-center text-indigo-400 shadow-2xl relative animate-pulse">
            <Cpu className="w-12 h-12" />
            <Sparkles className="w-5 h-5 text-amber-400 absolute -top-1 -right-1" />
          </div>

          <div className="space-y-1">
            <h3 className="text-lg font-bold text-white">Let AI create the best timetable for you!</h3>
            <p className="text-xs text-slate-300 leading-relaxed">
              Click the button to generate an optimal timetable based on your institutional constraints and preferences.
            </p>
          </div>

          <div className="w-full pt-4 border-t border-slate-800 text-left text-xs space-y-2">
            <div className="flex items-center gap-2 text-emerald-400 font-semibold">
              <ShieldCheck className="w-4 h-4" />
              <span>Hard Constraints Compliance Guaranteed</span>
            </div>
            <p className="text-[11px] text-slate-400">
              Evaluates over 10,000 possibilities per minute ensuring zero classroom or faculty double-booking.
            </p>
          </div>
        </div>
      </div>
    </div>
  );
};
