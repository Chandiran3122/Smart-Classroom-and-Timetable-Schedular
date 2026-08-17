import React from 'react';
import { Layers, Plus } from 'lucide-react';
import { Link } from 'react-router-dom';

export const FacultySubjectsView: React.FC = () => {
  const assignedSubjects = [
    { code: 'CS301', name: 'Data Structures and Algorithms', dept: 'CSE', classes: 'CSE-A, CSE-B', materials: 12 },
    { code: 'IT301', name: 'Web Technologies', dept: 'IT', classes: 'IT-A', materials: 8 },
    { code: 'CS302', name: 'Database Management Systems', dept: 'CSE', classes: 'CSE-A, CSE-B', materials: 10 },
    { code: 'CS303', name: 'Operating Systems', dept: 'CSE', classes: 'CSE-A', materials: 9 },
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
            Assigned subjects, class allocations, and study resources uploaded.
          </p>
        </div>
        <Link
          to="/faculty/materials"
          className="px-3.5 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all"
        >
          <Plus className="w-4 h-4" />
          <span>Add Subject Material</span>
        </Link>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Subject</th>
                <th className="p-3.5">Subject Code</th>
                <th className="p-3.5">Department</th>
                <th className="p-3.5">Classes</th>
                <th className="p-3.5">Materials</th>
                <th className="p-3.5 text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {assignedSubjects.map((s) => (
                <tr key={s.code} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{s.name}</td>
                  <td className="p-3.5 font-mono text-indigo-500 font-bold">{s.code}</td>
                  <td className="p-3.5">{s.dept}</td>
                  <td className="p-3.5 font-mono">{s.classes}</td>
                  <td className="p-3.5">
                    <span className="px-2 py-0.5 rounded bg-indigo-500/10 text-indigo-400 font-medium border border-indigo-500/20">
                      {s.materials} files
                    </span>
                  </td>
                  <td className="p-3.5 text-right">
                    <Link
                      to="/faculty/materials"
                      className="px-3 py-1 bg-slate-200 dark:bg-slate-800 hover:bg-indigo-600 hover:text-white rounded-lg text-xs font-semibold transition-colors"
                    >
                      Upload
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
