import React from 'react';
import { Bell, CheckCheck, Info } from 'lucide-react';

export const FacultyNotificationsView: React.FC = () => {
  const notifications = [
    { id: 1, title: 'Department meeting on 15 May 2026', time: 'May 10, 2026 10:00 AM', category: 'Announcement' },
    { id: 2, title: 'Curriculum review on 20 May 2026', time: 'May 08, 2026 09:15 AM', category: 'Curriculum' },
    { id: 3, title: 'Faculty Workshop on 18 May 2026', time: 'May 06, 2026 11:30 AM', category: 'Workshop' },
    { id: 4, title: 'Holiday Notice - College will remain closed on 20 May', time: 'May 03, 2026 02:45 PM', category: 'Holiday' },
    { id: 5, title: 'New timetable is published. Please check.', time: 'May 01, 2026 02:20 PM', category: 'Timetable' },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Bell className="w-6 h-6 text-indigo-500" />
            Faculty Notifications
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Departmental notices, timetable updates, and administrative reminders.
          </p>
        </div>
        <button className="px-3.5 py-1.5 bg-slate-200 dark:bg-slate-800 text-slate-800 dark:text-slate-200 rounded-xl text-xs font-semibold flex items-center gap-1.5">
          <CheckCheck className="w-4 h-4 text-indigo-500" />
          <span>Mark all as read</span>
        </button>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl p-4 shadow-sm space-y-3">
        {notifications.map((n) => (
          <div key={n.id} className="p-4 bg-slate-50 dark:bg-slate-950 border border-slate-200 dark:border-slate-800 rounded-xl flex items-start justify-between">
            <div className="flex items-start gap-3">
              <div className="p-2 rounded-xl bg-indigo-500/10 text-indigo-500 mt-0.5">
                <Info className="w-4 h-4" />
              </div>
              <div>
                <h4 className="text-xs font-bold text-slate-900 dark:text-white">{n.title}</h4>
                <span className="px-2 py-0.5 rounded bg-indigo-500/10 text-indigo-400 font-mono text-[10px] font-semibold mt-1 inline-block">
                  {n.category}
                </span>
              </div>
            </div>
            <span className="text-[11px] text-slate-400 font-mono">{n.time}</span>
          </div>
        ))}
      </div>
    </div>
  );
};
