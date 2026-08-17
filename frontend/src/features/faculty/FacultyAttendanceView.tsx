import React, { useState } from 'react';
import { CheckCircle2, XCircle, Download, Save, Calendar } from 'lucide-react';

export const FacultyAttendanceView: React.FC = () => {
  const [selectedClass, setSelectedClass] = useState('CSE-A');
  const [selectedSubject, setSelectedSubject] = useState('Data Structures and Algorithms');

  const [studentAttendance, setStudentAttendance] = useState([
    { roll: '21CS001', name: 'John Doe', mon: true, wed: true, fri: true, overall: 100 },
    { roll: '21CS002', name: 'Jane Smith', mon: true, wed: true, fri: true, overall: 100 },
    { roll: '21CS003', name: 'Mark Johnson', mon: true, wed: false, fri: true, overall: 67 },
    { roll: '21CS004', name: 'Emily Davis', mon: true, wed: true, fri: true, overall: 100 },
    { roll: '21CS005', name: 'Michael Brown', mon: true, wed: true, fri: true, overall: 100 },
    { roll: '21CS006', name: 'Sarah Wilson', mon: true, wed: true, fri: false, overall: 67 },
    { roll: '21CS007', name: 'David Lee', mon: true, wed: false, fri: true, overall: 67 },
  ]);

  const toggleStatus = (roll: string, day: 'mon' | 'wed' | 'fri') => {
    setStudentAttendance((prev) =>
      prev.map((s) => {
        if (s.roll === roll) {
          const updatedDay = !s[day];
          const newMon = day === 'mon' ? updatedDay : s.mon;
          const newWed = day === 'wed' ? updatedDay : s.wed;
          const newFri = day === 'fri' ? updatedDay : s.fri;
          const count = (newMon ? 1 : 0) + (newWed ? 1 : 0) + (newFri ? 1 : 0);
          const overall = Math.round((count / 3) * 100);
          return { ...s, [day]: updatedDay, overall };
        }
        return s;
      })
    );
  };

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <CheckCircle2 className="w-6 h-6 text-indigo-500" />
            Attendance Marking Console
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Mark and verify student class attendance for assigned courses.
          </p>
        </div>
        <div className="flex items-center gap-2">
          <button className="px-3.5 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all">
            <Save className="w-4 h-4" />
            <span>Save Attendance</span>
          </button>
          <button className="px-3.5 py-2 bg-slate-200 dark:bg-slate-800 hover:bg-slate-300 dark:hover:bg-slate-700 text-slate-800 dark:text-slate-200 rounded-xl text-xs font-semibold flex items-center gap-1.5 transition-all">
            <Download className="w-4 h-4" />
            <span>Export</span>
          </button>
        </div>
      </div>

      {/* Selectors */}
      <div className="flex flex-col sm:flex-row gap-3 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-4 rounded-2xl shadow-sm">
        <div className="flex-1">
          <label className="block text-[11px] font-semibold text-slate-400 mb-1">Select Class Section</label>
          <select
            value={selectedClass}
            onChange={(e) => setSelectedClass(e.target.value)}
            className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white"
          >
            <option value="CSE-A">CSE-A</option>
            <option value="CSE-B">CSE-B</option>
            <option value="IT-A">IT-A</option>
          </select>
        </div>

        <div className="flex-1">
          <label className="block text-[11px] font-semibold text-slate-400 mb-1">Select Subject</label>
          <select
            value={selectedSubject}
            onChange={(e) => setSelectedSubject(e.target.value)}
            className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white"
          >
            <option value="Data Structures and Algorithms">Data Structures & Algorithms</option>
            <option value="Web Technologies">Web Technologies</option>
            <option value="Database Management Systems">Database Management Systems</option>
          </select>
        </div>

        <div className="flex-1">
          <label className="block text-[11px] font-semibold text-slate-400 mb-1">Date Range</label>
          <div className="px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-700 dark:text-slate-300 flex items-center gap-2">
            <Calendar className="w-4 h-4 text-indigo-500" />
            <span>May 12 - May 18, 2026</span>
          </div>
        </div>
      </div>

      {/* Attendance Grid */}
      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Roll Number</th>
                <th className="p-3.5">Student Name</th>
                <th className="p-3.5 text-center">Mon 13 May</th>
                <th className="p-3.5 text-center">Wed 15 May</th>
                <th className="p-3.5 text-center">Fri 17 May</th>
                <th className="p-3.5 text-right">Overall</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {studentAttendance.map((s) => (
                <tr key={s.roll} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-bold font-mono text-indigo-500">{s.roll}</td>
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{s.name}</td>
                  <td className="p-3.5 text-center">
                    <button onClick={() => toggleStatus(s.roll, 'mon')} className="focus:outline-none">
                      {s.mon ? <CheckCircle2 className="w-5 h-5 text-emerald-500 mx-auto" /> : <XCircle className="w-5 h-5 text-rose-500 mx-auto" />}
                    </button>
                  </td>
                  <td className="p-3.5 text-center">
                    <button onClick={() => toggleStatus(s.roll, 'wed')} className="focus:outline-none">
                      {s.wed ? <CheckCircle2 className="w-5 h-5 text-emerald-500 mx-auto" /> : <XCircle className="w-5 h-5 text-rose-500 mx-auto" />}
                    </button>
                  </td>
                  <td className="p-3.5 text-center">
                    <button onClick={() => toggleStatus(s.roll, 'fri')} className="focus:outline-none">
                      {s.fri ? <CheckCircle2 className="w-5 h-5 text-emerald-500 mx-auto" /> : <XCircle className="w-5 h-5 text-rose-500 mx-auto" />}
                    </button>
                  </td>
                  <td className="p-3.5 text-right">
                    <span className="font-bold font-mono px-2 py-0.5 rounded bg-emerald-500/10 text-emerald-400 border border-emerald-500/20">
                      {s.overall}%
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};
