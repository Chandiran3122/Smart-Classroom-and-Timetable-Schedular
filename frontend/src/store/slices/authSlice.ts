import { createSlice, PayloadAction } from '@reduxjs/toolkit';
import { LoginResponse } from '../../types/api';

export type UserRole = 'ADMIN' | 'DEPT_HEAD' | 'FACULTY' | 'STUDENT';

export interface AuthState {
  isAuthenticated: boolean;
  token: string | null;
  userId: string | null;
  tenantId: string | null;
  email: string | null;
  firstName: string | null;
  lastName: string | null;
  department: string | null;
  roles: UserRole[];
  activeRole: UserRole;
  isLoading: boolean;
  error: string | null;
}

const initialToken = localStorage.getItem('jwt_token');
const initialUserJson = localStorage.getItem('auth_user');
const initialUser = initialUserJson ? JSON.parse(initialUserJson) : null;

const initialState: AuthState = {
  isAuthenticated: !!initialToken,
  token: initialToken,
  userId: initialUser?.userId || 'usr-admin-01',
  tenantId: initialUser?.tenantId || 'tenant-main-01',
  email: initialUser?.email || 'admin@smartclassroom.dev',
  firstName: initialUser?.firstName || 'Principal',
  lastName: initialUser?.lastName || 'Architect',
  department: initialUser?.department || 'Computer Science & Engineering',
  roles: (initialUser?.roles as UserRole[]) || ['ADMIN'],
  activeRole: (initialUser?.activeRole as UserRole) || 'ADMIN',
  isLoading: false,
  error: null,
};

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {
    setCredentials: (state, action: PayloadAction<LoginResponse>) => {
      const { token, userId, tenantId, email, firstName, lastName, department, roles } = action.payload;
      state.isAuthenticated = true;
      state.token = token;
      state.userId = userId;
      state.tenantId = tenantId;
      state.email = email;
      state.firstName = firstName;
      state.lastName = lastName;
      state.department = department || 'Computer Science & Engineering';
      state.roles = roles as UserRole[];
      state.activeRole = (roles[0] as UserRole) || 'ADMIN';
      state.error = null;

      localStorage.setItem('jwt_token', token);
      localStorage.setItem('auth_user', JSON.stringify({
        userId,
        tenantId,
        email,
        firstName,
        lastName,
        department: state.department,
        roles,
        activeRole: state.activeRole,
      }));
    },
    setActiveRole: (state, action: PayloadAction<UserRole>) => {
      state.activeRole = action.payload;
      const stored = localStorage.getItem('auth_user');
      if (stored) {
        const parsed = JSON.parse(stored);
        localStorage.setItem('auth_user', JSON.stringify({ ...parsed, activeRole: action.payload }));
      }
    },
    logout: (state) => {
      state.isAuthenticated = false;
      state.token = null;
      state.userId = null;
      state.tenantId = null;
      state.email = null;
      state.firstName = null;
      state.lastName = null;
      state.department = null;
      state.roles = [];
      state.activeRole = 'ADMIN';
      state.error = null;


      localStorage.removeItem('jwt_token');
      localStorage.removeItem('auth_user');
    },

    setAuthError: (state, action: PayloadAction<string>) => {
      state.error = action.payload;
      state.isLoading = false;
    },
    setAuthLoading: (state, action: PayloadAction<boolean>) => {
      state.isLoading = action.payload;
    },
  },
});

export const { setCredentials, setActiveRole, logout, setAuthError, setAuthLoading } = authSlice.actions;
export default authSlice.reducer;
