import React from 'react';
import { Bell, CheckCheck, Info } from 'lucide-react';

export const StudentNotificationsView: React.FC = () => {
  const notifications = [
    {
      id: '1',
      title: 'Timetable Updated',
      desc: 'Your Timetable has been updated for next week.',
      type: 'info',
      time: '10:30 AM',
      date: 'May 12, 2026',
    },
    {
      id: '2',
      title: 'Attendance Marked',
      desc: 'Attendance has been marked for Web Technologies.',
      type: 'success',
      time: 'Yesterday',
      date: 'May 11, 2026',
    },
    {
      id: '3',
      title: 'Assignment Added',
      desc: 'New assignment added in DBMS.',
      type: 'info',
      time: 'May 10, 2026',
      date: 'May 10, 2026',
    },
    {
      id: '4',
      title: 'Leave Request Approved',
      desc: 'Your leave request has been approved.',
      type: 'success',
      time: 'May 09, 2026',
      date: 'May 09, 2026',
    },
    {
      id: '5',
      title: 'Exam Schedule Released',
      desc: 'Mid semester exam schedule released.',
      type: 'warning',
      time: 'May 08, 2026',
      date: 'May 08, 2026',
    },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Bell className="w-6 h-6 text-indigo-500" />
            Notifications
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Stay updated with immediate alerts and academic notifications.
          </p>
        </div>
        <button className="px-3.5 py-1.5 bg-slate-200 dark:bg-slate-800 hover:bg-slate-300 dark:hover:bg-slate-700 text-slate-800 dark:text-slate-200 rounded-xl text-xs font-semibold flex items-center gap-1.5 transition-all">
          <CheckCheck className="w-4 h-4 text-indigo-500" />
          <span>Mark all as read</span>
        </button>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl p-4 shadow-sm space-y-3">
        {notifications.map((n) => (
          <div
            key={n.id}
            className="p-4 bg-slate-50 dark:bg-slate-950 border border-slate-200 dark:border-slate-800/80 rounded-xl flex items-start justify-between hover:border-indigo-500/40 transition-all"
          >
            <div className="flex items-start gap-3">
              <div className="p-2 rounded-xl bg-indigo-500/10 text-indigo-500 border border-indigo-500/20 mt-0.5">
                <Info className="w-4 h-4" />
              </div>
              <div>
                <h4 className="text-xs font-bold text-slate-900 dark:text-white">{n.title}</h4>
                <p className="text-xs text-slate-500 dark:text-slate-400 mt-0.5">{n.desc}</p>
              </div>
            </div>
            <span className="text-[11px] text-slate-400 font-mono shrink-0">{n.time}</span>
          </div>
        ))}
      </div>
    </div>
  );
};
