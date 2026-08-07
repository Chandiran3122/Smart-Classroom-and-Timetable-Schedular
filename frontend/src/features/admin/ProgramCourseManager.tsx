import React, { useState, useEffect } from 'react';
import { adminService } from '../../services/adminService';
import { Course } from '../../types/api';
import { Table, Column } from '../../components/ui/Table';
import { Button } from '../../components/ui/Button';
import { Badge } from '../../components/ui/Badge';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Plus } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const ProgramCourseManager: React.FC = () => {
  const dispatch = useAppDispatch();
  const [courses, setCourses] = useState<Course[]>([]);
  const [isCreateModalOpen, setIsCreateModalOpen] = useState(false);
  const [isSemesterModalOpen, setIsSemesterModalOpen] = useState(false);
  const [selectedCourse, setSelectedCourse] = useState<Course | null>(null);

  const [code, setCode] = useState('');
  const [title, setTitle] = useState('');
  const [credits, setCredits] = useState(160);

  useEffect(() => {
    adminService.getCourses().then(setCourses);
  }, []);

  const handleCreateProgram = (e: React.FormEvent) => {
    e.preventDefault();
    const newCourse: Course = {
      id: `crs-${Date.now()}`,
      departmentId: 'dept-01',
      code,
      title,
      credits,
    };
    setCourses([...courses, newCourse]);
    dispatch(addToast({ message: `Degree Program ${code} created successfully!`, type: 'success' }));
    setCode('');
    setTitle('');
    setCredits(160);
    setIsCreateModalOpen(false);
  };

  const handleManageSemesters = (course: Course) => {
    setSelectedCourse(course);
    setIsSemesterModalOpen(true);
  };

  const columns: Column<Course>[] = [
    { key: 'code', header: 'Course Code', sortable: true, render: (row) => <span className="font-mono font-bold text-purple-400">{row.code}</span> },
    { key: 'title', header: 'Degree Program & Title', sortable: true, render: (row) => <span className="font-semibold text-white">{row.title}</span> },
    { key: 'credits', header: 'Total Credit Bounds', render: (row) => <Badge variant="info">{row.credits} Credits</Badge> },
    {
      key: 'actions',
      header: 'Actions',
      render: (row) => (
        <Button size="sm" variant="ghost" onClick={() => handleManageSemesters(row)}>Manage Semesters</Button>
      ),
    },
  ];

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h2 className="text-xl font-bold text-white tracking-tight">Academic Degree Programs & Courses</h2>
          <p className="text-xs text-slate-400">Configure UG/PG degree programs, credit hours, and regulations.</p>
        </div>
        <Button leftIcon={<Plus className="w-4 h-4" />} onClick={() => setIsCreateModalOpen(true)}>Create Program</Button>
      </div>

      <Table columns={columns} data={courses} searchPlaceholder="Search courses & programs..." />

      {/* Create Program Modal */}
      <Modal isOpen={isCreateModalOpen} onClose={() => setIsCreateModalOpen(false)} title="Create Degree Program">
        <form onSubmit={handleCreateProgram} className="space-y-4">
          <Input label="Program Code" placeholder="e.g. BTECH-AI, MTECH-CS" value={code} onChange={(e) => setCode(e.target.value)} required />
          <Input label="Program Title" placeholder="e.g. B.Tech Artificial Intelligence & Data Science" value={title} onChange={(e) => setTitle(e.target.value)} required />
          <Input label="Total Credits" type="number" value={credits} onChange={(e) => setCredits(parseInt(e.target.value) || 0)} required />
          <div className="flex justify-end gap-3 pt-2">
            <Button type="button" variant="ghost" onClick={() => setIsCreateModalOpen(false)}>Cancel</Button>
            <Button type="submit">Create Program</Button>
          </div>
        </form>
      </Modal>

      {/* Semester Management Modal */}
      <Modal isOpen={isSemesterModalOpen} onClose={() => setIsSemesterModalOpen(false)} title={`Semester Configuration: ${selectedCourse?.code}`}>
        <div className="space-y-4">
          <p className="text-xs text-slate-300">Managing semesters for <span className="text-white font-bold">{selectedCourse?.title}</span>.</p>
          <div className="grid grid-cols-2 gap-3">
            {[1, 2, 3, 4, 5, 6, 7, 8].map((sem) => (
              <div key={sem} className="p-3 bg-slate-950/80 border border-slate-800 rounded-xl flex items-center justify-between">
                <span className="text-xs font-bold text-white">Semester {sem}</span>
                <Badge variant={sem <= 6 ? 'success' : 'neutral'}>{sem <= 6 ? 'Active' : 'Upcoming'}</Badge>
              </div>
            ))}
          </div>
          <div className="flex justify-end pt-2">
            <Button size="sm" onClick={() => setIsSemesterModalOpen(false)}>Done</Button>
          </div>
        </div>
      </Modal>
    </div>
  );
};
