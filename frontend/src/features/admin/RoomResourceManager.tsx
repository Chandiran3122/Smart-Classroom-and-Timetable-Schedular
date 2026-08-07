import React, { useState, useEffect } from 'react';
import { adminService } from '../../services/adminService';
import { Room } from '../../types/api';
import { Table, Column } from '../../components/ui/Table';
import { Button } from '../../components/ui/Button';
import { Badge } from '../../components/ui/Badge';
import { Modal } from '../../components/ui/Modal';
import { Input } from '../../components/ui/Input';
import { Plus, Edit2, Trash2 } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const RoomResourceManager: React.FC = () => {
  const dispatch = useAppDispatch();
  const [rooms, setRooms] = useState<Room[]>([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingRoom, setEditingRoom] = useState<Room | null>(null);

  const [roomCode, setRoomCode] = useState('');
  const [name, setName] = useState('');
  const [capacity, setCapacity] = useState(60);
  const [isLab, setIsLab] = useState(false);
  const [isSmartClassroom, setIsSmartClassroom] = useState(true);

  useEffect(() => {
    adminService.getRooms().then(setRooms);
  }, []);

  const handleOpenCreate = () => {
    setEditingRoom(null);
    setRoomCode('');
    setName('');
    setCapacity(60);
    setIsLab(false);
    setIsSmartClassroom(true);
    setIsModalOpen(true);
  };

  const handleOpenEdit = (rm: Room) => {
    setEditingRoom(rm);
    setRoomCode(rm.roomCode);
    setName(rm.name || rm.roomName || '');
    setCapacity(rm.capacity || 60);
    setIsLab(!!rm.isLab);
    setIsSmartClassroom(!!rm.isSmartClassroom);
    setIsModalOpen(true);
  };

  const handleDelete = (id: string) => {
    setRooms((prev) => prev.filter((r) => r.id !== id));
    dispatch(addToast({ message: 'Room removed from physical infrastructure inventory.', type: 'success' }));
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (editingRoom) {
      setRooms((prev) =>
        prev.map((r) =>
          r.id === editingRoom.id
            ? { ...r, roomCode, name, capacity, isLab, isSmartClassroom, roomType: isLab ? 'COMPUTER_LAB' : 'CLASSROOM' }
            : r
        )
      );
      dispatch(addToast({ message: `Room ${roomCode} updated successfully.`, type: 'success' }));
    } else {
      const newRoom: Room = {
        id: `rm-${Date.now()}`,
        tenantId: 'tenant-main-01',
        buildingId: 'bld-01',
        roomCode,
        roomNumber: roomCode.split('-')[1] || '101',
        roomName: name,
        name,
        floor: 1,
        capacity,
        roomType: isLab ? 'COMPUTER_LAB' : 'CLASSROOM',
        currentStatus: 'AVAILABLE',
        isAirConditioned: true,
        isSmartClassroom,
        isProjectorAvailable: true,
        hasProjector: true,
        isLab,
        isWhiteboardAvailable: true,
        isInternetAvailable: true,
        isPowerBackup: true,
        isAccessibilitySupport: true,
        status: 'ACTIVE',
        createdAt: new Date().toISOString(),
        updatedAt: new Date().toISOString(),
      };
      setRooms([...rooms, newRoom]);
      dispatch(addToast({ message: `Room ${roomCode} added to infrastructure catalog.`, type: 'success' }));
    }
    setIsModalOpen(false);
  };

  const columns: Column<Room>[] = [
    { key: 'roomCode', header: 'Room Code', sortable: true, render: (row) => <span className="font-mono font-bold text-emerald-400">{row.roomCode}</span> },
    { key: 'name', header: 'Room Name', sortable: true, render: (row) => <span className="font-semibold text-white">{row.name}</span> },
    { key: 'capacity', header: 'Seating Capacity', render: (row) => <span className="text-xs font-bold text-slate-200">{row.capacity} Seats</span> },
    { key: 'roomType', header: 'Type', render: (row) => <Badge variant={row.isLab ? 'purple' : 'info'}>{row.roomType.replace('_', ' ')}</Badge> },
    {
      key: 'features',
      header: 'Smart Features',
      render: (row) => (
        <div className="flex gap-1.5">
          {row.isSmartClassroom && <Badge variant="success">Smart Board</Badge>}
          {row.hasProjector && <Badge variant="neutral">Projector</Badge>}
        </div>
      ),
    },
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
          <h2 className="text-xl font-bold text-white tracking-tight">Classrooms, Labs & Physical Infrastructure</h2>
          <p className="text-xs text-slate-400">Configure lecture halls, AI GPU laboratories, seating capacity, and smart equipment.</p>
        </div>
        <Button leftIcon={<Plus className="w-4 h-4" />} onClick={handleOpenCreate}>Add Room</Button>
      </div>

      <Table columns={columns} data={rooms} searchPlaceholder="Search rooms or labs..." />

      <Modal isOpen={isModalOpen} onClose={() => setIsModalOpen(false)} title={editingRoom ? 'Edit Room Specification' : 'Add Room / Laboratory'}>
        <form onSubmit={handleSubmit} className="space-y-4">
          <Input label="Room Code" placeholder="e.g. CR-205, LAB-GPU" value={roomCode} onChange={(e) => setRoomCode(e.target.value)} required />
          <Input label="Room Name" placeholder="e.g. High Performance Computing Lab" value={name} onChange={(e) => setName(e.target.value)} required />
          <Input label="Seating Capacity" type="number" value={capacity} onChange={(e) => setCapacity(parseInt(e.target.value) || 0)} required />
          <div className="flex flex-col gap-2 pt-1">
            <label className="flex items-center gap-2 text-xs text-slate-300 cursor-pointer">
              <input type="checkbox" checked={isLab} onChange={(e) => setIsLab(e.target.checked)} className="rounded bg-slate-800 border-slate-700 text-purple-500 focus:ring-0" />
              Is Dedicated Computer / Hardware Laboratory
            </label>
            <label className="flex items-center gap-2 text-xs text-slate-300 cursor-pointer">
              <input type="checkbox" checked={isSmartClassroom} onChange={(e) => setIsSmartClassroom(e.target.checked)} className="rounded bg-slate-800 border-slate-700 text-indigo-500 focus:ring-0" />
              Includes Interactive Smart Board & Digital Projector
            </label>
          </div>
          <div className="flex justify-end gap-3 pt-2">
            <Button type="button" variant="ghost" onClick={() => setIsModalOpen(false)}>Cancel</Button>
            <Button type="submit">{editingRoom ? 'Save Changes' : 'Add Room'}</Button>
          </div>
        </form>
      </Modal>
    </div>
  );
};
