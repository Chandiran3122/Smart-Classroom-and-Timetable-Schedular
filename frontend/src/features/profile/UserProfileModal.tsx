import React, { useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { setCredentials, UserRole } from '../../store/slices/authSlice';
import { Modal } from '../../components/ui/Modal';
import { Button } from '../../components/ui/Button';
import { Input } from '../../components/ui/Input';
import { Badge } from '../../components/ui/Badge';
import { addToast } from '../../store/slices/notificationSlice';
import {
  User,
  Mail,
  Phone,
  Shield,
  Building2,
  GraduationCap,
  Edit3,
  Save,
  Lock,
  Award,
  BookOpen,
  MapPin,
  Layers,
  Check
} from 'lucide-react';

interface UserProfileModalProps {
  isOpen: boolean;
  onClose: () => void;
}

export const UserProfileModal: React.FC<UserProfileModalProps> = ({ isOpen, onClose }) => {
  const dispatch = useAppDispatch();
  const { activeRole, roles, email, firstName, lastName, department: authDepartment, userId, tenantId } = useAppSelector((state) => state.auth);

  const [activeTab, setActiveTab] = useState<'overview' | 'academic' | 'permissions'>('overview');
  const [isEditing, setIsEditing] = useState(false);

  // Editable Profile Form State
  const [editFirstName, setEditFirstName] = useState(firstName || 'Principal');
  const [editLastName, setEditLastName] = useState(lastName || 'Architect');
  const [editEmail, setEditEmail] = useState(email || 'user@smartclassroom.dev');
  const [phone, setPhone] = useState('+1 (555) 234-5678');
  const [department, setDepartment] = useState(authDepartment || 'Computer Science & Engineering');
  const [location, setLocation] = useState('Main Campus, Academic Block A - Room 402');
  const [bio, setBio] = useState('Passionate academic professional specializing in AI optimization and automated scheduling systems.');

  // Role-specific mock details tailored dynamically
  const roleMetadata: Record<UserRole, { title: string; badge: string; code: string; color: string }> = {
    ADMIN: { title: 'Academic Operations Administrator', badge: 'System Admin Clearance', code: 'EMP-ADM-014', color: 'text-indigo-400 border-indigo-500/30 bg-indigo-500/10' },
    DEPT_HEAD: { title: 'Head of Department', badge: 'Departmental Head Access', code: 'EMP-HOD-202', color: 'text-amber-400 border-amber-500/30 bg-amber-500/10' },
    FACULTY: { title: 'Senior Associate Professor', badge: 'Faculty Teaching Clearance', code: 'EMP-FAC-409', color: 'text-purple-400 border-purple-500/30 bg-purple-500/10' },
    STUDENT: { title: 'Undergraduate Scholar (B.Tech)', badge: 'Student Portal Active', code: 'STU-2023-8901', color: 'text-emerald-400 border-emerald-500/30 bg-emerald-500/10' },
  };

  const meta = roleMetadata[activeRole] || roleMetadata.ADMIN;


  const handleSaveProfile = (e: React.FormEvent) => {
    e.preventDefault();
    const storedToken = localStorage.getItem('jwt_token') || 'demo-jwt-token-2026';
    dispatch(
      setCredentials({
        token: storedToken,
        tokenType: 'Bearer',
        userId: userId || 'usr-001',
        tenantId: tenantId || 'tenant-01',
        email: editEmail,
        firstName: editFirstName,
        lastName: editLastName,
        department: department,
        roles: roles.length > 0 ? roles : [activeRole],
      })
    );


    setIsEditing(false);
    dispatch(
      addToast({
        type: 'success',
        message: 'Profile Updated: Your personal details have been saved successfully.',
      })
    );
  };

  return (
    <Modal
      isOpen={isOpen}
      onClose={onClose}
      title="User Profile & Identity Settings"
      subtitle={`Account Details for ${firstName} ${lastName}`}
      maxWidth="4xl"
    >
      <div className="space-y-6">
        {/* Top Header Card */}
        <div className="p-6 rounded-2xl bg-gradient-to-r from-slate-900 via-indigo-950/40 to-slate-900 border border-slate-800 relative overflow-hidden">
          <div className="absolute top-0 right-0 w-64 h-64 bg-indigo-500/10 rounded-full blur-3xl pointer-events-none" />

          <div className="flex flex-col sm:flex-row items-center gap-5 relative z-10">
            {/* Avatar Circle */}
            <div className="relative group">
              <div className="w-20 h-20 rounded-2xl bg-gradient-to-br from-indigo-600 to-purple-600 flex items-center justify-center text-2xl font-bold text-white shadow-xl shadow-indigo-600/30 border border-indigo-400/30">
                {editFirstName?.[0] || 'U'}
                {editLastName?.[0] || 'S'}
              </div>
              <span className="absolute -bottom-1 -right-1 w-5 h-5 bg-emerald-500 border-2 border-slate-900 rounded-full" title="Online" />
            </div>

            {/* Profile Brief Info */}
            <div className="flex-1 text-center sm:text-left space-y-1">
              <div className="flex flex-wrap items-center justify-center sm:justify-start gap-2">
                <h2 className="text-xl font-bold text-white">{editFirstName} {editLastName}</h2>
                <span className={`text-[10px] font-bold px-2.5 py-0.5 rounded-full border ${meta.color}`}>
                  {activeRole.replace('_', ' ')}
                </span>
                <span className="text-[10px] font-mono text-slate-400 px-2 py-0.5 bg-slate-800 rounded border border-slate-700">
                  {meta.code}
                </span>
              </div>

              <p className="text-xs text-slate-300 font-medium flex items-center justify-center sm:justify-start gap-1.5">
                <Mail className="w-3.5 h-3.5 text-indigo-400" />
                <span>{editEmail}</span>
                <span className="text-slate-600">•</span>
                <Building2 className="w-3.5 h-3.5 text-indigo-400" />
                <span>{department}</span>
              </p>

              <p className="text-[11px] text-slate-400 pt-1 flex items-center justify-center sm:justify-start gap-1 font-mono">
                <Shield className="w-3.5 h-3.5 text-emerald-400" />
                <span>Security Clearance: {meta.badge}</span>
              </p>
            </div>

            {/* Action Edit Toggle */}
            <div className="shrink-0">
              <Button
                variant={isEditing ? 'secondary' : 'primary'}
                size="sm"
                onClick={() => setIsEditing(!isEditing)}
                leftIcon={isEditing ? <Lock className="w-4 h-4" /> : <Edit3 className="w-4 h-4" />}
              >
                {isEditing ? 'Cancel Edit' : 'Edit Profile'}
              </Button>
            </div>
          </div>
        </div>

        {/* Tab Navigation */}
        <div className="flex items-center gap-2 border-b border-slate-800 pb-2">
          {[
            { id: 'overview', label: 'Personal Overview', icon: User },
            { id: 'academic', label: 'Role & Institutional Data', icon: GraduationCap },
            { id: 'permissions', label: 'RBAC Permissions', icon: Shield },
          ].map((tab) => {
            const Icon = tab.icon;
            const isActive = activeTab === tab.id;
            return (
              <button
                key={tab.id}
                onClick={() => setActiveTab(tab.id as any)}
                className={`px-3.5 py-2 rounded-xl text-xs font-semibold flex items-center gap-2 transition-all ${
                  isActive
                    ? 'bg-indigo-600 text-white shadow-md shadow-indigo-600/20'
                    : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800/60'
                }`}
              >
                <Icon className="w-3.5 h-3.5" />
                <span>{tab.label}</span>
              </button>
            );
          })}
        </div>

        {/* Tab Content: Personal Overview */}
        {activeTab === 'overview' && (
          <form onSubmit={handleSaveProfile} className="space-y-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <Input
                label="First Name"
                value={editFirstName}
                onChange={(e) => setEditFirstName(e.target.value)}
                disabled={!isEditing}
                leftIcon={<User className="w-4 h-4" />}
                required
              />
              <Input
                label="Last Name"
                value={editLastName}
                onChange={(e) => setEditLastName(e.target.value)}
                disabled={!isEditing}
                leftIcon={<User className="w-4 h-4" />}
                required
              />
              <Input
                label="Email Address"
                type="email"
                value={editEmail}
                onChange={(e) => setEditEmail(e.target.value)}
                disabled={!isEditing}
                leftIcon={<Mail className="w-4 h-4" />}
                required
              />
              <Input
                label="Phone Number"
                value={phone}
                onChange={(e) => setPhone(e.target.value)}
                disabled={!isEditing}
                leftIcon={<Phone className="w-4 h-4" />}
              />
              <Input
                label="Department / Faculty Division"
                value={department}
                onChange={(e) => setDepartment(e.target.value)}
                disabled={!isEditing}
                leftIcon={<Building2 className="w-4 h-4" />}
              />
              <Input
                label="Office / Campus Location"
                value={location}
                onChange={(e) => setLocation(e.target.value)}
                disabled={!isEditing}
                leftIcon={<MapPin className="w-4 h-4" />}
              />
            </div>

            <div className="space-y-1.5">
              <label className="block text-xs font-semibold uppercase tracking-wider text-slate-300">
                Personal Academic Bio
              </label>
              <textarea
                rows={3}
                value={bio}
                onChange={(e) => setBio(e.target.value)}
                disabled={!isEditing}
                className="w-full bg-slate-900 text-slate-100 placeholder-slate-500 border border-slate-800 rounded-xl p-3 text-sm focus:outline-none focus:ring-2 focus:ring-indigo-500 disabled:opacity-60"
              />
            </div>

            {isEditing && (
              <div className="flex justify-end gap-3 pt-2">
                <Button type="button" variant="secondary" onClick={() => setIsEditing(false)}>
                  Cancel
                </Button>
                <Button type="submit" leftIcon={<Save className="w-4 h-4" />}>
                  Save Profile Changes
                </Button>
              </div>
            )}
          </form>
        )}

        {/* Tab Content: Academic & Role Specifications */}
        {activeTab === 'academic' && (
          <div className="space-y-4">
            <div className="p-4 rounded-xl bg-slate-950/80 border border-slate-800 space-y-3">
              <div className="flex items-center justify-between border-b border-slate-800/80 pb-2">
                <h4 className="text-xs font-bold text-white uppercase tracking-wider flex items-center gap-2">
                  <Award className="w-4 h-4 text-amber-400" />
                  Role Specifications ({activeRole})
                </h4>
                <Badge variant="purple">{meta.badge}</Badge>
              </div>

              {activeRole === 'ADMIN' ? (

                <div className="grid grid-cols-1 md:grid-cols-3 gap-3 text-xs">
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">System Scope:</span>
                    <p className="font-bold text-white mt-0.5">Global Enterprise Tenant</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Algorithmic Access:</span>
                    <p className="font-bold text-indigo-400 mt-0.5">Genetic Engine Overrides</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Audit Privilege:</span>
                    <p className="font-bold text-emerald-400 mt-0.5">Full System Logs</p>
                  </div>
                </div>
              ) : activeRole === 'DEPT_HEAD' ? (
                <div className="grid grid-cols-1 md:grid-cols-3 gap-3 text-xs">
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Department:</span>
                    <p className="font-bold text-white mt-0.5">Computer Science & Engg</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Faculty Workload Approval:</span>
                    <p className="font-bold text-amber-400 mt-0.5">Authorized Signatory</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Managed Programs:</span>
                    <p className="font-bold text-indigo-400 mt-0.5">4 Active Courses</p>
                  </div>
                </div>
              ) : activeRole === 'FACULTY' ? (
                <div className="grid grid-cols-1 md:grid-cols-3 gap-3 text-xs">
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Assigned Subjects:</span>
                    <p className="font-bold text-white mt-0.5">CS601 (Algorithms), CS603 (AI)</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Weekly Workload Target:</span>
                    <p className="font-bold text-purple-400 mt-0.5">18 Hours / Week</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Substitution Preference:</span>
                    <p className="font-bold text-emerald-400 mt-0.5">Available Morning Slots</p>
                  </div>
                </div>
              ) : (
                <div className="grid grid-cols-1 md:grid-cols-3 gap-3 text-xs">
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Enrolled Program:</span>
                    <p className="font-bold text-white mt-0.5">B.Tech Computer Science (Sem 6)</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Attendance Rate:</span>
                    <p className="font-bold text-emerald-400 mt-0.5">94.8% Verified</p>
                  </div>
                  <div className="p-3 bg-slate-900 rounded-xl border border-slate-800">
                    <span className="text-slate-400">Elective Allocation:</span>
                    <p className="font-bold text-indigo-400 mt-0.5">Distributed Systems (Rank 1)</p>
                  </div>
                </div>
              )}
            </div>

            <div className="p-4 rounded-xl bg-slate-950/80 border border-slate-800 space-y-2">
              <h4 className="text-xs font-bold text-white uppercase tracking-wider flex items-center gap-2">
                <BookOpen className="w-4 h-4 text-indigo-400" />
                Institutional Affiliations
              </h4>
              <ul className="text-xs text-slate-300 space-y-1.5 list-disc pl-5">
                <li>Primary Institution: <strong className="text-white">Smart Classroom Institute of Technology</strong></li>
                <li>Tenant Code: <span className="font-mono text-indigo-300">{tenantId || 'TENANT-001'}</span></li>
                <li>System Identity UUID: <span className="font-mono text-slate-400">{userId || 'USR-MAIN-892'}</span></li>
              </ul>
            </div>
          </div>
        )}

        {/* Tab Content: RBAC Permissions */}
        {activeTab === 'permissions' && (
          <div className="space-y-4">
            <div className="p-4 rounded-2xl bg-slate-950 border border-slate-800 space-y-3">
              <h4 className="text-xs font-bold text-white uppercase tracking-wider flex items-center gap-2">
                <Layers className="w-4 h-4 text-emerald-400" />
                Granted System Permissions Matrix ({activeRole})
              </h4>

              <div className="grid grid-cols-1 sm:grid-cols-2 gap-2 text-xs">
                {[
                  { label: 'View Master Timetable Schedule', granted: true },
                  { label: 'Execute Genetic Algorithm Optimizer', granted: activeRole === 'ADMIN' || activeRole === 'DEPT_HEAD' },
                  { label: 'Manage Faculty Substitutions', granted: activeRole !== 'STUDENT' },
                  { label: 'Elective Course Bidding & Allocation', granted: true },
                  { label: 'Modify Room & Laboratory Capacity', granted: activeRole === 'ADMIN' },
                  { label: 'Approve Departmental Workload', granted: activeRole === 'DEPT_HEAD' || activeRole === 'ADMIN' },
                  { label: 'Export Analytics PDF/Excel Reports', granted: activeRole !== 'STUDENT' },
                  { label: 'System Configuration & Hard Constraints', granted: activeRole === 'ADMIN' },
                ].map((perm, idx) => (
                  <div
                    key={idx}
                    className={`p-2.5 rounded-xl border flex items-center justify-between ${
                      perm.granted
                        ? 'bg-slate-900 border-slate-800 text-slate-200'
                        : 'bg-slate-950/50 border-slate-900 text-slate-500 opacity-60'
                    }`}
                  >
                    <span>{perm.label}</span>
                    {perm.granted ? (
                      <span className="flex items-center gap-1 text-[10px] font-bold text-emerald-400 bg-emerald-500/10 px-2 py-0.5 rounded border border-emerald-500/20">
                        <Check className="w-3 h-3" /> Granted
                      </span>
                    ) : (
                      <span className="text-[10px] text-slate-500 bg-slate-800 px-2 py-0.5 rounded">Restricted</span>
                    )}
                  </div>
                ))}
              </div>
            </div>
          </div>
        )}
      </div>
    </Modal>
  );
};
