import React, { useState } from 'react';
import { BookOpen, Download, FileText, Search, Eye } from 'lucide-react';

export const StudyMaterialsView: React.FC = () => {
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedSubject, setSelectedSubject] = useState('All Subjects');

  const materials = [
    { title: 'DSA - Lecture Notes', subject: 'Data Structures and Algorithms', type: 'PDF', uploadedOn: 'May 10, 2026' },
    { title: 'Arrays and Linked Lists', subject: 'Data Structures and Algorithms', type: 'PDF', uploadedOn: 'May 08, 2026' },
    { title: 'DBMS Important Questions', subject: 'Database Management Systems', type: 'PDF', uploadedOn: 'May 08, 2026' },
    { title: 'Web Technologies PPT', subject: 'Web Technologies', type: 'PPT', uploadedOn: 'May 06, 2026' },
    { title: 'Operating Systems Notes', subject: 'Operating Systems', type: 'PDF', uploadedOn: 'May 05, 2026' },
    { title: 'CN - Unit 1 Notes', subject: 'Computer Networks', type: 'PDF', uploadedOn: 'May 04, 2026' },
    { title: 'Stacks and Queues Lab', subject: 'Data Structures and Algorithms', type: 'PDF', uploadedOn: 'May 02, 2026' },
    { title: 'SQL Practice Problems', subject: 'Database Management Systems', type: 'PDF', uploadedOn: 'Apr 28, 2026' },
  ];

  const filteredMaterials = materials.filter((item) => {
    const matchesSearch = item.title.toLowerCase().includes(searchTerm.toLowerCase()) || item.subject.toLowerCase().includes(searchTerm.toLowerCase());
    const matchesSubject = selectedSubject === 'All Subjects' || item.subject === selectedSubject;
    return matchesSearch && matchesSubject;
  });

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <BookOpen className="w-6 h-6 text-indigo-500" />
            Study Materials
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Access lecture notes, presentation slides, question banks, and lab manuals.
          </p>
        </div>
      </div>

      {/* Filter and Search Bar */}
      <div className="flex flex-col sm:flex-row gap-3 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-3 rounded-2xl shadow-sm">
        <div className="flex-1 relative">
          <Search className="w-4 h-4 text-slate-400 absolute left-3 top-2.5" />
          <input
            type="text"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            placeholder="Search study materials..."
            className="w-full pl-9 pr-3 py-1.5 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-indigo-500"
          />
        </div>
        <select
          value={selectedSubject}
          onChange={(e) => setSelectedSubject(e.target.value)}
          className="px-3 py-1.5 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-indigo-500"
        >
          <option value="All Subjects">All Subjects</option>
          <option value="Data Structures and Algorithms">Data Structures & Algorithms</option>
          <option value="Database Management Systems">Database Management Systems</option>
          <option value="Web Technologies">Web Technologies</option>
          <option value="Operating Systems">Operating Systems</option>
          <option value="Computer Networks">Computer Networks</option>
        </select>
      </div>

      {/* Materials Table */}
      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Title</th>
                <th className="p-3.5">Subject</th>
                <th className="p-3.5">Type</th>
                <th className="p-3.5">Uploaded On</th>
                <th className="p-3.5 text-right">Action</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {filteredMaterials.map((m, idx) => (
                <tr key={idx} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white flex items-center gap-2">
                    <FileText className="w-4 h-4 text-indigo-500" />
                    <span>{m.title}</span>
                  </td>
                  <td className="p-3.5">{m.subject}</td>
                  <td className="p-3.5">
                    <span className="px-2 py-0.5 rounded bg-indigo-500/10 text-indigo-400 font-mono font-bold text-[10px]">
                      {m.type}
                    </span>
                  </td>
                  <td className="p-3.5 text-slate-400">{m.uploadedOn}</td>
                  <td className="p-3.5 text-right space-x-2">
                    <button className="p-1.5 text-slate-400 hover:text-indigo-500 rounded-lg transition-colors" title="Preview">
                      <Eye className="w-4 h-4" />
                    </button>
                    <button className="p-1.5 text-indigo-500 hover:bg-indigo-50 dark:hover:bg-indigo-950/40 rounded-lg transition-colors" title="Download">
                      <Download className="w-4 h-4" />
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
