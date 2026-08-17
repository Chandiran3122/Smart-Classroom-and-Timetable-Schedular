import React, { useState } from 'react';
import { GraduationCap, Search, Download, Mail } from 'lucide-react';

export const FacultyStudentsView: React.FC = () => {
  const [selectedClass, setSelectedClass] = useState('CSE-A');
  const [searchTerm, setSearchTerm] = useState('');

  const students = [
    { roll: '21CS001', name: 'John Doe', email: 'john.doe@college.edu', phone: '9876543210', attendance: 95 },
    { roll: '21CS002', name: 'Jane Smith', email: 'jane.smith@college.edu', phone: '9876543211', attendance: 92 },
    { roll: '21CS003', name: 'Mark Johnson', email: 'mark.j@college.edu', phone: '9876543212', attendance: 90 },
    { roll: '21CS004', name: 'Emily Davis', email: 'emily.d@college.edu', phone: '9876543213', attendance: 88 },
    { roll: '21CS005', name: 'Michael Brown', email: 'michael.b@college.edu', phone: '9876543214', attendance: 94 },
    { roll: '21CS006', name: 'Sarah Wilson', email: 'sarah.w@college.edu', phone: '9876543215', attendance: 91 },
    { roll: '21CS007', name: 'David Lee', email: 'david.l@college.edu', phone: '9876543216', attendance: 93 },
  ];

  const filteredStudents = students.filter((s) => s.name.toLowerCase().includes(searchTerm.toLowerCase()) || s.roll.toLowerCase().includes(searchTerm.toLowerCase()));

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <GraduationCap className="w-6 h-6 text-indigo-500" />
            Students Directory
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Enrolled student roster, contact information, and attendance summary.
          </p>
        </div>
        <div className="flex items-center gap-2">
          <select
            value={selectedClass}
            onChange={(e) => setSelectedClass(e.target.value)}
            className="px-3 py-1.5 bg-white dark:bg-slate-900 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-indigo-500"
          >
            <option value="CSE-A">CSE-A</option>
            <option value="CSE-B">CSE-B</option>
            <option value="IT-A">IT-A</option>
          </select>
          <button className="px-3.5 py-1.5 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all">
            <Download className="w-3.5 h-3.5" />
            <span>Export Roster</span>
          </button>
        </div>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 p-3 rounded-2xl shadow-sm relative">
        <Search className="w-4 h-4 text-slate-400 absolute left-6 top-5" />
        <input
          type="text"
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
          placeholder="Search student name or roll number..."
          className="w-full pl-9 pr-3 py-1.5 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-xs text-slate-900 dark:text-white focus:outline-none focus:ring-2 focus:ring-indigo-500"
        />
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Roll Number</th>
                <th className="p-3.5">Name</th>
                <th className="p-3.5">Email</th>
                <th className="p-3.5">Phone</th>
                <th className="p-3.5">Attendance</th>
                <th className="p-3.5 text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {filteredStudents.map((s) => (
                <tr key={s.roll} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-bold font-mono text-indigo-500">{s.roll}</td>
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{s.name}</td>
                  <td className="p-3.5 text-slate-400">{s.email}</td>
                  <td className="p-3.5 font-mono">{s.phone}</td>
                  <td className="p-3.5">
                    <span className="px-2 py-0.5 rounded bg-emerald-500/10 text-emerald-400 font-mono font-bold border border-emerald-500/20 text-[11px]">
                      {s.attendance}%
                    </span>
                  </td>
                  <td className="p-3.5 text-right space-x-2">
                    <button className="p-1.5 text-slate-400 hover:text-indigo-500 rounded-lg transition-colors" title="Contact Student">
                      <Mail className="w-4 h-4" />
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
