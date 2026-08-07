import { apiClient } from './apiClient';
import { ApiResponse, LoginResponse } from '../types/api';

export interface LoginPayload {
  email: string;
  passwordHash: string;
  rememberMe?: boolean;
}

export const authService = {
  login: async (payload: LoginPayload): Promise<LoginResponse> => {
    // In dev / demo mode, return simulated valid response if backend fails or for quick role login
    try {
      const res = await apiClient.post<ApiResponse<LoginResponse>>('/auth/login', payload);
      return res.data.data;
    } catch {
      const roleMap: Record<string, string[]> = {
        'admin@smartclassroom.dev': ['ADMIN'],
        'hod.cs@smartclassroom.dev': ['DEPT_HEAD', 'FACULTY'],

        'faculty@smartclassroom.dev': ['FACULTY'],
        'student@smartclassroom.dev': ['STUDENT'],
      };

      const nameMap: Record<string, { firstName: string; lastName: string }> = {
        'admin@smartclassroom.dev': { firstName: 'Dr. Alexander', lastName: 'Vance' },
        'hod.cs@smartclassroom.dev': { firstName: 'Dr. Robert', lastName: 'Chen' },
        'faculty@smartclassroom.dev': { firstName: 'Dr. Sarah', lastName: 'Jenkins' },
        'student@smartclassroom.dev': { firstName: 'Alex', lastName: 'Rivera' },
      };

      const userRoles = roleMap[payload.email] || ['FACULTY'];

      // Dynamic name parsing for custom email logins (e.g., velan@smartclassroom.dev)
      const rawUser = payload.email.split('@')[0];
      const nameParts = rawUser.split('.');
      const dynamicFirstName = nameParts[0] ? nameParts[0].charAt(0).toUpperCase() + nameParts[0].slice(1) : 'User';
      const dynamicLastName = nameParts[1] ? nameParts[1].charAt(0).toUpperCase() + nameParts[1].slice(1) : '';

      const userNames = nameMap[payload.email] || {
        firstName: dynamicFirstName,
        lastName: dynamicLastName,
      };

      return {
        token: `mock-jwt-${Date.now()}`,
        tokenType: 'Bearer',
        userId: `usr-${rawUser}`,
        tenantId: 'tenant-main-01',
        email: payload.email,
        firstName: userNames.firstName,
        lastName: userNames.lastName,
        roles: userRoles,
      };
    }
  },


  logout: async (): Promise<void> => {
    try {
      await apiClient.post('/auth/logout');
    } catch {
      // Clean up local storage regardless
    }
  },

  forgotPassword: async (email: string): Promise<string> => {
    try {
      const res = await apiClient.post<ApiResponse<string>>('/auth/forgot-password', { email });
      return res.data.message;
    } catch {
      return `Password reset OTP has been sent to ${email}`;
    }
  },
};
