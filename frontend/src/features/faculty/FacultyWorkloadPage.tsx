import React, { useState, useEffect } from 'react';
import { facultyService, FacultyWorkload } from '../../services/facultyService';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { ResponsiveContainer, BarChart, Bar, XAxis, YAxis, Tooltip } from 'recharts';
import { Clock } from 'lucide-react';

export const FacultyWorkloadPage: React.FC = () => {
  const [workload, setWorkload] = useState<FacultyWorkload | null>(null);

  useEffect(() => {
    facultyService.getFacultyWorkload('fac-101').then(setWorkload);
  }, []);

  const chartData = [
    { name: 'Lectures', hours: workload?.lectureHours || 12 },
    { name: 'Labs', hours: workload?.labHours || 6 },
    { name: 'Tutorials', hours: workload?.tutorialHours || 2 },
    { name: 'Admin/Research', hours: workload?.adminHours || 2 },
  ];

  return (
    <div className="space-y-6">
      <div>
        <h2 className="text-xl font-bold text-white tracking-tight">Faculty Teaching Workload & Overload Matrix</h2>
        <p className="text-xs text-slate-400">Track weekly lecture, laboratory, tutorial, and administrative contact hours.</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <Card>
          <CardHeader>
            <CardTitle>Workload Hours Breakdown</CardTitle>
            <CardDescription>Dr. Sarah Jenkins • Computer Science Dept</CardDescription>
          </CardHeader>
          <CardContent className="h-64">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={chartData}>
                <XAxis dataKey="name" stroke="#64748b" fontSize={12} />
                <YAxis stroke="#64748b" fontSize={12} unit="h" />
                <Tooltip contentStyle={{ backgroundColor: '#0f172a', borderColor: '#334155', borderRadius: '12px', color: '#fff' }} />
                <Bar dataKey="hours" fill="#818cf8" radius={[4, 4, 0, 0]} />
              </BarChart>
            </ResponsiveContainer>
          </CardContent>
        </Card>

        <Card>
          <CardHeader>
            <CardTitle>Capacity Bounds & Overload Warning</CardTitle>
            <CardDescription>Max workload threshold: 24.0 hours / week</CardDescription>
          </CardHeader>
          <CardContent className="space-y-4">
            <div className="flex items-center justify-between">
              <span className="text-xs text-slate-300 font-medium">Total Allocated Weekly Hours</span>
              <span className="text-lg font-bold text-white">22 / 24 hrs</span>
            </div>
            <div className="w-full bg-slate-950 rounded-full h-3 overflow-hidden border border-slate-800">
              <div className="bg-indigo-500 h-full rounded-full" style={{ width: '91%' }}></div>
            </div>
            <div className="p-3 bg-emerald-500/10 border border-emerald-500/20 text-emerald-400 text-xs rounded-xl flex items-center gap-2">
              <Clock className="w-4 h-4" />
              <span>Optimal Workload: Within healthy 24-hour limit.</span>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
};
