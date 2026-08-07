import React, { useState, useEffect } from 'react';
import { adminService } from '../../services/adminService';
import { Subject } from '../../types/api';
import { Table, Column } from '../../components/ui/Table';
import { Button } from '../../components/ui/Button';
import { Badge } from '../../components/ui/Badge';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const SubjectCurriculumManager: React.FC = () => {
  const dispatch = useAppDispatch();
  const [subjects, setSubjects] = useState<Subject[]>([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingSubject, setEditingSubject] = useState<Subject | null>(null);

  const [code, setCode] = useState('');
  const [name, setName] = useState('');
  const [credits, setCredits] = useState(4);
  const [lectureHours, setLectureHours] = useState(3);
  const [labHours, setLabHours] = useState(2);
  const [isElective, setIsElective] = useState(false);

  useEffect(() => {
    adminService.getSubjects().then(setSubjects);
  }, []);

  const handleOpenCreate = () => {
    setEditingSubject(null);
    setCode('');
    setName('');
    setCredits(4);
    setLectureHours(3);
    setLabHours(2);
    setIsElective(false);
    setIsModalOpen(true);
  };

  const handleOpenEdit = (subj: Subject) => {
    setEditingSubject(subj);
    setCode(subj.code);
    setName(subj.name);
    setCredits(subj.credits || 4);
    setLectureHours(subj.lectureHours || 0);
    setLabHours(subj.labHours || 0);
    setIsElective(!!subj.isElective);
    setIsModalOpen(true);
  };

  const handleDelete = (id: string) => {
    setSubjects((prev) => prev.filter((s) => s.id !== id));
    dispatch(addToast({ message: 'Subject removed from curriculum catalog.', type: 'success' }));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (editingSubject) {
      setSubjects((prev) =>
        prev.map((s) =>
          s.id === editingSubject.id
            ? { ...s, code, name, credits, lectureHours, labHours, isElective }
            : s
        )
      );
      dispatch(addToast({ message: `Subject ${code} updated successfully.`, type: 'success' }));
    } else {
      const newSubject: Subject = {
        id: `subj-${Date.now()}`,
        tenantId: 'tenant-main-01',
        departmentId: 'dept-01',
        code,
        name,
        credits,
        lectureHours,
        labHours,
        lectureHoursPerWeek: lectureHours,
        tutorialHoursPerWeek: 0,
        practicalHoursPerWeek: labHours,
        totalWeeklyHours: lectureHours + labHours,
        subjectCategory: isElective ? 'PROFESSIONAL_ELECTIVE' : 'CORE',
        subjectType: labHours > 0 ? 'LABORATORY' : 'THEORY',
        difficultyLevel: 'INTERMEDIATE',
        requiresLaboratory: labHours > 0,
        isElective,
        status: 'ACTIVE',
        createdAt: new Date().toISOString(),
        updatedAt: new Date().toISOString(),
      };
      setSubjects([...subjects, newSubject]);
      dispatch(addToast({ message: `Subject ${code} added to curriculum catalog.`, type: 'success' }));
    }
    setIsModalOpen(false);
  };

  const columns: Column<Subject>[] = [
    { key: 'code', header: 'Subject Code', sortable: true, render: (row) => <span className="font-mono font-bold text-indigo-400">{row.code}</span> },
    { key: 'name', header: 'Subject Title', sortable: true, render: (row) => <span className="font-semibold text-white">{row.name}</span> },
    { key: 'credits', header: 'Credits', render: (row) => <span className="text-xs font-bold text-slate-300">{row.credits} Cr</span> },
    { key: 'lectureHours', header: 'Weekly Lecture/Lab', render: (row) => <span className="text-xs text-slate-400">{row.lectureHours}h Theory / {row.labHours}h Lab</span> },
    { key: 'isElective', header: 'Type', render: (row) => <Badge variant={row.isElective ? 'purple' : 'neutral'}>{row.isElective ? 'ELECTIVE' : 'CORE'}</Badge> },
    {
      key: 'actions',
      header: 'Actions',
      render: (row) => (
        <div className="flex items-center gap-2">
          <Button size="sm" variant="ghost" leftIcon={<Edit2 className="w-3.5 h-3.5" />} onClick={() => handleOpenEdit(row)}>Edit</Button>
          <Button size="sm" variant="danger" leftIcon={<Trash2 className="w-3.5 h-3.5" />} onClick={() => handleDelete(row.id)}>Delete</Button>
        </div>
      ),
    },
  ];

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h2 className="text-xl font-bold text-white tracking-tight">Subject & Curriculum Catalog</h2>
          <p className="text-xs text-slate-400">Map weekly theory and lab contact hours, required room types, and prerequisites.</p>
        </div>
        <Button leftIcon={<Plus className="w-4 h-4" />} onClick={handleOpenCreate}>Add Subject</Button>
      </div>

      <Table columns={columns} data={subjects} searchPlaceholder="Search subjects by code or name..." />

      <Modal isOpen={isModalOpen} onClose={() => setIsModalOpen(false)} title={editingSubject ? 'Edit Subject' : 'Add Subject to Curriculum'}>
        <form onSubmit={handleSubmit} className="space-y-4">
          <Input label="Subject Code" placeholder="e.g. CS-305" value={code} onChange={(e) => setCode(e.target.value)} required />
          <Input label="Subject Name" placeholder="e.g. Operating Systems" value={name} onChange={(e) => setName(e.target.value)} required />
          <div className="grid grid-cols-3 gap-3">
            <Input label="Credits" type="number" value={credits} onChange={(e) => setCredits(parseInt(e.target.value) || 0)} required />
            <Input label="Theory Hours/wk" type="number" value={lectureHours} onChange={(e) => setLectureHours(parseInt(e.target.value) || 0)} required />
            <Input label="Lab Hours/wk" type="number" value={labHours} onChange={(e) => setLabHours(parseInt(e.target.value) || 0)} required />
          </div>
          <label className="flex items-center gap-2 text-xs text-slate-300 pt-1 cursor-pointer">
            <input type="checkbox" checked={isElective} onChange={(e) => setIsElective(e.target.checked)} className="rounded bg-slate-800 border-slate-700 text-indigo-500 focus:ring-0" />
            Is Professional / Open Elective Course
          </label>
          <div className="flex justify-end gap-3 pt-2">
            <Button type="button" variant="ghost" onClick={() => setIsModalOpen(false)}>Cancel</Button>
            <Button type="submit">{editingSubject ? 'Save Changes' : 'Add Subject'}</Button>
          </div>
        </form>
      </Modal>
    </div>
  );
};
