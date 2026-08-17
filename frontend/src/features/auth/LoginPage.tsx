import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAppDispatch, useAppSelector } from '../../store';
import { setCredentials, UserRole } from '../../store/slices/authSlice';
import { authService } from '../../services/authService';
import { AuthLayout } from '../../layouts/AuthLayout';
import { Alert } from '../../components/ui/Alert';
import {
  Lock,
  Mail,
  Shield,
  Eye,
  EyeOff,
  Building2,
  UserCheck,
  User,
  LogIn,
  UserPlus,
  CheckCircle,
  Sparkles,
  Clock,
  Layers,
  BarChart2,
  Calendar,
  Cpu,
  GraduationCap,
} from 'lucide-react';

export const LoginPage: React.FC<{ initialMode?: 'signin' | 'signup' }> = ({ initialMode = 'signin' }) => {
  const navigate = useNavigate();
  const dispatch = useAppDispatch();

  const { mode } = useAppSelector((state) => state.theme);
  const isDark = mode === 'dark';

  // Mode: 'signin' or 'signup'
  const [authMode, setAuthMode] = useState<'signin' | 'signup'>(initialMode);

  // Sign In Form State
  const [email, setEmail] = useState('admin@smartclassroom.dev');
  const [password, setPassword] = useState('admin123');

  // Sign Up Form State
  const [regFullName, setRegFullName] = useState('');
  const [regEmail, setRegEmail] = useState('');
  const [regRole, setRegRole] = useState<UserRole | ''>('');
  const [regDepartment, setRegDepartment] = useState('');
  const [regYear, setRegYear] = useState('');
  const [regSection, setRegSection] = useState('');
  const [regPassword, setRegPassword] = useState('');
  const [regConfirmPassword, setRegConfirmPassword] = useState('');
  const [agreedTerms, setAgreedTerms] = useState(false);

  const getSectionsForReg = (dept: string, year: string) => {
    const map: Record<string, Record<string, { label: string; value: string }[]>> = {
      'Computer Science Engineering': {
        '1ST_YEAR': [{ label: 'CS-2A (1st Year)', value: 'CS-2A' }, { label: 'CS-2B (1st Year)', value: 'CS-2B' }],
        '2ND_YEAR': [{ label: 'CS-4A (2nd Year)', value: 'CS-4A' }, { label: 'CS-4B (2nd Year)', value: 'CS-4B' }],
        '3RD_YEAR': [{ label: 'CS-6A (3rd Year)', value: 'CS-6A' }, { label: 'CS-6B (3rd Year)', value: 'CS-6B' }],
        '4TH_YEAR': [{ label: 'CS-8A (4th Year)', value: 'CS-8A' }, { label: 'CS-8B (4th Year)', value: 'CS-8B' }],
      },
      'Information Technology': {
        '1ST_YEAR': [{ label: 'IT-2A (1st Year)', value: 'IT-2A' }],
        '2ND_YEAR': [{ label: 'IT-4A (2nd Year)', value: 'IT-4A' }, { label: 'IT-4B (2nd Year)', value: 'IT-4B' }],
        '3RD_YEAR': [{ label: 'IT-6A (3rd Year)', value: 'IT-6A' }, { label: 'IT-6B (3rd Year)', value: 'IT-6B' }],
        '4TH_YEAR': [{ label: 'IT-8A (4th Year)', value: 'IT-8A' }],
      },
      'Electronics & Communication': {
        '1ST_YEAR': [{ label: 'EC-2A (1st Year)', value: 'EC-2A' }],
        '2ND_YEAR': [{ label: 'EC-4A (2nd Year)', value: 'EC-4A' }],
        '3RD_YEAR': [{ label: 'EC-6A (3rd Year)', value: 'EC-6A' }, { label: 'EC-6B (3rd Year)', value: 'EC-6B' }],
        '4TH_YEAR': [{ label: 'EC-8A (4th Year)', value: 'EC-8A' }],
      },
      'Mechanical Engineering': {
        '1ST_YEAR': [{ label: 'ME-2A (1st Year)', value: 'ME-2A' }],
        '2ND_YEAR': [{ label: 'ME-4A (2nd Year)', value: 'ME-4A' }],
        '3RD_YEAR': [{ label: 'ME-6A (3rd Year)', value: 'ME-6A' }],
        '4TH_YEAR': [{ label: 'ME-8A (4th Year)', value: 'ME-8A' }],
      },
    };
    return map[dept]?.[year] || [{ label: 'Section A', value: 'SEC-A' }];
  };

  const [showPassword, setShowPassword] = useState(false);
  const [showConfirmPassword, setShowConfirmPassword] = useState(false);
  const [rememberMe, setRememberMe] = useState(true);
  const [isLoading, setIsLoading] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();
    setIsLoading(true);
    setErrorMsg('');

    try {
      const response = await authService.login({ email, passwordHash: password, rememberMe });
      dispatch(setCredentials(response));

      const primaryRole = response.roles[0];
      if (primaryRole === 'STUDENT') navigate('/student/dashboard');
      else if (primaryRole === 'FACULTY') navigate('/faculty/dashboard');
      else if (primaryRole === 'DEPT_HEAD') navigate('/department/dashboard');
      else navigate('/admin/dashboard');
    } catch (err: any) {
      setErrorMsg(err?.message || 'Invalid email or password. Please verify credentials.');
    } finally {
      setIsLoading(false);
    }
  };

  const handleSignUp = async (e: React.FormEvent) => {
    e.preventDefault();
    setIsLoading(true);
    setErrorMsg('');

    if (regPassword !== regConfirmPassword) {
      setErrorMsg('Passwords do not match. Please try again.');
      setIsLoading(false);
      return;
    }

    if (!agreedTerms) {
      setErrorMsg('Please agree to the Terms of Service and Privacy Policy.');
      setIsLoading(false);
      return;
    }

    try {
      const nameParts = regFullName.trim().split(' ');
      const firstName = nameParts[0] || 'User';
      const lastName = nameParts.slice(1).join(' ') || '';
      const chosenRole = regRole || 'FACULTY';

      const newUserResponse = {
        token: `jwt-user-${Date.now()}`,
        tokenType: 'Bearer',
        userId: `usr-${Date.now()}`,
        tenantId: 'tenant-main-01',
        email: regEmail,
        firstName,
        lastName,
        department: regDepartment || 'Computer Science Engineering',
        roles: [chosenRole],
      };

      dispatch(setCredentials(newUserResponse));

      if (chosenRole === 'STUDENT') navigate('/student/dashboard');
      else if (chosenRole === 'FACULTY') navigate('/faculty/dashboard');
      else if (chosenRole === 'DEPT_HEAD') navigate('/department/dashboard');
      else navigate('/admin/dashboard');
    } catch (err: any) {
      setErrorMsg('Account registration failed. Please check your information.');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <AuthLayout>
      <div className="w-full max-w-6xl mx-auto grid grid-cols-1 lg:grid-cols-12 gap-8 lg:gap-12 items-center min-w-0">
        
        {/* LEFT HERO PANEL */}
        <div className="w-full lg:col-span-6 space-y-6 min-w-0">
          {authMode === 'signin' ? (
            /* LOGIN LEFT HERO SCREEN */
            <div className="space-y-6 w-full">
              <div className="space-y-3 w-full">
                <h1 className={`text-3xl lg:text-4xl font-extrabold tracking-tight leading-tight ${isDark ? 'text-indigo-400' : 'text-[#4f38d6]'}`}>
                  AI-Powered <br />
                  Smart Classroom & <br />
                  Timetable Scheduler
                </h1>
                <p className={`text-sm font-medium leading-relaxed ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>
                  Intelligent scheduling. <br />
                  Optimized resources. <br />
                  Smarter education.
                </p>
              </div>

              {/* Graphic Illustration: Laptop & Desk Setup */}
              <div className="relative py-2 flex items-center justify-center w-full">
                <div className={`w-full max-w-md rounded-3xl p-6 border shadow-inner relative overflow-hidden flex flex-col items-center ${
                  isDark
                    ? 'bg-slate-900/80 border-slate-800'
                    : 'bg-gradient-to-tr from-indigo-100/70 via-purple-50/50 to-indigo-50/80 border-indigo-100/80'
                }`}>
                  
                  {/* Floating schedule icons */}
                  <div className={`absolute top-4 left-6 p-2 rounded-2xl shadow-md border ${isDark ? 'bg-slate-950 text-indigo-400 border-slate-800' : 'bg-white text-indigo-600 border-slate-100'}`}>
                    <Calendar className="w-4 h-4" />
                  </div>
                  <div className={`absolute top-4 right-6 p-2 rounded-2xl shadow-md border ${isDark ? 'bg-slate-950 text-emerald-400 border-slate-800' : 'bg-white text-emerald-500 border-slate-100'}`}>
                    <Clock className="w-4 h-4" />
                  </div>

                  {/* Laptop Frame */}
                  <div className="w-72 bg-slate-900 rounded-2xl p-2.5 shadow-2xl border border-slate-700 relative">
                    <div className="bg-slate-950 rounded-xl p-2.5 space-y-2 border border-slate-800">
                      <div className="flex items-center justify-between border-b border-slate-800 pb-1.5">
                        <div className="flex gap-1.5">
                          <span className="w-2 h-2 rounded-full bg-rose-500" />
                          <span className="w-2 h-2 rounded-full bg-amber-500" />
                          <span className="w-2 h-2 rounded-full bg-emerald-500" />
                        </div>
                        <span className="text-[9px] text-indigo-400 font-mono font-bold">Smart Timetable</span>
                      </div>
                      <div className="grid grid-cols-4 gap-1.5 pt-1">
                        <div className="h-5 bg-[#4f38d6] rounded text-[8px] text-white flex items-center justify-center font-bold">DBMS</div>
                        <div className="h-5 bg-purple-600 rounded text-[8px] text-white flex items-center justify-center font-bold">DSA</div>
                        <div className="h-5 bg-emerald-600 rounded text-[8px] text-white flex items-center justify-center font-bold">OS</div>
                        <div className="h-5 bg-amber-600 rounded text-[8px] text-white flex items-center justify-center font-bold">CN</div>
                        <div className="h-5 bg-rose-600 rounded text-[8px] text-white flex items-center justify-center font-bold">WT</div>
                        <div className="h-5 bg-[#4f38d6] rounded text-[8px] text-white flex items-center justify-center font-bold">AI</div>
                        <div className="h-5 bg-cyan-600 rounded text-[8px] text-white flex items-center justify-center font-bold">LAB</div>
                        <div className="h-5 bg-teal-600 rounded text-[8px] text-white flex items-center justify-center font-bold">MATH</div>
                      </div>
                    </div>
                  </div>

                  {/* Laptop base */}
                  <div className="w-80 h-3.5 bg-slate-300 dark:bg-slate-700 rounded-b-2xl shadow-md border-t border-slate-400 dark:border-slate-600 -mt-0.5" />

                  {/* Desk Accessories */}
                  <div className="absolute left-6 bottom-4 flex flex-col items-center">
                    <div className="w-6 h-9 bg-[#4f38d6] rounded-sm shadow-sm" />
                    <div className="w-7 h-2.5 bg-purple-600 rounded-sm shadow-sm -mt-0.5" />
                  </div>
                  <div className="absolute right-8 bottom-4 w-6 h-8 bg-indigo-500 rounded-lg shadow-sm border border-indigo-300 flex items-center justify-center text-xs text-white">
                    ☕
                  </div>
                </div>
              </div>

              {/* 4 Feature Badges */}
              <div className="grid grid-cols-2 sm:grid-cols-4 gap-3 pt-1 w-full">
                {[
                  { title: 'AI Timetable Generation', icon: <Sparkles className="w-4 h-4" /> },
                  { title: 'Resource Optimization', icon: <Shield className="w-4 h-4" /> },
                  { title: 'Real-time Updates', icon: <Clock className="w-4 h-4" /> },
                  { title: 'User-friendly Dashboard', icon: <Layers className="w-4 h-4" /> },
                ].map((b, i) => (
                  <div
                    key={i}
                    className={`p-3 rounded-2xl border flex flex-col items-center text-center space-y-1.5 ${
                      isDark ? 'bg-slate-900 border-slate-800 text-slate-200' : 'bg-white border-indigo-100 text-slate-800 shadow-sm'
                    }`}
                  >
                    <div className={`p-2 rounded-xl ${isDark ? 'bg-indigo-950 text-indigo-400' : 'bg-indigo-50 text-[#4f38d6]'}`}>
                      {b.icon}
                    </div>
                    <span className="text-[11px] font-bold leading-tight">{b.title}</span>
                  </div>
                ))}
              </div>
            </div>
          ) : (
            /* SIGN UP LEFT HERO SCREEN */
            <div className="space-y-6 w-full">
              <div className="space-y-3 w-full">
                <h1 className={`text-3xl lg:text-4xl font-extrabold tracking-tight leading-tight ${isDark ? 'text-white' : 'text-slate-900'}`}>
                  Join <span className={isDark ? 'text-indigo-400' : 'text-[#4f38d6]'}>Smart Scheduler</span>
                </h1>
                <p className={`text-sm font-medium leading-relaxed ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>
                  Create your account and experience smarter scheduling for a better learning environment.
                </p>
              </div>

              {/* Graphic Illustration */}
              <div className="relative py-2 flex items-center justify-center w-full">
                <div className={`w-full max-w-md rounded-3xl p-8 border shadow-inner relative flex flex-col items-center justify-center ${
                  isDark
                    ? 'bg-slate-900/80 border-slate-800'
                    : 'bg-gradient-to-tr from-indigo-100/70 via-purple-50/50 to-indigo-50/80 border-indigo-100/80'
                }`}>
                  <div className="w-36 h-36 rounded-full bg-[#4f38d6]/10 border border-[#4f38d6]/20 flex items-center justify-center relative">
                    <User className={`w-20 h-20 ${isDark ? 'text-indigo-400' : 'text-[#4f38d6]'}`} />
                  </div>

                  {/* Floating Badges */}
                  <div className={`absolute top-4 left-6 p-2.5 rounded-2xl shadow-md border ${isDark ? 'bg-slate-950 text-indigo-400 border-slate-800' : 'bg-white text-[#4f38d6] border-slate-100'}`}>
                    <Calendar className="w-5 h-5" />
                  </div>
                  <div className={`absolute top-4 right-6 p-2.5 rounded-2xl shadow-md border ${isDark ? 'bg-slate-950 text-emerald-400 border-slate-800' : 'bg-white text-emerald-500 border-slate-100'}`}>
                    <Clock className="w-5 h-5" />
                  </div>
                  <div className={`absolute bottom-4 left-8 p-2.5 rounded-2xl shadow-md border flex items-center gap-1 ${isDark ? 'bg-slate-950 text-purple-400 border-slate-800' : 'bg-white text-purple-600 border-slate-100'}`}>
                    <Cpu className="w-4 h-4" />
                    <span className="text-[10px] font-extrabold">AI</span>
                  </div>
                  <div className={`absolute bottom-4 right-8 p-2.5 rounded-2xl shadow-md border ${isDark ? 'bg-slate-950 text-amber-400 border-slate-800' : 'bg-white text-amber-500 border-slate-100'}`}>
                    <BarChart2 className="w-5 h-5" />
                  </div>
                </div>
              </div>

              {/* Why join Smart Scheduler Card */}
              <div className={`p-5 rounded-2xl border space-y-3 w-full ${isDark ? 'bg-slate-900 border-slate-800' : 'bg-white border-indigo-100 shadow-sm'}`}>
                <h4 className={`text-xs font-extrabold flex items-center gap-2 ${isDark ? 'text-indigo-400' : 'text-[#4f38d6]'}`}>
                  <CheckCircle className="w-4 h-4 text-emerald-500" />
                  Why join Smart Scheduler?
                </h4>
                <ul className={`text-xs space-y-2 font-medium ${isDark ? 'text-slate-300' : 'text-slate-600'}`}>
                  <li className="flex items-center gap-2">
                    <CheckCircle className="w-4 h-4 text-emerald-500 shrink-0" />
                    <span>AI-powered timetable generation</span>
                  </li>
                  <li className="flex items-center gap-2">
                    <CheckCircle className="w-4 h-4 text-emerald-500 shrink-0" />
                    <span>Optimized resource management</span>
                  </li>
                  <li className="flex items-center gap-2">
                    <CheckCircle className="w-4 h-4 text-emerald-500 shrink-0" />
                    <span>Real-time updates and notifications</span>
                  </li>
                  <li className="flex items-center gap-2">
                    <CheckCircle className="w-4 h-4 text-emerald-500 shrink-0" />
                    <span>User-friendly experience</span>
                  </li>
                </ul>
              </div>
            </div>
          )}
        </div>


        {/* RIGHT FORM CARD */}
        <div className={`w-full lg:col-span-6 rounded-3xl p-6 sm:p-8 lg:p-10 border space-y-6 min-w-0 ${
          isDark
            ? 'bg-slate-900 border-slate-800 shadow-2xl shadow-slate-950'
            : 'bg-white border-slate-100 shadow-xl shadow-indigo-100/70'
        }`}>
          {errorMsg && <Alert type="error">{errorMsg}</Alert>}

          {authMode === 'signin' ? (
            /* LOGIN FORM */
            <form onSubmit={handleLogin} className="space-y-4 w-full">
              <div className="w-full">
                <h2 className={`text-2xl font-bold tracking-tight ${isDark ? 'text-white' : 'text-slate-900'}`}>Welcome Back!</h2>
                <p className={`text-xs mt-1 font-medium ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>Login to your account</p>
              </div>

              {/* Email Input */}
              <div className="space-y-1.5 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>Email</label>
                <div className="relative w-full">
                  <Mail className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <input
                    type="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    placeholder="Enter your email"
                    className={`w-full block pl-10 pr-4 py-2.5 border rounded-xl text-xs focus:outline-none focus:ring-2 focus:ring-indigo-500/40 font-medium ${
                      isDark
                        ? 'bg-slate-950 border-slate-800 text-white placeholder-slate-500'
                        : 'bg-slate-50/50 border-slate-200 text-slate-900 placeholder-slate-400'
                    }`}
                    required
                  />
                </div>
              </div>

              {/* Password Input */}
              <div className="space-y-1.5 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>Password</label>
                <div className="relative w-full">
                  <Lock className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <input
                    type={showPassword ? 'text' : 'password'}
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    placeholder="Enter your password"
                    className={`w-full block pl-10 pr-10 py-2.5 border rounded-xl text-xs focus:outline-none focus:ring-2 focus:ring-indigo-500/40 font-medium ${
                      isDark
                        ? 'bg-slate-950 border-slate-800 text-white placeholder-slate-500'
                        : 'bg-slate-50/50 border-slate-200 text-slate-900 placeholder-slate-400'
                    }`}
                    required
                  />
                  <button
                    type="button"
                    onClick={() => setShowPassword(!showPassword)}
                    className="absolute right-3.5 top-1/2 -translate-y-1/2 text-slate-400 hover:text-slate-600"
                  >
                    {showPassword ? <EyeOff className="w-4 h-4" /> : <Eye className="w-4 h-4" />}
                  </button>
                </div>
              </div>

              {/* Remember me & Forgot Password */}
              <div className="flex flex-wrap items-center justify-between gap-2 text-xs pt-1 w-full">
                <label className={`flex items-center gap-2 cursor-pointer font-medium ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>
                  <input
                    type="checkbox"
                    checked={rememberMe}
                    onChange={(e) => setRememberMe(e.target.checked)}
                    className="rounded border-slate-300 bg-slate-50 text-[#4f38d6] focus:ring-indigo-500 w-4 h-4"
                  />
                  <span className="whitespace-nowrap">Remember me</span>
                </label>
                <a href="#forgot" className="text-indigo-500 font-bold hover:underline whitespace-nowrap">
                  Forgot Password?
                </a>
              </div>

              {/* Login Button */}
              <button
                type="submit"
                disabled={isLoading}
                className="w-full py-3 bg-[#4f38d6] hover:bg-[#432ec0] text-white font-bold rounded-xl shadow-lg shadow-indigo-500/25 transition-all flex items-center justify-center gap-2 text-xs"
              >
                <LogIn className="w-4 h-4" />
                <span>Login</span>
              </button>

              {/* Divider */}
              <div className="relative my-4 w-full">
                <div className="absolute inset-0 flex items-center">
                  <div className={`w-full border-t ${isDark ? 'border-slate-800' : 'border-slate-200'}`} />
                </div>
                <div className="relative flex justify-center text-[11px]">
                  <span className={`px-3 font-medium ${isDark ? 'bg-slate-900 text-slate-500' : 'bg-white text-slate-400'}`}>or continue with</span>
                </div>
              </div>

              {/* Social Login Buttons */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-3 w-full">
                <button
                  type="button"
                  onClick={() => setEmail('student@smartclassroom.dev')}
                  className={`w-full flex items-center justify-center gap-2 py-2.5 px-4 border rounded-xl text-xs font-semibold transition-colors shadow-sm ${
                    isDark ? 'bg-slate-950 border-slate-800 text-slate-200 hover:bg-slate-800' : 'bg-white border-slate-200 text-slate-700 hover:bg-slate-50'
                  }`}
                >
                  <svg className="w-4 h-4 shrink-0" viewBox="0 0 24 24">
                    <path fill="#4285F4" d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z" />
                    <path fill="#34A853" d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z" />
                    <path fill="#FBBC05" d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.06H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.94l2.85-2.22.81-.63z" />
                    <path fill="#EA4335" d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.06l3.66 2.84c.87-2.6 3.3-4.52 6.16-4.52z" />
                  </svg>
                  <span>Google</span>
                </button>

                <button
                  type="button"
                  onClick={() => setEmail('faculty@smartclassroom.dev')}
                  className={`w-full flex items-center justify-center gap-2 py-2.5 px-4 border rounded-xl text-xs font-semibold transition-colors shadow-sm ${
                    isDark ? 'bg-slate-950 border-slate-800 text-slate-200 hover:bg-slate-800' : 'bg-white border-slate-200 text-slate-700 hover:bg-slate-50'
                  }`}
                >
                  <svg className="w-4 h-4 shrink-0" viewBox="0 0 23 23">
                    <path fill="#f35325" d="M1 1h10v10H1z" />
                    <path fill="#81bc06" d="M12 1h10v10H1z" />
                    <path fill="#05a6f0" d="M1 12h10v10H1z" />
                    <path fill="#ffba08" d="M12 12h10v10H1z" />
                  </svg>
                  <span>Microsoft</span>
                </button>
              </div>

              {/* Account Toggle Link */}
              <div className={`text-center pt-2 text-xs font-medium w-full ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>
                Don't have an account?{' '}
                <button
                  type="button"
                  onClick={() => {
                    setAuthMode('signup');
                    navigate('/signup', { replace: true });
                  }}
                  className="text-indigo-500 font-bold hover:underline"
                >
                  Sign up
                </button>
              </div>

              {/* Secure Login Banner */}
              <div className={`p-3 border rounded-2xl flex items-center gap-3 w-full ${
                isDark ? 'bg-slate-950/80 border-slate-800' : 'bg-indigo-50/40 border-indigo-100'
              }`}>
                <div className={`p-2 rounded-xl shrink-0 ${isDark ? 'bg-indigo-950 text-indigo-400' : 'bg-indigo-100 text-[#4f38d6]'}`}>
                  <Shield className="w-4 h-4" />
                </div>
                <div>
                  <h4 className={`text-xs font-bold ${isDark ? 'text-white' : 'text-slate-900'}`}>Secure Login</h4>
                  <p className={`text-[10px] font-medium ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>Your data is protected with enterprise-grade security</p>
                </div>
              </div>
            </form>
          ) : (
            /* CREATE ACCOUNT FORM */
            <form onSubmit={handleSignUp} className="space-y-3.5 w-full">
              <div className="w-full">
                <h2 className={`text-2xl font-bold tracking-tight ${isDark ? 'text-white' : 'text-slate-900'}`}>Create Account</h2>
                <p className={`text-xs mt-1 font-medium ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>Fill in the details to get started</p>
              </div>

              {/* Full Name */}
              <div className="space-y-1 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>Full Name</label>
                <div className="relative w-full">
                  <User className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <input
                    type="text"
                    value={regFullName}
                    onChange={(e) => setRegFullName(e.target.value)}
                    placeholder="Enter your full name"
                    className={`w-full block pl-10 pr-4 py-2.5 border rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 ${
                      isDark
                        ? 'bg-slate-950 border-slate-800 text-white placeholder-slate-500'
                        : 'bg-slate-50/50 border-slate-200 text-slate-900 placeholder-slate-400'
                    }`}
                    required
                  />
                </div>
              </div>

              {/* Email */}
              <div className="space-y-1 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>Email</label>
                <div className="relative w-full">
                  <Mail className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <input
                    type="email"
                    value={regEmail}
                    onChange={(e) => setRegEmail(e.target.value)}
                    placeholder="Enter your email"
                    className={`w-full block pl-10 pr-4 py-2.5 border rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 ${
                      isDark
                        ? 'bg-slate-950 border-slate-800 text-white placeholder-slate-500'
                        : 'bg-slate-50/50 border-slate-200 text-slate-900 placeholder-slate-400'
                    }`}
                    required
                  />
                </div>
              </div>

              {/* 1st: Role Select */}
              <div className="space-y-1 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>1. Select Role</label>
                <div className="relative w-full">
                  <UserCheck className="w-4 h-4 text-indigo-500 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <select
                    value={regRole}
                    onChange={(e) => {
                      setRegRole(e.target.value as UserRole);
                      setRegDepartment('');
                      setRegYear('');
                      setRegSection('');
                    }}
                    className={`w-full block pl-10 pr-4 py-2.5 border rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 cursor-pointer ${
                      isDark ? 'bg-slate-950 border-slate-800 text-white' : 'bg-slate-50/50 border-slate-200 text-slate-900'
                    }`}
                    required
                  >
                    <option value="" disabled>Select your role</option>
                    <option value="STUDENT">Student</option>
                    <option value="FACULTY">Faculty Member</option>
                    <option value="DEPT_HEAD">Department Head</option>
                    <option value="ADMIN">Administrator</option>
                  </select>
                </div>
              </div>

              {/* 2nd: Department Select */}
              {regRole ? (
                <div className="space-y-1 w-full animate-fadeIn">
                  <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>2. Department</label>
                  <div className="relative w-full">
                    <Building2 className="w-4 h-4 text-indigo-500 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                    <select
                      value={regDepartment}
                      onChange={(e) => {
                        setRegDepartment(e.target.value);
                        setRegYear('');
                        setRegSection('');
                      }}
                      className={`w-full block pl-10 pr-4 py-2.5 border rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 cursor-pointer ${
                        isDark ? 'bg-slate-950 border-slate-800 text-white' : 'bg-slate-50/50 border-slate-200 text-slate-900'
                      }`}
                      required
                    >
                      <option value="" disabled>Select your department</option>
                      <option value="Computer Science Engineering">Computer Science Engineering</option>
                      <option value="Information Technology">Information Technology</option>
                      <option value="Electronics & Communication">Electronics & Communication</option>
                      <option value="Mechanical Engineering">Mechanical Engineering</option>
                    </select>
                  </div>
                </div>
              ) : null}

              {/* 3rd: Academic Year Select */}
              {regRole && regDepartment && (regRole === 'STUDENT' || regRole === 'DEPT_HEAD') ? (
                <div className="space-y-1 w-full animate-fadeIn">
                  <label className="block text-xs font-semibold text-indigo-500">
                    {regRole === 'STUDENT' ? '3. Academic Year' : '3. Academic Year Managed'}
                  </label>
                  <div className="relative w-full">
                    <GraduationCap className="w-4 h-4 text-indigo-500 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                    <select
                      value={regYear}
                      onChange={(e) => {
                        setRegYear(e.target.value);
                        setRegSection('');
                      }}
                      className={`w-full block pl-10 pr-4 py-2.5 border border-indigo-500/40 rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 cursor-pointer ${
                        isDark ? 'bg-slate-950 text-white' : 'bg-indigo-50/30 text-slate-900'
                      }`}
                      required
                    >
                      <option value="" disabled>Select academic year</option>
                      <option value="1ST_YEAR">1st Year (Semesters 1 & 2)</option>
                      <option value="2ND_YEAR">2nd Year (Semesters 3 & 4)</option>
                      <option value="3RD_YEAR">3rd Year (Semesters 5 & 6)</option>
                      <option value="4TH_YEAR">4th Year (Semesters 7 & 8)</option>
                    </select>
                  </div>
                </div>
              ) : null}

              {/* 4th: Class Section Select */}
              {regRole === 'STUDENT' && regDepartment && regYear ? (
                <div className="space-y-1 w-full animate-fadeIn">
                  <label className="block text-xs font-semibold text-emerald-500">4. Class Section</label>
                  <div className="relative w-full">
                    <Layers className="w-4 h-4 text-emerald-500 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                    <select
                      value={regSection}
                      onChange={(e) => setRegSection(e.target.value)}
                      className={`w-full block pl-10 pr-4 py-2.5 border border-emerald-500/40 rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-emerald-500/40 cursor-pointer ${
                        isDark ? 'bg-slate-950 text-white' : 'bg-emerald-50/30 text-slate-900'
                      }`}
                      required
                    >
                      <option value="" disabled>Select class section</option>
                      {getSectionsForReg(regDepartment, regYear).map((sec) => (
                        <option key={sec.value} value={sec.value}>
                          {sec.label}
                        </option>
                      ))}
                    </select>
                  </div>
                </div>
              ) : null}

              {/* Password Fields */}
              <div className="space-y-1 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>Password</label>
                <div className="relative w-full">
                  <Lock className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <input
                    type={showPassword ? 'text' : 'password'}
                    value={regPassword}
                    onChange={(e) => setRegPassword(e.target.value)}
                    placeholder="Create a password"
                    className={`w-full block pl-10 pr-10 py-2.5 border rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 ${
                      isDark
                        ? 'bg-slate-950 border-slate-800 text-white placeholder-slate-500'
                        : 'bg-slate-50/50 border-slate-200 text-slate-900 placeholder-slate-400'
                    }`}
                    required
                  />
                  <button
                    type="button"
                    onClick={() => setShowPassword(!showPassword)}
                    className="absolute right-3.5 top-1/2 -translate-y-1/2 text-slate-400 hover:text-slate-600"
                  >
                    {showPassword ? <EyeOff className="w-4 h-4" /> : <Eye className="w-4 h-4" />}
                  </button>
                </div>
              </div>

              <div className="space-y-1 w-full">
                <label className={`block text-xs font-semibold ${isDark ? 'text-slate-300' : 'text-slate-700'}`}>Confirm Password</label>
                <div className="relative w-full">
                  <Lock className="w-4 h-4 text-slate-400 absolute left-3.5 top-1/2 -translate-y-1/2 pointer-events-none" />
                  <input
                    type={showConfirmPassword ? 'text' : 'password'}
                    value={regConfirmPassword}
                    onChange={(e) => setRegConfirmPassword(e.target.value)}
                    placeholder="Confirm your password"
                    className={`w-full block pl-10 pr-10 py-2.5 border rounded-xl text-xs font-medium focus:outline-none focus:ring-2 focus:ring-indigo-500/40 ${
                      isDark
                        ? 'bg-slate-950 border-slate-800 text-white placeholder-slate-500'
                        : 'bg-slate-50/50 border-slate-200 text-slate-900 placeholder-slate-400'
                    }`}
                    required
                  />
                  <button
                    type="button"
                    onClick={() => setShowConfirmPassword(!showConfirmPassword)}
                    className="absolute right-3.5 top-1/2 -translate-y-1/2 text-slate-400 hover:text-slate-600"
                  >
                    {showConfirmPassword ? <EyeOff className="w-4 h-4" /> : <Eye className="w-4 h-4" />}
                  </button>
                </div>
              </div>

              {/* Terms checkbox */}
              <div className={`flex items-center gap-2 pt-1 text-xs font-medium w-full ${isDark ? 'text-slate-300' : 'text-slate-600'}`}>
                <input
                  type="checkbox"
                  id="terms"
                  checked={agreedTerms}
                  onChange={(e) => setAgreedTerms(e.target.checked)}
                  className="rounded border-slate-300 bg-slate-50 text-[#4f38d6] focus:ring-indigo-500 w-4 h-4 cursor-pointer"
                />
                <label htmlFor="terms" className="cursor-pointer">
                  I agree to the <a href="#terms" className="text-indigo-500 font-bold underline">Terms of Service</a> and <a href="#privacy" className="text-indigo-500 font-bold underline">Privacy Policy</a>
                </label>
              </div>

              {/* Sign Up Button */}
              <button
                type="submit"
                disabled={isLoading}
                className="w-full py-3 bg-[#4f38d6] hover:bg-[#432ec0] text-white font-bold rounded-xl shadow-lg shadow-indigo-500/25 transition-all flex items-center justify-center gap-2 text-xs"
              >
                <UserPlus className="w-4 h-4" />
                <span>Sign Up</span>
              </button>

              {/* Divider */}
              <div className="relative my-3 w-full">
                <div className="absolute inset-0 flex items-center">
                  <div className={`w-full border-t ${isDark ? 'border-slate-800' : 'border-slate-200'}`} />
                </div>
                <div className="relative flex justify-center text-[11px]">
                  <span className={`px-3 font-medium ${isDark ? 'bg-slate-900 text-slate-500' : 'bg-white text-slate-400'}`}>or sign up with</span>
                </div>
              </div>

              {/* Social Buttons */}
              <div className="grid grid-cols-1 sm:grid-cols-2 gap-3 w-full">
                <button
                  type="button"
                  onClick={() => setEmail('student@smartclassroom.dev')}
                  className={`w-full flex items-center justify-center gap-2 py-2.5 px-4 border rounded-xl text-xs font-semibold transition-colors shadow-sm ${
                    isDark ? 'bg-slate-950 border-slate-800 text-slate-200 hover:bg-slate-800' : 'bg-white border-slate-200 text-slate-700 hover:bg-slate-50'
                  }`}
                >
                  <svg className="w-4 h-4 shrink-0" viewBox="0 0 24 24">
                    <path fill="#4285F4" d="M22.56 12.25c0-.78-.07-1.53-.2-2.25H12v4.26h5.92c-.26 1.37-1.04 2.53-2.21 3.31v2.77h3.57c2.08-1.92 3.28-4.74 3.28-8.09z" />
                    <path fill="#34A853" d="M12 23c2.97 0 5.46-.98 7.28-2.66l-3.57-2.77c-.98.66-2.23 1.06-3.71 1.06-2.86 0-5.29-1.93-6.16-4.53H2.18v2.84C3.99 20.53 7.7 23 12 23z" />
                    <path fill="#FBBC05" d="M5.84 14.09c-.22-.66-.35-1.36-.35-2.09s.13-1.43.35-2.09V7.06H2.18C1.43 8.55 1 10.22 1 12s.43 3.45 1.18 4.94l2.85-2.22.81-.63z" />
                    <path fill="#EA4335" d="M12 5.38c1.62 0 3.06.56 4.21 1.64l3.15-3.15C17.45 2.09 14.97 1 12 1 7.7 1 3.99 3.47 2.18 7.06l3.66 2.84c.87-2.6 3.3-4.52 6.16-4.52z" />
                  </svg>
                  <span>Google</span>
                </button>

                <button
                  type="button"
                  onClick={() => setEmail('faculty@smartclassroom.dev')}
                  className={`w-full flex items-center justify-center gap-2 py-2.5 px-4 border rounded-xl text-xs font-semibold transition-colors shadow-sm ${
                    isDark ? 'bg-slate-950 border-slate-800 text-slate-200 hover:bg-slate-800' : 'bg-white border-slate-200 text-slate-700 hover:bg-slate-50'
                  }`}
                >
                  <svg className="w-4 h-4 shrink-0" viewBox="0 0 23 23">
                    <path fill="#f35325" d="M1 1h10v10H1z" />
                    <path fill="#81bc06" d="M12 1h10v10H1z" />
                    <path fill="#05a6f0" d="M1 12h10v10H1z" />
                    <path fill="#ffba08" d="M12 12h10v10H1z" />
                  </svg>
                  <span>Microsoft</span>
                </button>
              </div>

              {/* Account Toggle Link */}
              <div className={`text-center pt-1 text-xs font-medium w-full ${isDark ? 'text-slate-400' : 'text-slate-500'}`}>
                Already have an account?{' '}
                <button
                  type="button"
                  onClick={() => {
                    setAuthMode('signin');
                    navigate('/login', { replace: true });
                  }}
                  className="text-indigo-500 font-bold hover:underline"
                >
                  Login
                </button>
              </div>
            </form>
          )}
        </div>
      </div>
    </AuthLayout>
  );
};

export const SignUpPage: React.FC = () => <LoginPage initialMode="signup" />;
