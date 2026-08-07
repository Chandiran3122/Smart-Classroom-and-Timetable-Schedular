import React, { useState, useEffect } from 'react';
import { adminService } from '../../services/adminService';
import { Department } from '../../types/api';
import { Table, Column } from '../../components/ui/Table';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const DepartmentManager: React.FC = () => {
  const dispatch = useAppDispatch();
  const [departments, setDepartments] = useState<Department[]>([]);
  const [, setIsLoading] = useState(true);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingDept, setEditingDept] = useState<Department | null>(null);
  const [code, setCode] = useState('');
  const [name, setName] = useState('');

  useEffect(() => {
    loadDepartments();
  }, []);

  const loadDepartments = async () => {
    setIsLoading(true);
    try {
      const data = await adminService.getDepartments();
      setDepartments(data);
    } finally {
      setIsLoading(false);
    }
  };

  const handleOpenCreate = () => {
    setEditingDept(null);
    setCode('');
    setName('');
    setIsModalOpen(true);
  };

  const handleOpenEdit = (dept: Department) => {
    setEditingDept(dept);
    setCode(dept.code);
    setName(dept.name);
    setIsModalOpen(true);
  };

  const handleDelete = (id: string) => {
    setDepartments((prev) => prev.filter((d) => d.id !== id));
    dispatch(addToast({ message: 'Department removed successfully.', type: 'success' }));
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (editingDept) {
      setDepartments((prev) => prev.map((d) => (d.id === editingDept.id ? { ...d, code, name } : d)));
      dispatch(addToast({ message: `Department ${code} updated successfully.`, type: 'success' }));
    } else {
      const newDept = await adminService.createDepartment({ code, name });
      setDepartments([...departments, newDept]);
      dispatch(addToast({ message: `Department ${code} created successfully.`, type: 'success' }));
    }
    setCode('');
    setName('');
    setEditingDept(null);
    setIsModalOpen(false);
  };

  const columns: Column<Department>[] = [
    { key: 'code', header: 'Department Code', sortable: true, render: (row) => <span className="font-mono font-bold text-indigo-400">{row.code}</span> },
    { key: 'name', header: 'Department Name', sortable: true, render: (row) => <span className="font-semibold text-white">{row.name}</span> },
    { key: 'createdAt', header: 'Created Date', render: (row) => <span className="text-slate-400 text-xs">{row.createdAt || '2026-01-10'}</span> },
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
          <h2 className="text-xl font-bold text-white tracking-tight">Academic & Administrative Departments</h2>
          <p className="text-xs text-slate-400">Manage university departments, codes, and HOD assignments.</p>
        </div>
        <Button leftIcon={<Plus className="w-4 h-4" />} onClick={handleOpenCreate}>
          Add Department
        </Button>
      </div>

      <Table columns={columns} data={departments} searchPlaceholder="Filter departments..." />

      <Modal isOpen={isModalOpen} onClose={() => setIsModalOpen(false)} title={editingDept ? 'Edit Department' : 'Create New Department'}>
        <form onSubmit={handleSubmit} className="space-y-4">
          <Input label="Department Code" placeholder="e.g. CS, ECE, MECH" value={code} onChange={(e) => setCode(e.target.value)} required />
          <Input label="Department Name" placeholder="e.g. Computer Science & Engineering" value={name} onChange={(e) => setName(e.target.value)} required />
          <div className="flex justify-end gap-3 pt-2">
            <Button type="button" variant="ghost" onClick={() => setIsModalOpen(false)}>Cancel</Button>
            <Button type="submit">{editingDept ? 'Save Changes' : 'Create Department'}</Button>
          </div>
        </form>
      </Modal>
    </div>
  );
};
