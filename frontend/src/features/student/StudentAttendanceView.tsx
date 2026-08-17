import React from 'react';
import { CheckCircle2, XCircle, Download, Calendar } from 'lucide-react';

export const StudentAttendanceView: React.FC = () => {
  const attendanceData = [
    { subject: 'Data Structures and Algorithms', mon: true, tue: true, wed: true, thu: true, fri: true, overall: 100 },
    { subject: 'Database Management Systems', mon: true, tue: false, wed: true, thu: true, fri: false, overall: 80 },
    { subject: 'Web Technologies', mon: true, tue: true, wed: true, thu: true, fri: true, overall: 100 },
    { subject: 'Operating Systems', mon: true, tue: true, wed: false, thu: true, fri: true, overall: 80 },
    { subject: 'Computer Networks', mon: true, tue: true, wed: true, thu: true, fri: true, overall: 100 },
    { subject: 'OOP with Java', mon: true, tue: false, wed: true, thu: false, fri: true, overall: 60 },
    { subject: 'Software Engineering', mon: true, tue: true, wed: true, thu: true, fri: true, overall: 100 },
    { subject: 'Environmental Science', mon: true, tue: true, wed: false, thu: true, fri: false, overall: 75 },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <CheckCircle2 className="w-6 h-6 text-indigo-500" />
            Attendance Overview
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Track daily attendance records and subject-wise completion stats.
          </p>
        </div>
        <div className="flex items-center gap-3">
          <div className="flex items-center gap-1.5 px-3 py-1.5 bg-white dark:bg-slate-900 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-600 dark:text-slate-300">
            <Calendar className="w-3.5 h-3.5 text-indigo-500" />
            <span>May 12 - May 18, 2026</span>
          </div>
          <button className="px-3 py-1.5 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all">
            <Download className="w-3.5 h-3.5" />
            <span>Export</span>
          </button>
        </div>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Subject</th>
                <th className="p-3.5 text-center">Mon 12</th>
                <th className="p-3.5 text-center">Tue 13</th>
                <th className="p-3.5 text-center">Wed 14</th>
                <th className="p-3.5 text-center">Thu 15</th>
                <th className="p-3.5 text-center">Fri 16</th>
                <th className="p-3.5 text-right">Overall</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {attendanceData.map((row) => (
                <tr key={row.subject} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{row.subject}</td>
                  <td className="p-3.5 text-center">
                    {row.mon ? <CheckCircle2 className="w-4 h-4 text-emerald-500 mx-auto" /> : <XCircle className="w-4 h-4 text-rose-500 mx-auto" />}
                  </td>
                  <td className="p-3.5 text-center">
                    {row.tue ? <CheckCircle2 className="w-4 h-4 text-emerald-500 mx-auto" /> : <XCircle className="w-4 h-4 text-rose-500 mx-auto" />}
                  </td>
                  <td className="p-3.5 text-center">
                    {row.wed ? <CheckCircle2 className="w-4 h-4 text-emerald-500 mx-auto" /> : <XCircle className="w-4 h-4 text-rose-500 mx-auto" />}
                  </td>
                  <td className="p-3.5 text-center">
                    {row.thu ? <CheckCircle2 className="w-4 h-4 text-emerald-500 mx-auto" /> : <XCircle className="w-4 h-4 text-rose-500 mx-auto" />}
                  </td>
                  <td className="p-3.5 text-center">
                    {row.fri ? <CheckCircle2 className="w-4 h-4 text-emerald-500 mx-auto" /> : <XCircle className="w-4 h-4 text-rose-500 mx-auto" />}
                  </td>
                  <td className="p-3.5 text-right">
                    <span
                      className={`font-bold font-mono px-2 py-0.5 rounded-md ${
                        row.overall >= 80
                          ? 'bg-emerald-500/10 text-emerald-400 border border-emerald-500/20'
                          : row.overall >= 75
                          ? 'bg-amber-500/10 text-amber-400 border border-amber-500/20'
                          : 'bg-rose-500/10 text-rose-400 border border-rose-500/20'
                      }`}
                    >
                      {row.overall}%
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
        <div className="p-3.5 bg-slate-50 dark:bg-slate-950/50 border-t border-slate-200 dark:border-slate-800 flex items-center justify-between text-xs text-slate-500">
          <div className="flex items-center gap-4">
            <span className="flex items-center gap-1">
              <CheckCircle2 className="w-3.5 h-3.5 text-emerald-500" /> Present
            </span>
            <span className="flex items-center gap-1">
              <XCircle className="w-3.5 h-3.5 text-rose-500" /> Absent
            </span>
          </div>
          <span>Min. 75% Required for Exams</span>
        </div>
      </div>
    </div>
  );
};
