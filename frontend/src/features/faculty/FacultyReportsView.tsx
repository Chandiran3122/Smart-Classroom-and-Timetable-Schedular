import React from 'react';
import { BarChart3, FileText, Download, PieChart, TrendingUp } from 'lucide-react';

export const FacultyReportsView: React.FC = () => {
  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <BarChart3 className="w-6 h-6 text-indigo-500" />
            Faculty Reports & Performance
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Class analytics, attendance reports, and student grading insights.
          </p>
        </div>
        <button className="px-3.5 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all">
          <Download className="w-4 h-4" />
          <span>Generate Full Report</span>
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div className="p-5 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl shadow-sm space-y-3">
          <div className="flex items-center justify-between">
            <h3 className="text-xs font-bold text-slate-900 dark:text-white">Attendance Report</h3>
            <FileText className="w-4 h-4 text-indigo-500" />
          </div>
          <p className="text-[11px] text-slate-500 dark:text-slate-400">View and download attendance logs for all assigned sections.</p>
          <button className="w-full py-2 bg-indigo-600/10 hover:bg-indigo-600/20 text-indigo-500 text-xs font-semibold rounded-xl transition-colors">
            View Details
          </button>
        </div>

        <div className="p-5 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl shadow-sm space-y-3">
          <div className="flex items-center justify-between">
            <h3 className="text-xs font-bold text-slate-900 dark:text-white">Performance Report</h3>
            <TrendingUp className="w-4 h-4 text-emerald-500" />
          </div>
          <p className="text-[11px] text-slate-500 dark:text-slate-400">Student performance and test grade distribution analytics.</p>
          <button className="w-full py-2 bg-emerald-500/10 hover:bg-emerald-500/20 text-emerald-500 text-xs font-semibold rounded-xl transition-colors">
            View Analytics
          </button>
        </div>

        <div className="p-5 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl shadow-sm space-y-3">
          <div className="flex items-center justify-between">
            <h3 className="text-xs font-bold text-slate-900 dark:text-white">Class Summary</h3>
            <PieChart className="w-4 h-4 text-purple-500" />
          </div>
          <p className="text-[11px] text-slate-500 dark:text-slate-400">Overview of total teaching hours, workload, and student count.</p>
          <button className="w-full py-2 bg-purple-500/10 hover:bg-purple-500/20 text-purple-500 text-xs font-semibold rounded-xl transition-colors">
            View Summary
          </button>
        </div>
      </div>
    </div>
  );
};
