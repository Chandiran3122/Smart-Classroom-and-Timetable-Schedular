import React, { useState, useEffect } from 'react';
import { Modal } from '../../components/ui/Modal';
import { Button } from '../../components/ui/Button';
import { Badge } from '../../components/ui/Badge';
import { Play, Square } from 'lucide-react';
import { GAJobStatus } from '../../types/api';

export interface GeneticAlgorithmConsoleModalProps {
  isOpen: boolean;
  onClose: () => void;
}

export const GeneticAlgorithmConsoleModal: React.FC<GeneticAlgorithmConsoleModalProps> = ({
  isOpen,
  onClose,
}) => {
  const [isRunning, setIsRunning] = useState(false);
  const [jobStatus, setJobStatus] = useState<GAJobStatus>({
    jobId: 'ga-job-2026-88',
    status: 'COMPLETED',
    currentGeneration: 200,
    maxGenerations: 200,
    fitnessScore: 0.998,
    hardConflictsCount: 0,
    softConflictsCount: 0,
    elapsedSeconds: 18,
  });

  useEffect(() => {
    let interval: NodeJS.Timeout;
    if (isRunning) {
      interval = setInterval(() => {
        setJobStatus((prev) => {
          if (prev.currentGeneration >= 200) {
            setIsRunning(false);
            return { ...prev, status: 'COMPLETED', hardConflictsCount: 0, softConflictsCount: 0, fitnessScore: 0.998 };
          }
          return {
            ...prev,
            currentGeneration: prev.currentGeneration + 10,
            fitnessScore: Math.min(0.998, prev.fitnessScore + 0.015),
            hardConflictsCount: Math.max(0, prev.hardConflictsCount - 1),
            softConflictsCount: Math.max(0, prev.softConflictsCount - 2),
            elapsedSeconds: prev.elapsedSeconds + 1,
          };
        });
      }, 500);
    }
    return () => clearInterval(interval);
  }, [isRunning]);

  const handleStartGA = async () => {
    setJobStatus({
      jobId: `ga-job-${Date.now()}`,
      status: 'RUNNING',
      currentGeneration: 10,
      maxGenerations: 200,
      fitnessScore: 0.820,
      hardConflictsCount: 8,
      softConflictsCount: 18,
      elapsedSeconds: 1,
    });
    setIsRunning(true);
  };

  const handleStopGA = () => {
    setIsRunning(false);
    setJobStatus((prev) => ({ ...prev, status: 'CANCELLED' }));
  };

  return (
    <Modal isOpen={isOpen} onClose={onClose} title="AI Genetic Algorithm Timetable Optimization Console" maxWidth="2xl">
      <div className="space-y-6">
        {/* Progress Banner */}
        <div className="p-5 bg-gradient-to-r from-slate-900 via-indigo-950/80 to-purple-950/60 rounded-2xl border border-indigo-500/30 space-y-4">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2">
              <Badge variant={jobStatus.status === 'RUNNING' ? 'purple' : 'success'} pulse={jobStatus.status === 'RUNNING'}>
                {jobStatus.status}
              </Badge>
              <span className="text-xs text-slate-400 font-mono">Job ID: {jobStatus.jobId}</span>
            </div>
            <span className="text-xs font-bold text-emerald-400 font-mono">
              Fitness Score: {(jobStatus.fitnessScore * 100).toFixed(1)}%
            </span>
          </div>

          {/* Progress Bar */}
          <div className="space-y-1">
            <div className="flex justify-between text-xs text-slate-300">
              <span>Generation Progress ({jobStatus.currentGeneration} / {jobStatus.maxGenerations})</span>
              <span>{Math.round((jobStatus.currentGeneration / jobStatus.maxGenerations) * 100)}%</span>
            </div>
            <div className="w-full bg-slate-950 rounded-full h-2.5 overflow-hidden border border-slate-800">
              <div
                className="bg-gradient-to-r from-indigo-500 to-purple-500 h-full transition-all duration-300"
                style={{ width: `${(jobStatus.currentGeneration / jobStatus.maxGenerations) * 100}%` }}
              ></div>
            </div>
          </div>
        </div>

        {/* Live Metrics Grid */}
        <div className="grid grid-cols-3 gap-4">
          <div className="p-4 bg-slate-950/80 border border-slate-800 rounded-xl text-center space-y-1">
            <span className="text-[11px] font-semibold text-slate-400 uppercase">Hard Conflicts</span>
            <div className={`text-xl font-extrabold ${jobStatus.hardConflictsCount === 0 ? 'text-emerald-400' : 'text-rose-400'}`}>
              {jobStatus.hardConflictsCount}
            </div>
          </div>

          <div className="p-4 bg-slate-950/80 border border-slate-800 rounded-xl text-center space-y-1">
            <span className="text-[11px] font-semibold text-slate-400 uppercase">Soft Conflicts</span>
            <div className={`text-xl font-extrabold ${jobStatus.softConflictsCount === 0 ? 'text-emerald-400' : 'text-amber-400'}`}>
              {jobStatus.softConflictsCount}
            </div>
          </div>

          <div className="p-4 bg-slate-950/80 border border-slate-800 rounded-xl text-center space-y-1">
            <span className="text-[11px] font-semibold text-slate-400 uppercase">Elapsed Time</span>
            <div className="text-xl font-extrabold text-white font-mono">{jobStatus.elapsedSeconds}s</div>
          </div>
        </div>

        {/* Action Controls */}
        <div className="flex items-center justify-end gap-3 pt-2">
          {isRunning ? (
            <Button variant="danger" leftIcon={<Square className="w-4 h-4" />} onClick={handleStopGA}>
              Stop GA Evolution
            </Button>
          ) : (
            <Button leftIcon={<Play className="w-4 h-4 text-emerald-400" />} onClick={handleStartGA}>
              Re-run Optimization Run
            </Button>
          )}
        </div>
      </div>
    </Modal>
  );
};
