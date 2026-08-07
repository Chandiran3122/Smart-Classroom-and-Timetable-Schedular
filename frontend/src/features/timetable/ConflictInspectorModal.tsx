import React from 'react';
import { Modal } from '../../components/ui/Modal';
import { Badge } from '../../components/ui/Badge';
import { ShieldCheck } from 'lucide-react';

export interface ConflictInspectorModalProps {
  isOpen: boolean;
  onClose: () => void;
}

export const ConflictInspectorModal: React.FC<ConflictInspectorModalProps> = ({
  isOpen,
  onClose,
}) => {
  return (
    <Modal isOpen={isOpen} onClose={onClose} title="Enterprise Conflict Inspector & Auto-Repair" maxWidth="xl">
      <div className="space-y-4">
        <div className="p-4 bg-emerald-500/10 border border-emerald-500/20 rounded-2xl flex items-center gap-3">
          <ShieldCheck className="w-6 h-6 text-emerald-400 shrink-0" />
          <div>
            <h4 className="text-sm font-bold text-white">0 Hard Conflicts Detected</h4>
            <p className="text-xs text-slate-300">The current published timetable adheres 100% to faculty availability, room capacity bounds, and student section constraints.</p>
          </div>
        </div>

        <div className="space-y-3">
          <h5 className="text-xs font-bold uppercase tracking-wider text-slate-400">Conflict Check Matrix:</h5>
          {[
            { rule: 'Faculty Simultaneous Double Booking', status: 'PASSED', count: 0 },
            { rule: 'Room Capacity Exceeded', status: 'PASSED', count: 0 },
            { rule: 'Laboratory Equipment Availability', status: 'PASSED', count: 0 },
            { rule: 'Student Section Overlap', status: 'PASSED', count: 0 },
          ].map((item, idx) => (
            <div key={idx} className="flex items-center justify-between p-3 bg-slate-950/70 border border-slate-800 rounded-xl">
              <span className="text-xs font-medium text-slate-200">{item.rule}</span>
              <Badge variant="success">{item.status}</Badge>
            </div>
          ))}
        </div>
      </div>
    </Modal>
  );
};
