import React, { useState } from 'react';
import { FileText, Upload, Trash2, Download } from 'lucide-react';

export const FacultyMaterialsView: React.FC = () => {
  const [materials, setMaterials] = useState([
    { id: 1, title: 'DSA - Introduction', type: 'PDF', uploadedOn: 'May 10, 2026' },
    { id: 2, title: 'Arrays and Linked Lists', type: 'PDF', uploadedOn: 'May 08, 2026' },
    { id: 3, title: 'Stacks and Queues', type: 'PPT', uploadedOn: 'May 06, 2026' },
    { id: 4, title: 'Trees - Basic Concepts', type: 'PDF', uploadedOn: 'May 03, 2026' },
    { id: 5, title: 'Binary Search Trees', type: 'PDF', uploadedOn: 'Apr 30, 2026' },
    { id: 6, title: 'Practice Problems Set 1', type: 'PDF', uploadedOn: 'Apr 28, 2026' },
    { id: 7, title: 'Lab Manual - DSA', type: 'PDF', uploadedOn: 'Apr 25, 2026' },
  ]);

  const [title, setTitle] = useState('');
  const [type, setType] = useState('PDF');
  const [isUploading, setIsUploading] = useState(false);

  const handleUpload = (e: React.FormEvent) => {
    e.preventDefault();
    if (!title) return;
    const newDoc = {
      id: Date.now(),
      title,
      type,
      uploadedOn: 'May 12, 2026',
    };
    setMaterials([newDoc, ...materials]);
    setTitle('');
    setIsUploading(false);
  };

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold text-slate-900 dark:text-white flex items-center gap-2">
            <FileText className="w-6 h-6 text-indigo-500" />
            Subject Materials
          </h1>
          <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">
            Upload lecture slides, course materials, and assignment specs for students.
          </p>
        </div>
        <button
          onClick={() => setIsUploading(true)}
          className="px-3.5 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-md shadow-indigo-600/30 transition-all"
        >
          <Upload className="w-4 h-4" />
          <span>Upload Material</span>
        </button>
      </div>

      {isUploading && (
        <div className="p-4 bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl shadow-md space-y-3">
          <h3 className="text-xs font-bold text-slate-900 dark:text-white">Upload New Study Material</h3>
          <form onSubmit={handleUpload} className="grid grid-cols-1 sm:grid-cols-3 gap-3 text-xs">
            <input
              type="text"
              placeholder="Material Title (e.g. Graph Algorithms)"
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              className="px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
              required
            />
            <select
              value={type}
              onChange={(e) => setType(e.target.value)}
              className="px-3 py-2 bg-slate-50 dark:bg-slate-950 border border-slate-300 dark:border-slate-800 rounded-xl text-slate-900 dark:text-white"
            >
              <option value="PDF">PDF</option>
              <option value="PPT">PPT</option>
              <option value="DOCX">DOCX</option>
              <option value="ZIP">ZIP</option>
            </select>
            <div className="flex gap-2">
              <button
                type="submit"
                className="flex-1 py-2 bg-indigo-600 hover:bg-indigo-500 text-white rounded-xl font-semibold"
              >
                Save
              </button>
              <button
                type="button"
                onClick={() => setIsUploading(false)}
                className="py-2 px-3 bg-slate-200 dark:bg-slate-800 text-slate-700 dark:text-slate-300 rounded-xl font-semibold"
              >
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      <div className="bg-white dark:bg-slate-900 border border-slate-200 dark:border-slate-800 rounded-2xl overflow-hidden shadow-sm">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs text-slate-600 dark:text-slate-300">
            <thead className="bg-slate-50 dark:bg-slate-950 text-slate-700 dark:text-slate-400 font-semibold border-b border-slate-200 dark:border-slate-800">
              <tr>
                <th className="p-3.5">Title</th>
                <th className="p-3.5">Type</th>
                <th className="p-3.5">Uploaded On</th>
                <th className="p-3.5 text-right">Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-200 dark:divide-slate-800">
              {materials.map((m) => (
                <tr key={m.id} className="hover:bg-slate-50/50 dark:hover:bg-slate-800/50 transition-colors">
                  <td className="p-3.5 font-semibold text-slate-900 dark:text-white flex items-center gap-2">
                    <FileText className="w-4 h-4 text-indigo-500" />
                    <span>{m.title}</span>
                  </td>
                  <td className="p-3.5 font-mono text-indigo-400 font-bold">{m.type}</td>
                  <td className="p-3.5 text-slate-400">{m.uploadedOn}</td>
                  <td className="p-3.5 text-right space-x-2">
                    <button className="p-1.5 text-slate-400 hover:text-indigo-500 rounded-lg transition-colors" title="Download">
                      <Download className="w-4 h-4" />
                    </button>
                    <button
                      onClick={() => setMaterials(materials.filter((item) => item.id !== m.id))}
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
    </div>
  );
};
