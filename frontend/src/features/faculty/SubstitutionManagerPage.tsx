import React, { useState, useEffect } from 'react';
import { facultyService, SubstitutionCandidate } from '../../services/facultyService';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Table, Column } from '../../components/ui/Table';
import { UserCheck } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const SubstitutionManagerPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const [candidates, setCandidates] = useState<SubstitutionCandidate[]>([]);
  const [assignedId, setAssignedId] = useState<string | null>(null);

  useEffect(() => {
    facultyService.findSubstitutes('leave-101').then(setCandidates);
  }, []);

  const handleAssignSubstitute = (candidate: SubstitutionCandidate) => {
    setAssignedId(candidate.facultyId);
    dispatch(addToast({ message: `Assigned ${candidate.facultyName} as substitute for CS-301 lecture!`, type: 'success' }));
  };

  const columns: Column<SubstitutionCandidate>[] = [
    { key: 'facultyName', header: 'Faculty Candidate', sortable: true, render: (row) => <span className="font-bold text-white">{row.facultyName}</span> },
    { key: 'department', header: 'Department', render: (row) => <span className="text-xs text-slate-300">{row.department}</span> },
    { key: 'matchScore', header: 'AI Match Score', sortable: true, render: (row) => <Badge variant="purple">{row.matchScore}% Match</Badge> },
    { key: 'isAvailableInSlot', header: 'Slot Availability', render: (row) => <Badge variant={row.isAvailableInSlot ? 'success' : 'danger'}>{row.isAvailableInSlot ? 'VACANT' : 'BUSY'}</Badge> },
    {
      key: 'action',
      header: 'Assign',
      render: (row) => (
        assignedId === row.facultyId ? (
          <Badge variant="success">ASSIGNED ✓</Badge>
        ) : (
          <Button size="sm" leftIcon={<UserCheck className="w-3.5 h-3.5" />} onClick={() => handleAssignSubstitute(row)}>
            Assign Substitute
          </Button>
        )
      ),
    },
  ];

  return (
    <div className="space-y-6">
      <div>
        <h2 className="text-xl font-bold text-white tracking-tight">Faculty Leave & Emergency Substitution Engine</h2>
        <p className="text-xs text-slate-400">{/*AI-ranked substitute candidates based on subject qualification, slot availability, and workload balance.*/}</p>
      </div>

      <Table columns={columns} data={candidates} searchPlaceholder="Filter substitute candidates..." />
    </div>
  );
};
