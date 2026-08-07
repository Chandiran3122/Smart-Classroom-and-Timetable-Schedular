import React from 'react';
import { clsx } from 'clsx';
import { AlertTriangle, CheckCircle2, Info, XCircle } from 'lucide-react';

export interface AlertProps {
  type?: 'info' | 'success' | 'warning' | 'error';
  title?: string;
  children: React.ReactNode;
  className?: string;
}

export const Alert: React.FC<AlertProps> = ({
  type = 'info',
  title,
  children,
  className,
}) => {
  const styles = {
    info: 'bg-sky-500/10 border-sky-500/30 text-sky-300 icon-sky',
    success: 'bg-emerald-500/10 border-emerald-500/30 text-emerald-300 icon-emerald',
    warning: 'bg-amber-500/10 border-amber-500/30 text-amber-300 icon-amber',
    error: 'bg-rose-500/10 border-rose-500/30 text-rose-300 icon-rose',
  };

  const icons = {
    info: <Info className="w-5 h-5 text-sky-400 shrink-0 mt-0.5" />,
    success: <CheckCircle2 className="w-5 h-5 text-emerald-400 shrink-0 mt-0.5" />,
    warning: <AlertTriangle className="w-5 h-5 text-amber-400 shrink-0 mt-0.5" />,
    error: <XCircle className="w-5 h-5 text-rose-400 shrink-0 mt-0.5" />,
  };

  return (
    <div className={clsx('flex gap-3 p-4 border rounded-2xl backdrop-blur-md', styles[type], className)}>
      {icons[type]}
      <div className="space-y-1">
        {title && <h5 className="font-bold text-sm leading-tight text-white">{title}</h5>}
        <div className="text-xs text-slate-300 leading-relaxed">{children}</div>
      </div>
    </div>
  );
};
