import { apiClient } from './apiClient';
import { ApiResponse } from '../types/api';
import { NotificationItem } from '../store/slices/notificationSlice';

export const notificationService = {
  getNotifications: async (): Promise<NotificationItem[]> => {
    try {
      const res = await apiClient.get<ApiResponse<NotificationItem[]>>('/api/v1/notifications');
      return res.data.data;
    } catch {
      return [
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
          title: 'Smart QR Attendance Session',
          message: 'Dynamic QR attendance session opened for CS-301 in Room 204.',
          type: 'INFO',
          category: 'ATTENDANCE',
          timestamp: '1 hour ago',
          isRead: true,
        },
      ];
    }
  },

  markAsRead: async (id: string): Promise<void> => {
    try {
      await apiClient.put(`/api/v1/notifications/${id}/read`);
    } catch {
      // Handled in Redux store
    }
  },
};
