import React from 'react';
import { FileText, Download, BarChart3, Award, GraduationCap } from 'lucide-react';

export const StudentReportsView: React.FC = () => {
  const reports = [
    {
      title: 'Attendance Report',
      description: 'View and download detailed subject-wise attendance stats and logs.',
      icon: FileText,
      color: 'from-blue-500 to-indigo-600',
    },
    {
      title: 'Performance Report',
      description: 'Analyze your semester academic performance, grades, and progression.',
      icon: BarChart3,
      color: 'from-purple-500 to-pink-600',
    },
    {
      title: 'Internal Marks',
      description: 'View internal assessment marks, practical evaluation, and continuous assessments.',
      icon: Award,
      color: 'from-emerald-500 to-teal-600',
    },
    {
      title: 'Class Summary',
      description: 'Comprehensive class analytics, enrolled subjects, and credit completion.',
      icon: GraduationCap,
      color: 'from-amber-500 to-orange-600',
    },
  ];

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
          <FileText className="w-6 h-6 text-indigo-500" />
          Academic Reports
        </h1>
        <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
          Access official academic reports, attendance summaries, and performance evaluation.
        </p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        {reports.map((r) => {
          const Icon = r.icon;
          return (
            <div
              key={r.title}
              className="p-6 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl shadow-sm hover:shadow-md transition-all flex flex-col justify-between"
            >
              <div className="space-y-3">
                <div className={`w-12 h-12 rounded-xl bg-gradient-to-br ${r.color} flex items-center justify-center text-white shadow-lg`}>
                  <Icon className="w-6 h-6" />
                </div>
                <h3 className="text-base font-bold text-slate-900 dark:text-white">{r.title}</h3>
                <p className="text-xs text-slate-500 dark:text-slate-400 leading-relaxed">{r.description}</p>
              </div>

              <div className="pt-5 border-t border-slate-100 dark:border-slate-800/80 flex items-center justify-between mt-4">
                <button className="px-4 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all">
                  <FileText className="w-3.5 h-3.5" />
                  <span>View Report</span>
                </button>
                <button className="p-2 text-slate-400 hover:text-slate-700 dark:hover:text-white transition-colors" title="Download PDF">
                  <Download className="w-4 h-4" />
                </button>
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
};
