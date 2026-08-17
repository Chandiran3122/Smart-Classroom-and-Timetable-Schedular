import React from 'react';
import { Calendar, Clock, Megaphone } from 'lucide-react';

export const StudentAnnouncementsView: React.FC = () => {
  const announcements = [
    {
      id: 1,
      title: 'Department Meeting',
      date: 'May 12, 2026',
      time: '10:00 AM',
      category: 'Department',
      content: 'All students are informed that the department meeting is scheduled on May 15, 2026 at 2:00 PM in Seminar Hall.',
    },
    {
      id: 2,
      title: 'Curriculum Review',
      date: 'May 18, 2026',
      time: '02:30 PM',
      category: 'Academic',
      content: 'Curriculum review meeting will be held on May 18, 2026 for III year students regarding elective choices.',
    },
    {
      id: 3,
      title: 'Faculty Workshop',
      date: 'May 08, 2026',
      time: '11:00 AM',
      category: 'Workshop',
      content: 'Faculty development workshop on "AI in Education" on May 20, 2026.',
    },
    {
      id: 4,
      title: 'Holiday Notice',
      date: 'May 08, 2026',
      time: '09:15 AM',
      category: 'Holiday',
      content: 'College will remain closed on May 20, 2026 on account of Holiday.',
    },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Megaphone className="w-6 h-6 text-indigo-500" />
            Announcements
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Latest circulars, notices, and updates from the department and administration.
          </p>
        </div>
      </div>

      <div className="space-y-4">
        {announcements.map((item) => (
          <div
            key={item.id}
            className="p-5 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl shadow-sm hover:border-indigo-500/50 transition-all space-y-2"
          >
            <div className="flex items-center justify-between">
              <div className="flex items-center gap-2">
                <span className="px-2.5 py-0.5 rounded-full bg-indigo-500/10 text-indigo-400 text-[10px] font-bold border border-indigo-500/20 uppercase tracking-wider">
                  {item.category}
                </span>
                <h3 className="text-base font-bold text-slate-900 dark:text-white">{item.title}</h3>
              </div>
              <div className="flex items-center gap-3 text-xs text-slate-400">
                <span className="flex items-center gap-1">
                  <Calendar className="w-3.5 h-3.5" />
                  {item.date}
                </span>
                <span className="flex items-center gap-1">
                  <Clock className="w-3.5 h-3.5" />
                  {item.time}
                </span>
              </div>
            </div>
            <p className="text-xs text-slate-600 dark:text-slate-300 leading-relaxed">{item.content}</p>
          </div>
        ))}
      </div>
    </div>
  );
};
