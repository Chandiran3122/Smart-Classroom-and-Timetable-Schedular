import { createSlice, PayloadAction } from '@reduxjs/toolkit';

export interface NotificationItem {
  id: string;
  title: string;
  message: string;
  type: 'INFO' | 'SUCCESS' | 'WARNING' | 'ERROR';
  category: 'SYSTEM' | 'TIMETABLE' | 'ATTENDANCE' | 'SUBSTITUTION' | 'AI';
  timestamp: string;
  isRead: boolean;
  actionUrl?: string;
}

export interface ToastAlert {
  id: string;
  message: string;
  type: 'info' | 'success' | 'warning' | 'error';
  durationMs?: number;
}

export interface NotificationState {
  unreadCount: number;
  items: NotificationItem[];
  toasts: ToastAlert[];
}

const initialNotifications: NotificationItem[] = [
  {
    id: 'notif-1',
    title: 'Timetable Optimization Converged',
    message: 'GA Timetable Optimization Job #GA-2026-88 finished with 0 hard conflicts.',
    type: 'SUCCESS',
    category: 'TIMETABLE',
    timestamp: '5 mins ago',
    isRead: false,
  },
  {
    id: 'notif-2',
    title: 'Faculty Emergency Leave Request',
    message: 'Dr. Sarah Jenkins requested leave for 26th July. Substitute recommended: Prof. Alan Vance.',
    type: 'WARNING',
    category: 'SUBSTITUTION',
    timestamp: '15 mins ago',
    isRead: false,
  },
  {
    id: 'notif-3',
    title: 'Smart QR Attendance Verification',
    message: 'Dynamic QR attendance session opened for CS-301 in Room 204 (15s decay).',
    type: 'INFO',
    category: 'ATTENDANCE',
    timestamp: '1 hour ago',
    isRead: true,
  },
];

const initialState: NotificationState = {
  unreadCount: initialNotifications.filter((n) => !n.isRead).length,
  items: initialNotifications,
  toasts: [],
};

const notificationSlice = createSlice({
  name: 'notification',
  initialState,
  reducers: {
    addNotification: (state, action: PayloadAction<Omit<NotificationItem, 'id' | 'timestamp' | 'isRead'>>) => {
      const newNotif: NotificationItem = {
        ...action.payload,
        id: `notif-${Date.now()}`,
        timestamp: 'Just now',
        isRead: false,
      };
      state.items.unshift(newNotif);
      state.unreadCount += 1;
    },
    markAsRead: (state, action: PayloadAction<string>) => {
      const notif = state.items.find((item) => item.id === action.payload);
      if (notif && !notif.isRead) {
        notif.isRead = true;
        state.unreadCount = Math.max(0, state.unreadCount - 1);
      }
    },
    markAllAsRead: (state) => {
      state.items.forEach((item) => {
        item.isRead = true;
      });
      state.unreadCount = 0;
    },
    addToast: (state, action: PayloadAction<Omit<ToastAlert, 'id'>>) => {
      const toast: ToastAlert = {
        ...action.payload,
        id: `toast-${Date.now()}-${Math.random()}`,
      };
      state.toasts.push(toast);
    },
    removeToast: (state, action: PayloadAction<string>) => {
      state.toasts = state.toasts.filter((t) => t.id !== action.payload);
    },
  },
});

export const { addNotification, markAsRead, markAllAsRead, addToast, removeToast } = notificationSlice.actions;
export default notificationSlice.reducer;
