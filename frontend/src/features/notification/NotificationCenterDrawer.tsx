import React from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { toggleNotificationCenter } from '../../store/slices/themeSlice';
import { markAsRead, markAllAsRead } from '../../store/slices/notificationSlice';
import { X, Bell, Check } from 'lucide-react';
import { Badge } from '../../components/ui/Badge';

export const NotificationCenterDrawer: React.FC = () => {
  const dispatch = useAppDispatch();
  const { isNotificationCenterOpen } = useAppSelector((state) => state.theme);
  const { items, unreadCount } = useAppSelector((state) => state.notification);

  if (!isNotificationCenterOpen) return null;

  return (
    <div className="fixed inset-0 z-50 flex justify-end bg-slate-950/60 backdrop-blur-sm animate-in fade-in duration-200">
      <div className="w-full max-w-md bg-slate-900 border-l border-slate-800 h-full flex flex-col shadow-2xl">
        {/* Header */}
        <div className="flex items-center justify-between p-4 border-b border-slate-800 bg-slate-950/50">
          <div className="flex items-center gap-2">
            <Bell className="w-5 h-5 text-indigo-400" />
            <h3 className="font-bold text-white text-base">Notification Center</h3>
            {unreadCount > 0 && <Badge variant="purple">{unreadCount} New</Badge>}
          </div>
          <button
            onClick={() => dispatch(toggleNotificationCenter())}
            className="p-1 text-slate-400 hover:text-white rounded-lg hover:bg-slate-800"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        {/* Action Controls */}
        <div className="flex justify-between items-center px-4 py-2 bg-slate-900 border-b border-slate-800/80 text-xs">
          <span className="text-slate-400">System & Timetable Alerts</span>
          {unreadCount > 0 && (
            <button
              onClick={() => dispatch(markAllAsRead())}
              className="text-indigo-400 hover:text-indigo-300 font-semibold flex items-center gap-1"
            >
              <Check className="w-3.5 h-3.5" /> Mark all read
            </button>
          )}
        </div>

        {/* List */}
        <div className="flex-1 overflow-y-auto p-4 space-y-3">
          {items.map((item) => (
            <div
              key={item.id}
              onClick={() => dispatch(markAsRead(item.id))}
              className={`p-3.5 rounded-2xl border transition-all cursor-pointer ${
                item.isRead ? 'bg-slate-950/40 border-slate-800/60 opacity-70' : 'bg-slate-900 border-indigo-500/30 shadow-md'
              }`}
            >
              <div className="flex items-start justify-between gap-2 mb-1">
                <h5 className="text-xs font-bold text-white">{item.title}</h5>
                <span className="text-[10px] text-slate-500 font-mono shrink-0">{item.timestamp}</span>
              </div>
              <p className="text-[11px] text-slate-300 leading-relaxed">{item.message}</p>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};
