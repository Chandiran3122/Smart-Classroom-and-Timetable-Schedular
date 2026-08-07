import React, { useState } from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import { useAppDispatch, useAppSelector } from '../store';
import { logout, setActiveRole, UserRole } from '../store/slices/authSlice';
import { toggleThemeMode, toggleSidebar, toggleNotificationCenter, toggleAiDrawer } from '../store/slices/themeSlice';
import {
  Cpu,
  LayoutDashboard,
  Building2,
  BookOpen,
  Calendar,
  Users,
  Grid,
  BarChart3,
  FileText,
  Bell,
  Bot,
  Sun,
  Moon,
  LogOut,
  ChevronLeft,
  ChevronRight,
  Clock,
  Layers,
  GraduationCap,
  Settings,
  User,
  CheckCircle2,
} from 'lucide-react';


import { NotificationCenterDrawer } from '../features/notification/NotificationCenterDrawer';
import { AICopilotDrawer } from '../features/ai/AICopilotDrawer';
import { UserProfileModal } from '../features/profile/UserProfileModal';
import { ToastContainer } from '../components/ui/ToastContainer';

interface NavItem {
  name: string;
  path: string;
  icon: React.ReactNode;
  roles: UserRole[];
}

export const DashboardLayout: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const location = useLocation();

  const { activeRole, roles, email, firstName, lastName } = useAppSelector((state) => state.auth);
  const { mode, isSidebarCollapsed } = useAppSelector((state) => state.theme);
  const { unreadCount } = useAppSelector((state) => state.notification);

  const [isProfileMenuOpen, setIsProfileMenuOpen] = useState(false);
  const [isProfileModalOpen, setIsProfileModalOpen] = useState(false);

  const isDark = mode === 'dark';

  // Synchronize document root dark class on mount and theme mode toggle
  React.useEffect(() => {
    if (isDark) {
      document.documentElement.classList.add('dark');
    } else {
      document.documentElement.classList.remove('dark');
    }
  }, [isDark]);

  const navItems: NavItem[] = [
    { name: 'Admin Dashboard', path: '/admin/dashboard', icon: <LayoutDashboard className="w-4 h-4" />, roles: ['ADMIN'] },
    { name: 'Faculty Portal', path: '/faculty/dashboard', icon: <Clock className="w-4 h-4" />, roles: ['FACULTY', 'DEPT_HEAD'] },
    { name: 'Student Portal', path: '/student/dashboard', icon: <GraduationCap className="w-4 h-4" />, roles: ['STUDENT'] },
    { name: 'HOD Console', path: '/department/dashboard', icon: <Building2 className="w-4 h-4" />, roles: ['DEPT_HEAD'] },

    { name: 'My Profile & Account', path: '/profile', icon: <User className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY', 'STUDENT'] },
    { name: 'Attendance & Roster', path: '/admin/attendance', icon: <CheckCircle2 className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY'] },
    { name: 'Faculty Members', path: '/admin/faculty', icon: <Users className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY'] },
    { name: 'Student Members', path: '/admin/students', icon: <GraduationCap className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY'] },
    { name: 'Timetable Planner', path: '/timetable/planner', icon: <Calendar className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY', 'STUDENT'] },
    { name: 'Departments', path: '/admin/departments', icon: <Building2 className="w-4 h-4" />, roles: ['ADMIN'] },


    { name: 'Programs & Courses', path: '/admin/programs', icon: <Layers className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD'] },
    { name: 'Subjects & Curriculum', path: '/admin/subjects', icon: <BookOpen className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD'] },
    { name: 'Rooms & Labs', path: '/admin/rooms', icon: <Grid className="w-4 h-4" />, roles: ['ADMIN'] },

    { name: 'Faculty Workload', path: '/faculty/workload', icon: <Users className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY'] },
    { name: 'Substitutions & Leave', path: '/faculty/substitutions', icon: <Clock className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY'] },
    { name: 'Elective Bidding & Allocation', path: '/student/electives', icon: <GraduationCap className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD', 'FACULTY', 'STUDENT'] },

    { name: 'Analytics & KPIs', path: '/analytics', icon: <BarChart3 className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD'] },
    { name: 'Reports & Exports', path: '/reports', icon: <FileText className="w-4 h-4" />, roles: ['ADMIN', 'DEPT_HEAD'] },
    { name: 'AI Constraint Rules', path: '/admin/settings', icon: <Settings className="w-4 h-4" />, roles: ['ADMIN'] },
  ];

  const filteredNavItems = navItems.filter((item) => item.roles.includes(activeRole));


  const handleRoleChange = (role: UserRole) => {
    dispatch(setActiveRole(role));
    setIsProfileMenuOpen(false);
    if (role === 'STUDENT') navigate('/student/dashboard');
    else if (role === 'FACULTY') navigate('/faculty/dashboard');
    else if (role === 'DEPT_HEAD') navigate('/department/dashboard');
    else navigate('/admin/dashboard');
  };

  const handleLogout = () => {
    dispatch(logout());
    navigate('/login');
  };

  return (
    <div className={isDark ? 'min-h-screen bg-slate-950 text-slate-100 flex flex-col font-sans' : 'min-h-screen bg-slate-100 text-slate-900 flex flex-col font-sans transition-colors duration-300'}>
      {/* Top Navbar */}
      <header className={isDark ? 'border-b border-slate-800 bg-slate-900/90 backdrop-blur sticky top-0 z-40' : 'border-b border-slate-200 bg-white/95 backdrop-blur sticky top-0 z-40 shadow-sm transition-colors duration-300'}>
        <div className="max-w-7xl mx-auto px-4 sm:px-6 py-3 flex items-center justify-between">
          <div className="flex items-center space-x-3">
            <button
              onClick={() => dispatch(toggleSidebar())}
              className={isDark ? 'p-1.5 text-slate-400 hover:text-white rounded-lg hover:bg-slate-800 transition-colors' : 'p-1.5 text-slate-600 hover:text-slate-900 rounded-lg hover:bg-slate-200 transition-colors'}
              aria-label="Toggle sidebar"
            >
              {isSidebarCollapsed ? <ChevronRight className="w-5 h-5" /> : <ChevronLeft className="w-5 h-5" />}
            </button>

            <Link to="/" className="flex items-center space-x-2.5">
              <div className="p-2 bg-indigo-600 rounded-xl shadow-lg shadow-indigo-600/30">
                <Cpu className="w-5 h-5 text-white" />
              </div>
              <div className="hidden sm:block">
                <h1 className={isDark ? 'font-bold text-sm text-white leading-tight' : 'font-bold text-sm text-slate-900 leading-tight'}>Smart Classroom Scheduler</h1>
                <p className="text-[10px] text-indigo-500 font-mono font-semibold">Phase 25 Production Architecture</p>
              </div>
            </Link>
          </div>

          {/* Center User Role Badge / Switcher */}
          <div className={isDark ? 'hidden md:flex items-center bg-slate-950 p-1 rounded-xl border border-slate-800' : 'hidden md:flex items-center bg-slate-200/80 p-1 rounded-xl border border-slate-300'}>
            {(roles && roles.length > 0 ? roles : [activeRole]).map((r) => (
              <button
                key={r}
                onClick={() => handleRoleChange(r)}
                className={`px-3 py-1 rounded-lg text-xs font-semibold transition-all ${
                  activeRole === r
                    ? 'bg-indigo-600 text-white shadow-md'
                    : isDark
                    ? 'text-slate-400 hover:text-slate-200'
                    : 'text-slate-700 hover:text-slate-900'
                }`}
              >
                {r.replace('_', ' ')}
              </button>
            ))}
          </div>

          {/* Right Header Actions */}
          <div className="flex items-center space-x-3">
            {/* AI Assistant Trigger */}
            <button
              onClick={() => dispatch(toggleAiDrawer())}
              className="px-3 py-1.5 bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-500 hover:to-purple-500 text-white rounded-xl text-xs font-semibold flex items-center gap-1.5 shadow-lg shadow-indigo-600/20 transition-all"
            >
              <Bot className="w-4 h-4 text-white" />
              <span className="hidden sm:inline">AI Copilot</span>
            </button>

            {/* Notification Bell */}
            <button
              onClick={() => dispatch(toggleNotificationCenter())}
              className={isDark ? 'relative p-2 text-slate-400 hover:text-white rounded-xl hover:bg-slate-800 transition-colors' : 'relative p-2 text-slate-600 hover:text-slate-900 rounded-xl hover:bg-slate-200 transition-colors'}
              aria-label="Notification center"
            >
              <Bell className="w-5 h-5" />
              {unreadCount > 0 && (
                <span className="absolute top-1 right-1 w-4 h-4 bg-rose-500 text-white text-[10px] font-bold rounded-full flex items-center justify-center animate-pulse">
                  {unreadCount}
                </span>
              )}
            </button>

            {/* Dark/Light Mode Switcher */}
            <button
              onClick={() => dispatch(toggleThemeMode())}
              className={isDark ? 'p-2 text-slate-400 hover:text-white rounded-xl hover:bg-slate-800 transition-colors' : 'p-2 text-slate-600 hover:text-slate-900 rounded-xl hover:bg-slate-200 transition-colors'}
              aria-label="Toggle theme mode (Dark / Light)"
              title={isDark ? 'Switch to Light Mode' : 'Switch to Dark Mode'}
            >
              {isDark ? (
                <Sun className="w-5 h-5 text-amber-400 hover:rotate-45 transition-transform" />
              ) : (
                <Moon className="w-5 h-5 text-indigo-600 hover:-rotate-12 transition-transform" />
              )}
            </button>

            {/* Profile Avatar & Menu */}
            <div className="relative">
              <button
                onClick={() => setIsProfileMenuOpen(!isProfileMenuOpen)}
                className={isDark ? 'flex items-center gap-2 p-1.5 border border-slate-800 rounded-xl hover:bg-slate-800 transition-all' : 'flex items-center gap-2 p-1.5 border border-slate-300 rounded-xl hover:bg-slate-200 transition-all'}
                title="Click to view profile menu & details"
              >
                <div className="w-7 h-7 rounded-lg bg-gradient-to-br from-indigo-600 to-purple-600 flex items-center justify-center font-bold text-xs text-white shadow-md shadow-indigo-600/30">
                  {firstName?.[0] || 'A'}
                </div>
                <div className="hidden sm:flex flex-col text-left">
                  <span className={isDark ? 'text-xs font-semibold text-slate-200 leading-tight' : 'text-xs font-semibold text-slate-800 leading-tight'}>{firstName || 'User'}</span>
                  <span className="text-[9px] text-indigo-500 font-mono leading-none">{activeRole}</span>
                </div>
              </button>

              {isProfileMenuOpen && (
                <div className={isDark ? 'absolute right-0 mt-2 w-64 bg-slate-900 border border-slate-800 rounded-2xl shadow-2xl p-2 z-50 space-y-1' : 'absolute right-0 mt-2 w-64 bg-white border border-slate-200 rounded-2xl shadow-2xl p-2 z-50 space-y-1'}>
                  <div className={isDark ? 'px-3 py-2.5 border-b border-slate-800 mb-1 bg-slate-950/60 rounded-xl' : 'px-3 py-2.5 border-b border-slate-200 mb-1 bg-slate-50 rounded-xl'}>
                    <p className={isDark ? 'text-xs font-bold text-white flex items-center gap-1.5' : 'text-xs font-bold text-slate-900 flex items-center gap-1.5'}>
                      <span>{firstName} {lastName}</span>
                    </p>
                    <p className={isDark ? 'text-[11px] text-slate-400 truncate' : 'text-[11px] text-slate-500 truncate'}>{email}</p>
                    <span className="inline-block mt-1 px-2 py-0.5 bg-indigo-500/15 text-indigo-500 text-[10px] font-mono rounded border border-indigo-500/20">
                      Role: {activeRole}
                    </span>
                  </div>

                  {/* Profile Quick Action Buttons */}
                  <button
                    onClick={() => {
                      setIsProfileMenuOpen(false);
                      setIsProfileModalOpen(true);
                    }}
                    className={isDark ? 'w-full flex items-center gap-2 px-3 py-2 text-xs font-medium text-slate-200 hover:bg-indigo-600/20 hover:text-indigo-300 rounded-xl transition-colors text-left' : 'w-full flex items-center gap-2 px-3 py-2 text-xs font-medium text-slate-700 hover:bg-indigo-50 hover:text-indigo-600 rounded-xl transition-colors text-left'}
                  >
                    <User className="w-4 h-4 text-indigo-500" />
                    <span>Quick Profile Details</span>
                  </button>

                  <button
                    onClick={() => {
                      setIsProfileMenuOpen(false);
                      navigate('/profile');
                    }}
                    className={isDark ? 'w-full flex items-center gap-2 px-3 py-2 text-xs font-medium text-slate-200 hover:bg-indigo-600/20 hover:text-indigo-300 rounded-xl transition-colors text-left' : 'w-full flex items-center gap-2 px-3 py-2 text-xs font-medium text-slate-700 hover:bg-indigo-50 hover:text-indigo-600 rounded-xl transition-colors text-left'}
                  >
                    <Settings className="w-4 h-4 text-purple-500" />
                    <span>Full Profile Page & Settings</span>
                  </button>

                  <div className={isDark ? 'border-t border-slate-800 pt-1' : 'border-t border-slate-200 pt-1'}>
                    <button
                      onClick={handleLogout}
                      className="w-full flex items-center gap-2 px-3 py-2 text-xs font-medium text-rose-500 hover:bg-rose-500/10 rounded-xl transition-colors text-left"
                    >
                      <LogOut className="w-4 h-4" />
                      <span>Sign Out</span>
                    </button>
                  </div>
                </div>
              )}
            </div>
          </div>
        </div>
      </header>

      {/* Main Container */}
      <div className="flex-1 flex max-w-7xl w-full mx-auto px-4 sm:px-6 py-6 gap-6">
        {/* Sidebar */}
        <aside className={`${isSidebarCollapsed ? 'w-16' : 'w-64'} transition-all duration-300 shrink-0 hidden md:block`}>
          <div className={isDark ? 'bg-slate-900/60 border border-slate-800/80 rounded-2xl p-3 space-y-1 sticky top-20' : 'bg-white border border-slate-200/90 shadow-sm rounded-2xl p-3 space-y-1 sticky top-20 transition-colors duration-300'}>
            {filteredNavItems.map((item) => {
              const isActive = location.pathname === item.path;
              return (
                <Link
                  key={item.path}
                  to={item.path}
                  className={`flex items-center gap-3 px-3 py-2.5 rounded-xl text-xs font-medium transition-all ${
                    isActive
                      ? 'bg-indigo-600 text-white shadow-lg shadow-indigo-600/30 font-semibold'
                      : isDark
                      ? 'text-slate-400 hover:text-slate-100 hover:bg-slate-800/60'
                      : 'text-slate-600 hover:text-slate-900 hover:bg-slate-100'
                  }`}
                >
                  {item.icon}
                  {!isSidebarCollapsed && <span>{item.name}</span>}
                </Link>
              );
            })}
          </div>
        </aside>

        {/* Content Workspace */}
        <main className="flex-1 space-y-6 min-w-0">
          {children}
        </main>
      </div>

      {/* Slide-over Drawers, Profile Modal & Toasts */}
      <UserProfileModal isOpen={isProfileModalOpen} onClose={() => setIsProfileModalOpen(false)} />
      <NotificationCenterDrawer />
      <AICopilotDrawer />
      <ToastContainer />
    </div>
  );
};

