import React from 'react';
import { GraduationCap, Sun, Moon } from 'lucide-react';
import { useAppDispatch, useAppSelector } from '../store';
import { toggleThemeMode } from '../store/slices/themeSlice';

export const AuthLayout: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const dispatch = useAppDispatch();
  const { mode } = useAppSelector((state) => state.theme);
  const isDark = mode === 'dark';

  React.useEffect(() => {
    if (isDark) {
      document.documentElement.classList.add('dark');
    } else {
      document.documentElement.classList.remove('dark');
    }
  }, [isDark]);

  return (
    <div
      className={
        isDark
          ? 'min-h-screen bg-slate-950 text-slate-100 flex flex-col justify-between p-4 sm:p-6 lg:p-8 font-sans selection:bg-indigo-600 selection:text-white transition-colors duration-300 w-full overflow-x-hidden'
          : 'min-h-screen bg-gradient-to-br from-[#f0f2fe] via-[#f7f8ff] to-[#eaeefe] text-slate-900 flex flex-col justify-between p-4 sm:p-6 lg:p-8 font-sans selection:bg-indigo-600 selection:text-white transition-colors duration-300 w-full overflow-x-hidden'
      }
    >
      {/* Top Header Logo Bar with Dark / Light Theme Toggle */}
      <header className="max-w-7xl w-full mx-auto flex items-center justify-between py-2 px-2 shrink-0">
        <div className="flex items-center space-x-3">
          <div className="p-2.5 bg-[#4f38d6] rounded-2xl shadow-md shadow-indigo-600/30 flex items-center justify-center">
            <GraduationCap className="w-6 h-6 text-white" />
          </div>
          <div>
            <h1 className={`font-bold text-base leading-tight ${isDark ? 'text-white' : 'text-slate-900'}`}>Smart Scheduler</h1>
            <p className={`text-[11px] font-medium ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>Smart Classroom & Timetable Scheduler</p>
          </div>
        </div>

        {/* Dark / Light Mode Switcher */}
        <button
          onClick={() => dispatch(toggleThemeMode())}
          className={`p-2.5 rounded-2xl border transition-all flex items-center gap-2 text-xs font-bold ${
            isDark
              ? 'bg-slate-900 border-slate-800 text-amber-400 hover:bg-slate-800 shadow-md'
              : 'bg-white border-indigo-100 text-indigo-600 hover:bg-indigo-50 shadow-sm'
          }`}
          title={isDark ? 'Switch to Light Mode' : 'Switch to Dark Mode'}
        >
          {isDark ? (
            <>
              <Sun className="w-4 h-4 text-amber-400" />
              <span className="hidden sm:inline text-slate-200">Light Mode</span>
            </>
          ) : (
            <>
              <Moon className="w-4 h-4 text-indigo-600" />
              <span className="hidden sm:inline text-slate-700">Dark Mode</span>
            </>
          )}
        </button>
      </header>

      {/* Main Content Workspace */}
      <main className="max-w-7xl w-full mx-auto my-auto py-6 px-2 flex flex-col items-center justify-center shrink-0">
        {children}
      </main>

      {/* Bottom Page Footer */}
      <footer className={`max-w-7xl w-full mx-auto flex flex-col sm:flex-row items-center justify-between py-4 text-xs border-t mt-4 gap-2 shrink-0 ${
        isDark ? 'text-slate-400 border-slate-800/80' : 'text-slate-500 border-slate-200/60'
      }`}>
        <p>© 2024 Smart Scheduler. All rights reserved.</p>
        <p className="flex items-center gap-1">
          Need help? <a href="#support" className="text-indigo-500 font-semibold hover:underline">Contact Support</a>
        </p>
      </footer>
    </div>
  );
};
