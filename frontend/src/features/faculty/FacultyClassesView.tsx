import React from 'react';
import { BookOpen, ExternalLink } from 'lucide-react';

export const FacultyClassesView: React.FC = () => {
  const classesTaught = [
    { class: 'CSE-A', subject: 'Data Structures and Algorithms', dept: 'CSE', students: 60, room: 'Room 101', schedule: 'Mon, Wed 9-11 AM' },
    { class: 'CSE-B', subject: 'Data Structures and Algorithms', dept: 'CSE', students: 58, room: 'Room 102', schedule: 'Tue, Thu 9-11 AM' },
    { class: 'IT-A', subject: 'Web Technologies', dept: 'IT', students: 55, room: 'Room 201', schedule: 'Mon, Wed 11-1 PM' },
    { class: 'CSE-A Lab', subject: 'DSA Lab', dept: 'CSE', students: 30, room: 'Lab 1', schedule: 'Mon 1-3 PM' },
    { class: 'CSE-B Lab', subject: 'DSA Lab', dept: 'CSE', students: 28, room: 'Lab 2', schedule: 'Tue 1-3 PM' },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <BookOpen className="w-6 h-6 text-indigo-500" />
            My Classes
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Classes assigned to Dr. Smith for current academic term.
          </p>
        </div>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Class Section</th>
                <th className="p-3.5">Subject</th>
                <th className="p-3.5">Department</th>
                <th className="p-3.5">Students</th>
                <th className="p-3.5">Room</th>
                <th className="p-3.5">Schedule</th>
                <th className="p-3.5 text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {classesTaught.map((c, i) => (
                <tr key={i} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-bold font-mono text-indigo-500">{c.class}</td>
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{c.subject}</td>
                  <td className="p-3.5">{c.dept}</td>
                  <td className="p-3.5 font-mono font-semibold">{c.students}</td>
                  <td className="p-3.5">
                    <span className="px-2 py-0.5 rounded bg-indigo-500/10 text-indigo-400 border border-indigo-500/20 font-mono text-[11px]">
                      {c.room}
                    </span>
                  </td>
                  <td className="p-3.5 text-slate-400">{c.schedule}</td>
                  <td className="p-3.5 text-right">
                    <button className="p-1.5 text-indigo-500 hover:bg-indigo-50 dark:hover:bg-indigo-950/40 rounded-lg transition-colors" title="Manage Class">
                      <ExternalLink className="w-4 h-4" />
                    </button>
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
