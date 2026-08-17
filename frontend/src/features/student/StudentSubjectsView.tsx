import React from 'react';
import { Layers, Folder, FileText, ArrowUpRight } from 'lucide-react';
import { Link } from 'react-router-dom';

export const StudentSubjectsView: React.FC = () => {
  const subjects = [
    { code: 'CS301', name: 'Data Structures and Algorithms', credits: 4, faculty: 'Dr. Smith', materials: 12 },
    { code: 'CS302', name: 'Database Management Systems', credits: 4, faculty: 'Dr. Johnson', materials: 10 },
    { code: 'IT301', name: 'Web Technologies', credits: 4, faculty: 'Dr. Davis', materials: 8 },
    { code: 'CS304', name: 'Operating Systems', credits: 4, faculty: 'Dr. Brown', materials: 9 },
    { code: 'CS303', name: 'Computer Networks', credits: 4, faculty: 'Dr. Davis', materials: 7 },
    { code: 'CS305', name: 'OOP with Java', credits: 4, faculty: 'Dr. Miller', materials: 11 },
    { code: 'CS306', name: 'Software Engineering', credits: 3, faculty: 'Prof. Wilson', materials: 6 },
    { code: 'HS101', name: 'Environmental Science', credits: 2, faculty: 'Dr. Taylor', materials: 5 },
  ];

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Layers className="w-6 h-6 text-indigo-500" />
            My Subjects
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Curriculum subjects enrolled for current semester with study resources.
          </p>
        </div>
        <Link
          to="/student/study-materials"
          className="px-3.5 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all"
        >
          <Folder className="w-4 h-4" />
          <span>Browse Study Materials</span>
        </Link>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Subject</th>
                <th className="p-3.5">Subject Code</th>
                <th className="p-3.5">Credits</th>
                <th className="p-3.5">Faculty</th>
                <th className="p-3.5">Materials</th>
                <th className="p-3.5 text-right">Action</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {subjects.map((s) => (
                <tr key={s.code} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{s.name}</td>
                  <td className="p-3.5 font-mono text-indigo-500 font-bold">{s.code}</td>
                  <td className="p-3.5 font-mono font-semibold">{s.credits}</td>
                  <td className="p-3.5">{s.faculty}</td>
                  <td className="p-3.5">
                    <span className="inline-flex items-center gap-1.5 px-2 py-0.5 rounded-lg bg-indigo-500/10 text-indigo-400 font-medium border border-indigo-500/20">
                      <FileText className="w-3 h-3" />
                      {s.materials} files
                    </span>
                  </td>
                  <td className="p-3.5 text-right">
                    <Link
                      to="/student/study-materials"
                      className="inline-flex items-center gap-1 text-xs text-indigo-500 font-semibold hover:text-indigo-400"
                    >
                      <span>Materials</span>
                      <ArrowUpRight className="w-3.5 h-3.5" />
                    </Link>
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
