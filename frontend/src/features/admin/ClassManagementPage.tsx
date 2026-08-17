import React, { useState } from 'react';
import { Layers, Plus, Edit3, Trash2 } from 'lucide-react';

export const ClassManagementPage: React.FC = () => {
  const [classes, setClasses] = useState([
    { id: '1', name: 'CSE-A', dept: 'Computer Science Engineering', year: 'III', section: 'A', students: 60 },
    { id: '2', name: 'CSE-B', dept: 'Computer Science Engineering', year: 'III', section: 'B', students: 58 },
    { id: '3', name: 'IT-A', dept: 'Information Technology', year: 'III', section: 'A', students: 55 },
    { id: '4', name: 'ECE-A', dept: 'Electronics & Communication', year: 'III', section: 'A', students: 57 },
    { id: '5', name: 'MECH-A', dept: 'Mechanical Engineering', year: 'III', section: 'A', students: 62 },
    { id: '6', name: 'EEE-A', dept: 'Electrical & Electronics', year: 'III', section: 'A', students: 53 },
    { id: '7', name: 'CIVIL-A', dept: 'Civil Engineering', year: 'III', section: 'A', students: 50 },
  ]);

  const [isModalOpen, setIsModalOpen] = useState(false);
  const [className, setClassName] = useState('');
  const [dept, setDept] = useState('Computer Science Engineering');
  const [year, setYear] = useState('III');
  const [section, setSection] = useState('A');

  const handleAddClass = (e: React.FormEvent) => {
    e.preventDefault();
    const newClass = {
      id: Date.now().toString(),
      name: className,
      dept,
      year,
      section,
      students: 60,
    };
    setClasses([...classes, newClass]);
    setIsModalOpen(false);
    setClassName('');
  };

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <Layers className="w-6 h-6 text-indigo-500" />
            Classes Management
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Manage academic class sections, department mappings, and student counts.
          </p>
        </div>
        <button
          onClick={() => setIsModalOpen(true)}
          className="px-3.5 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all"
        >
          <Plus className="w-4 h-4" />
          <span>Add Class</span>
        </button>
      </div>

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Class ID</th>
                <th className="p-3.5">Class Name</th>
                <th className="p-3.5">Department</th>
                <th className="p-3.5">Year</th>
                <th className="p-3.5">Section</th>
                <th className="p-3.5">Students</th>
                <th className="p-3.5 text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {classes.map((c) => (
                <tr key={c.id} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-bold font-mono text-indigo-500">CLS-{c.id}</td>
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white">{c.name}</td>
                  <td className="p-3.5">{c.dept}</td>
                  <td className="p-3.5 font-mono">{c.year}</td>
                  <td className="p-3.5 font-mono">{c.section}</td>
                  <td className="p-3.5 font-mono font-semibold">{c.students}</td>
                  <td className="p-3.5 text-right space-x-2">
                    <button className="p-1.5 text-slate-400 hover:text-indigo-500 rounded-lg transition-colors" title="Edit">
                      <Edit3 className="w-4 h-4" />
                    </button>
                    <button
                      onClick={() => setClasses(classes.filter((item) => item.id !== c.id))}
                      className="p-1.5 text-rose-500 hover:bg-rose-50 dark:hover:bg-rose-950/40 rounded-lg transition-colors"
                      title="Delete"
                    >
                      <Trash2 className="w-4 h-4" />
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {isModalOpen && (
        <div className="fixed inset-0 bg-slate-950/70 backdrop-blur-sm z-50 flex items-center justify-center p-4">
          <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl p-6 max-w-md w-full shadow-2xl space-y-4">
            <h3 className="text-lg font-bold text-slate-900 dark:text-white">Add New Class Section</h3>
            <form onSubmit={handleAddClass} className="space-y-3 text-xs">
              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Class Name</label>
                <input
                  type="text"
                  placeholder="e.g. CSE-C"
                  value={className}
                  onChange={(e) => setClassName(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                  required
                />
              </div>
              <div>
                <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Department</label>
                <select
                  value={dept}
                  onChange={(e) => setDept(e.target.value)}
                  className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                >
                  <option value="Computer Science Engineering">Computer Science Engineering</option>
                  <option value="Information Technology">Information Technology</option>
                  <option value="Electronics & Communication">Electronics & Communication</option>
                </select>
              </div>
              <div className="grid grid-cols-2 gap-3">
                <div>
                  <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Year</label>
                  <select
                    value={year}
                    onChange={(e) => setYear(e.target.value)}
                    className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                  >
                    <option value="I">I</option>
                    <option value="II">II</option>
                    <option value="III">III</option>
                    <option value="IV">IV</option>
                  </select>
                </div>
                <div>
                  <label className="block text-slate-700 dark:text-slate-300 font-semibold mb-1">Section</label>
                  <input
                    type="text"
                    value={section}
                    onChange={(e) => setSection(e.target.value)}
                    className="w-full px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
                  />
                </div>
              </div>
              <div className="flex gap-2 pt-2">
                <button
                  type="button"
                  onClick={() => setIsModalOpen(false)}
                  className="flex-1 py-2 bg-slate-200 dark:bg-slate-800 text-slate-800 dark:text-slate-200 rounded-xl font-semibold"
                >
                  Cancel
                </button>
                <button
                  type="submit"
                  className="flex-1 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl font-semibold shadow-md shadow-indigo-600/30"
                >
                  Save Class
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};
