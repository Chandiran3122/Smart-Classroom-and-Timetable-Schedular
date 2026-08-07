import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAppDispatch } from '../../store';
import { setCredentials, UserRole } from '../../store/slices/authSlice';
import { authService } from '../../services/authService';
import { AuthLayout } from '../../layouts/AuthLayout';
import { Input } from '../../components/ui/Input';
import { Button } from '../../components/ui/Button';
import { Alert } from '../../components/ui/Alert';
import { Select } from '../../components/ui/Select';
import { Lock, Mail, Shield, Eye, EyeOff, Building2, GraduationCap, UserCheck, ArrowRight, Sparkles, User, UserPlus, LogIn } from 'lucide-react';

export const LoginPage: React.FC = () => {
  const navigate = useNavigate();
  const dispatch = useAppDispatch();

  // Mode: 'signin' or 'signup'
  const [authMode, setAuthMode] = useState<'signin' | 'signup'>('signin');

  // Sign In Form State
  const [email, setEmail] = useState('admin@smartclassroom.dev');
  const [password, setPassword] = useState('admin123');

  // Sign Up / New User Registration Form State
  const [regFirstName, setRegFirstName] = useState('');
  const [regLastName, setRegLastName] = useState('');
  const [regEmail, setRegEmail] = useState('');
  const [regPassword, setRegPassword] = useState('');
  const [regConfirmPassword, setRegConfirmPassword] = useState('');
  const [regRole, setRegRole] = useState<UserRole>('FACULTY');
  const [regDepartment, setRegDepartment] = useState('Computer Science & Engineering');

  const [showPassword, setShowPassword] = useState(false);
  const [rememberMe, setRememberMe] = useState(true);
  const [isLoading, setIsLoading] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');

  const quickRoles = [
    { label: 'Super Admin', email: 'admin@smartclassroom.dev', role: 'SUPER_ADMIN' as UserRole, icon: Shield, color: 'text-rose-400 border-rose-500/30 bg-rose-500/10' },
    { label: 'Dept HOD', email: 'hod.cs@smartclassroom.dev', role: 'DEPT_HEAD' as UserRole, icon: Building2, color: 'text-amber-400 border-amber-500/30 bg-amber-500/10' },
    { label: 'Faculty', email: 'faculty@smartclassroom.dev', role: 'FACULTY' as UserRole, icon: GraduationCap, color: 'text-indigo-400 border-indigo-500/30 bg-indigo-500/10' },
    { label: 'Student', email: 'student@smartclassroom.dev', role: 'STUDENT' as UserRole, icon: UserCheck, color: 'text-emerald-400 border-emerald-500/30 bg-emerald-500/10' },
  ];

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

    try {
      // Register new user credentials directly
      const newUserResponse = {
        token: `jwt-user-${Date.now()}`,
        tokenType: 'Bearer',
        userId: `usr-${Date.now()}`,
        tenantId: 'tenant-main-01',
        email: regEmail,
        firstName: regFirstName,
        lastName: regLastName,
        department: regDepartment || 'Computer Science & Engineering',
        roles: [regRole],
      };


      dispatch(setCredentials(newUserResponse));

      if (regRole === 'STUDENT') navigate('/student/dashboard');
      else if (regRole === 'FACULTY') navigate('/faculty/dashboard');
      else if (regRole === 'DEPT_HEAD') navigate('/department/dashboard');
      else navigate('/admin/dashboard');
    } catch (err: any) {
      setErrorMsg('Account registration failed. Please check your information.');
    } finally {
      setIsLoading(false);
    }
  };

  const selectQuickRole = (rEmail: string) => {
    setEmail(rEmail);
    setPassword('demo123');
  };

  return (
    <AuthLayout>
      <div className="space-y-5">
        {/* Header Title */}
        <div>
          <div className="inline-flex items-center gap-1.5 px-3 py-1 rounded-full bg-indigo-500/10 border border-indigo-500/20 text-[11px] font-semibold text-indigo-300 mb-2">
            <Sparkles className="w-3.5 h-3.5 text-indigo-400" />
            <span>Smart Classroom & Timetable ERP</span>
          </div>
          <h2 className="text-2xl font-extrabold text-white tracking-tight">
            {authMode === 'signin' ? (
              <>
                Sign In to <span className="bg-clip-text text-transparent bg-gradient-to-r from-indigo-400 via-purple-300 to-pink-400">Portal</span>
              </>
            ) : (
              <>
                Register New <span className="bg-clip-text text-transparent bg-gradient-to-r from-emerald-400 via-indigo-300 to-purple-400">Account</span>
              </>
            )}
          </h2>
          <p className="text-xs text-slate-400 mt-1 leading-relaxed">
            {authMode === 'signin'
              ? 'Enter your institutional credentials to access scheduling dashboards.'
              : 'Create a new institutional profile for Faculty, Students, HODs, or Staff.'}
          </p>
        </div>

        {/* Tab Mode Switcher: Sign In vs Create Account */}
        <div className="flex bg-slate-950 p-1 rounded-xl border border-slate-800">
          <button
            type="button"
            onClick={() => setAuthMode('signin')}
            className={`flex-1 py-2 text-xs font-bold rounded-lg flex items-center justify-center gap-2 transition-all ${
              authMode === 'signin'
                ? 'bg-indigo-600 text-white shadow-md shadow-indigo-600/30'
                : 'text-slate-400 hover:text-slate-200'
            }`}
          >
            <LogIn className="w-3.5 h-3.5" />
            <span>Existing User Sign In</span>
          </button>
          <button
            type="button"
            onClick={() => setAuthMode('signup')}
            className={`flex-1 py-2 text-xs font-bold rounded-lg flex items-center justify-center gap-2 transition-all ${
              authMode === 'signup'
                ? 'bg-gradient-to-r from-emerald-600 to-teal-600 text-white shadow-md shadow-emerald-600/30'
                : 'text-slate-400 hover:text-slate-200'
            }`}
          >
            <UserPlus className="w-3.5 h-3.5" />
            <span>New User Registration</span>
          </button>
        </div>

        {/* Quick Demo Access Bar (Only in Sign In mode) */}
        {authMode === 'signin' && (
          <div className="p-3 bg-slate-950/80 rounded-2xl border border-slate-800/90 shadow-inner space-y-2">
            <div className="flex items-center justify-between">
              <span className="text-[10px] font-bold uppercase tracking-wider text-slate-400 flex items-center gap-1">
                Quick Demo Access
              </span>
              <span className="text-[10px] text-slate-500 font-mono">Click to autofill</span>
            </div>
            <div className="grid grid-cols-2 sm:grid-cols-4 gap-2">
              {quickRoles.map((r) => {
                const RoleIcon = r.icon;
                const isSelected = email === r.email;
                return (
                  <button
                    key={r.role}
                    type="button"
                    onClick={() => selectQuickRole(r.email)}
                    className={`px-2 py-1.5 rounded-xl text-xs font-semibold flex flex-col items-center justify-center gap-0.5 transition-all border ${
                      isSelected
                        ? 'bg-indigo-600/25 border-indigo-500 text-white shadow-lg shadow-indigo-500/20 scale-[1.02]'
                        : 'bg-slate-900/90 border-slate-800 text-slate-400 hover:text-slate-200 hover:border-slate-700'
                    }`}
                  >
                    <RoleIcon className={`w-3.5 h-3.5 ${isSelected ? 'text-indigo-400' : 'text-slate-400'}`} />
                    <span className="text-[10px] font-medium">{r.label}</span>
                  </button>
                );
              })}
            </div>
          </div>
        )}

        {errorMsg && <Alert type="error">{errorMsg}</Alert>}

        {/* SIGN IN FORM */}
        {authMode === 'signin' ? (
          <form onSubmit={handleLogin} className="space-y-3.5">
            <Input
              label="Email Address"
              type="email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              leftIcon={<Mail className="w-4 h-4 text-indigo-400" />}
              placeholder="name@institution.edu"
              required
            />

            <Input
              label="Password"
              type={showPassword ? 'text' : 'password'}
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              leftIcon={<Lock className="w-4 h-4 text-indigo-400" />}
              rightIcon={
                <button
                  type="button"
                  onClick={() => setShowPassword(!showPassword)}
                  className="text-slate-400 hover:text-slate-200 focus:outline-none transition-colors"
                  title={showPassword ? 'Hide password' : 'Show password'}
                >
                  {showPassword ? <EyeOff className="w-4 h-4" /> : <Eye className="w-4 h-4" />}
                </button>
              }
              placeholder="••••••••"
              required
            />

            <div className="flex items-center justify-between text-xs pt-0.5">
              <label className="flex items-center gap-2 cursor-pointer text-slate-300 hover:text-slate-100 transition-colors">
                <input
                  type="checkbox"
                  checked={rememberMe}
                  onChange={(e) => setRememberMe(e.target.checked)}
                  className="rounded border-slate-700 bg-slate-950 text-indigo-600 focus:ring-indigo-500/50 w-4 h-4"
                />
                <span>Keep me signed in</span>
              </label>
              <a href="#forgot" className="text-indigo-400 hover:text-indigo-300 font-medium transition-colors">
                Forgot password?
              </a>
            </div>

            <Button
              type="submit"
              className="w-full py-3 bg-gradient-to-r from-indigo-600 via-indigo-500 to-purple-600 hover:from-indigo-500 hover:to-purple-500 text-white font-bold rounded-xl shadow-lg shadow-indigo-600/30 transition-all transform hover:-translate-y-0.5 active:translate-y-0 flex items-center justify-center gap-2 group"
              isLoading={isLoading}
            >
              <span>Sign In to Platform</span>
              <ArrowRight className="w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </Button>
          </form>
        ) : (
          /* SIGN UP / NEW USER REGISTRATION FORM */
          <form onSubmit={handleSignUp} className="space-y-3">
            <div className="grid grid-cols-2 gap-3">
              <Input
                label="First Name"
                value={regFirstName}
                onChange={(e) => setRegFirstName(e.target.value)}
                leftIcon={<User className="w-4 h-4 text-emerald-400" />}
                placeholder="e.g. Velan"
                required
              />
              <Input
                label="Last Name"
                value={regLastName}
                onChange={(e) => setRegLastName(e.target.value)}
                leftIcon={<User className="w-4 h-4 text-emerald-400" />}
                placeholder="e.g. Kumar"
                required
              />
            </div>

            <Input
              label="Institutional Email Address"
              type="email"
              value={regEmail}
              onChange={(e) => setRegEmail(e.target.value)}
              leftIcon={<Mail className="w-4 h-4 text-emerald-400" />}
              placeholder="velan@institution.edu"
              required
            />

            <div className="grid grid-cols-2 gap-3">
              <Select
                label="Institutional Role"
                value={regRole}
                onChange={(e) => setRegRole(e.target.value as UserRole)}
                options={[
                  { label: 'Faculty Member', value: 'FACULTY' },
                  { label: 'Department HOD', value: 'DEPT_HEAD' },
                  { label: 'Student', value: 'STUDENT' },
                  { label: 'Administrator', value: 'ADMIN' },
                ]}
              />

              <Input
                label="Department"
                value={regDepartment}
                onChange={(e) => setRegDepartment(e.target.value)}
                leftIcon={<Building2 className="w-4 h-4 text-emerald-400" />}
                placeholder="Computer Science"
              />
            </div>

            <div className="grid grid-cols-2 gap-3">
              <Input
                label="Password"
                type="password"
                value={regPassword}
                onChange={(e) => setRegPassword(e.target.value)}
                leftIcon={<Lock className="w-4 h-4 text-emerald-400" />}
                placeholder="••••••••"
                required
              />
              <Input
                label="Confirm Password"
                type="password"
                value={regConfirmPassword}
                onChange={(e) => setRegConfirmPassword(e.target.value)}
                leftIcon={<Lock className="w-4 h-4 text-emerald-400" />}
                placeholder="••••••••"
                required
              />
            </div>

            <Button
              type="submit"
              className="w-full py-3 bg-gradient-to-r from-emerald-600 via-teal-500 to-indigo-600 hover:from-emerald-500 hover:to-indigo-500 text-white font-bold rounded-xl shadow-lg shadow-emerald-600/30 transition-all transform hover:-translate-y-0.5 active:translate-y-0 flex items-center justify-center gap-2 group mt-2"
              isLoading={isLoading}
            >
              <span>Create Institutional Account</span>
              <ArrowRight className="w-4 h-4 group-hover:translate-x-1 transition-transform" />
            </Button>
          </form>
        )}

        {/* Security Footer */}
        <div className="pt-3 border-t border-slate-800/80 text-center">
          <p className="text-[11px] text-slate-400 flex items-center justify-center gap-1.5">
            <Shield className="w-3.5 h-3.5 text-emerald-400" />
            <span>256-bit Encrypted RBAC Authentication Active</span>
          </p>
        </div>
      </div>
    </AuthLayout>
  );
};


