import React from 'react';
import { BookOpen, User, Clock, MapPin, ExternalLink } from 'lucide-react';

export const StudentClassesView: React.FC = () => {
  const classes = [
    { code: 'CS301', name: 'Data Structures and Algorithms', faculty: 'Dr. Smith', schedule: 'Mon, Wed 9-10 AM', room: 'Room 101' },
    { code: 'CS302', name: 'Database Management Systems', faculty: 'Dr. Johnson', schedule: 'Tue, Thu 10-11 AM', room: 'Room 202' },
    { code: 'IT301', name: 'Web Technologies', faculty: 'Dr. Davis', schedule: 'Mon, Wed 11:15-12:15 PM', room: 'Room 201' },
    { code: 'CS304', name: 'Operating Systems', faculty: 'Dr. Brown', schedule: 'Tue, Thu 2-3 PM', room: 'Room 303' },
    { code: 'CS303', name: 'Computer Networks', faculty: 'Dr. Davis', schedule: 'Fri 10-11:30 AM', room: 'Room 303' },
    { code: 'CS305', name: 'OOP with Java', faculty: 'Dr. Miller', schedule: 'Mon 2-3 PM', room: 'Room 102' },
    { code: 'CS306', name: 'Software Engineering', faculty: 'Prof. Wilson', schedule: 'Wed 2-3 PM', room: 'Room 104' },
    { code: 'HS101', name: 'Environmental Science', faculty: 'Dr. Taylor', schedule: 'Fri 3-4 PM', room: 'Room 105' },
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
            View all active classes, schedule allocations, and faculty details.
          </p>
        </div>
        <div className="flex gap-2">
          <input
            type="text"
            placeholder="Search classes..."
            className="px-3 py-1.5 bg-white dark:bg-slate-900 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-indigo-500"
          />
        </div>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Subject</th>
                <th className="p-3.5">Subject Code</th>
                <th className="p-3.5">Faculty</th>
                <th className="p-3.5">Time</th>
                <th className="p-3.5">Room</th>
                <th className="p-3.5 text-right">Action</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {classes.map((cls) => (
                <tr key={cls.code} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{cls.name}</td>
                  <td className="p-3.5 font-mono text-indigo-500 font-bold">{cls.code}</td>
                  <td className="p-3.5 flex items-center gap-1.5">
                    <User className="w-3.5 h-3.5 text-slate-400" />
                    <span>{cls.faculty}</span>
                  </td>
                  <td className="p-3.5">
                    <span className="inline-flex items-center gap-1 text-slate-500 dark:text-slate-400">
                      <Clock className="w-3.5 h-3.5 text-indigo-400" />
                      {cls.schedule}
                    </span>
                  </td>
                  <td className="p-3.5">
                    <span className="inline-flex items-center gap-1 px-2 py-0.5 rounded-lg bg-indigo-500/10 text-indigo-400 border border-indigo-500/20 font-mono text-[11px]">
                      <MapPin className="w-3 h-3" />
                      {cls.room}
                    </span>
                  </td>
                  <td className="p-3.5 text-right space-x-2">
                    <button className="p-1.5 text-indigo-500 hover:bg-indigo-50 dark:hover:bg-indigo-950/40 rounded-lg transition-colors" title="View Details">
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
