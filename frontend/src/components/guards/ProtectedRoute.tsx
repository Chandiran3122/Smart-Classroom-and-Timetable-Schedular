import React from 'react';
import { Navigate, Outlet } from 'react-router-dom';
import { useAppSelector } from '../../store';
import { UserRole } from '../../store/slices/authSlice';

export interface ProtectedRouteProps {
  allowedRoles?: UserRole[];
}

export const ProtectedRoute: React.FC<ProtectedRouteProps> = ({ allowedRoles }) => {
  const { isAuthenticated, activeRole } = useAppSelector((state) => state.auth);


  if (!isAuthenticated) {
    return <Navigate to="/login" replace />;
  }

  if (allowedRoles && allowedRoles.length > 0) {
    const hasPermission = allowedRoles.includes(activeRole);

    if (!hasPermission) {
      return (
        <div className="min-h-screen bg-slate-950 flex items-center justify-center p-6 text-center">
          <div className="max-w-md p-8 border border-slate-800 rounded-3xl bg-slate-900/60 shadow-2xl space-y-4">
            <h2 className="text-xl font-bold text-rose-400">Access Restricted</h2>
            <p className="text-xs text-slate-400">
              Your active role <span className="font-mono text-indigo-400">({activeRole})</span> does not have sufficient permission to view this enterprise module.
            </p>
            <Navigate to="/" replace />
          </div>
        </div>
      );
    }
  }

  return <Outlet />;
};
