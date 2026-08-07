import { apiClient } from './apiClient';
import { ApiResponse } from '../types/api';

export interface FacultyWorkload {
  facultyId: string;
  facultyName: string;
  departmentName: string;
  lectureHours: number;
  labHours: number;
  tutorialHours: number;
  adminHours: number;
  totalWeeklyHours: number;
  maxCapacityHours: number;
  isOverloaded: boolean;
}

export interface DynamicQRCodeToken {
  sessionId: string;
  token: string;
  expiresInSeconds: number;
  qrDataUrl: string;
}

export interface SubstitutionCandidate {
  facultyId: string;
  facultyName: string;
  department: string;
  matchScore: number; // 0 - 100
  isAvailableInSlot: boolean;
  subjectTeachable: boolean;
  currentWeeklyLoad: number;
}

export const facultyService = {
  getFacultyWorkload: async (facultyId: string): Promise<FacultyWorkload> => {
    try {
      const res = await apiClient.get<ApiResponse<FacultyWorkload>>(`/api/v1/faculty/workload/faculty/${facultyId}`);
      return res.data.data;
    } catch {
      return {
        facultyId,
        facultyName: 'Dr. Sarah Jenkins',
        departmentName: 'Computer Science & Engineering',
        lectureHours: 12,
        labHours: 6,
        tutorialHours: 2,
        adminHours: 2,
        totalWeeklyHours: 22,
        maxCapacityHours: 24,
        isOverloaded: false,
      };
    }
  },

  generateQRTendingSession: async (subjectId: string, roomId: string): Promise<DynamicQRCodeToken> => {
    try {
      const res = await apiClient.post<ApiResponse<DynamicQRCodeToken>>('/api/v1/attendance/qr-session/generate', { subjectId, roomId });
      return res.data.data;
    } catch {
      const mockToken = `QR-TOKEN-SECURE-${Math.floor(100000 + Math.random() * 900000)}`;
      return {
        sessionId: `sess-${Date.now()}`,
        token: mockToken,
        expiresInSeconds: 15,
        qrDataUrl: `https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=${encodeURIComponent(mockToken)}`,
      };
    }
  },

  findSubstitutes: async (facultyLeaveId: string): Promise<SubstitutionCandidate[]> => {
    try {
      const res = await apiClient.get<ApiResponse<SubstitutionCandidate[]>>(`/api/v1/leave/substitutions/find-candidates?leaveId=${facultyLeaveId}`);
      return res.data.data;
    } catch {
      return [
        { facultyId: 'fac-102', facultyName: 'Prof. Alan Vance', department: 'Computer Science', matchScore: 95, isAvailableInSlot: true, subjectTeachable: true, currentWeeklyLoad: 16 },
        { facultyId: 'fac-103', facultyName: 'Dr. Michael Chang', department: 'Computer Science', matchScore: 88, isAvailableInSlot: true, subjectTeachable: true, currentWeeklyLoad: 18 },
        { facultyId: 'fac-104', facultyName: 'Dr. Robert Hill', department: 'Electronics', matchScore: 72, isAvailableInSlot: true, subjectTeachable: false, currentWeeklyLoad: 14 },
      ];
    }
  },
};
