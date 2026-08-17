import React from 'react';
import { Bell, CheckCheck, Info, AlertTriangle, CheckCircle2 } from 'lucide-react';

export const DeptNotificationsView: React.FC = () => {
  const notifications = [
    { title: 'Timetable Generated', message: 'Timetable generated successfully for CSE-A', type: 'Success', date: 'May 12, 2026 10:30 AM' },
    { title: 'Room Maintenance', message: 'Room 202 is under maintenance on 15 May', type: 'Warning', date: 'May 12, 2026 09:15 AM' },
    { title: 'Faculty Meeting', message: 'All faculty meeting at 3 PM in Seminar Hall', type: 'Info', date: 'May 11, 2026 04:45 PM' },
    { title: 'Holiday Notice', message: 'College will remain closed on 20 May', type: 'Info', date: 'May 11, 2026 11:20 AM' },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Bell className="w-6 h-6 text-indigo-500" />
            Department Notifications
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Department-wide alerts, system notifications, and status announcements.
          </p>
        </div>
        <button className="px-3.5 py-1.5 bg-slate-200 dark:bg-slate-800 text-slate-800 dark:text-slate-200 rounded-xl text-xs font-semibold flex items-center gap-1.5">
          <CheckCheck className="w-4 h-4 text-indigo-500" />
          <span>Mark all as read</span>
        </button>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl p-4 shadow-sm space-y-3">
        {notifications.map((n, idx) => (
          <div key={idx} className="p-4 bg-slate-50 dark:bg-slate-950 border border-slate-200 dark:border-slate-800 rounded-xl flex items-start justify-between">
            <div className="flex items-start gap-3">
              <div className={`p-2 rounded-xl mt-0.5 ${
                n.type === 'Success' ? 'bg-emerald-500/10 text-emerald-400' : n.type === 'Warning' ? 'bg-amber-500/10 text-amber-400' : 'bg-indigo-500/10 text-indigo-400'
              }`}>
                {n.type === 'Success' && <CheckCircle2 className="w-4 h-4" />}
                {n.type === 'Warning' && <AlertTriangle className="w-4 h-4" />}
                {n.type === 'Info' && <Info className="w-4 h-4" />}
              </div>
              <div>
                <h4 className="text-xs font-bold text-slate-900 dark:text-white">{n.title}</h4>
                <p className="text-xs text-slate-500 dark:text-slate-400 mt-0.5">{n.message}</p>
              </div>
            </div>
            <span className="text-[11px] text-slate-400 font-mono">{n.date}</span>
          </div>
        ))}
      </div>
    </div>
  );
};
