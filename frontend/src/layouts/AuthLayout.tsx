import React from 'react';
import { Cpu } from 'lucide-react';


export const AuthLayout: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  return (
    <div className="min-h-screen bg-slate-950 text-slate-100 flex items-center justify-center p-4 sm:p-6 lg:p-8 relative overflow-hidden font-sans selection:bg-indigo-500 selection:text-white">
      {/* Ambient background mesh & glowing lights */}
      <div className="absolute inset-0 bg-[radial-gradient(ellipse_80%_80%_at_50%_-20%,rgba(120,119,198,0.15),rgba(255,255,255,0))] pointer-events-none" />
      <div className="absolute top-1/4 left-1/6 w-96 h-96 bg-indigo-600/20 rounded-full blur-[128px] pointer-events-none animate-pulse" />
      <div className="absolute bottom-1/4 right-1/6 w-96 h-96 bg-purple-600/20 rounded-full blur-[128px] pointer-events-none animate-pulse" style={{ animationDelay: '1.5s' }} />
      <div className="absolute top-1/2 right-1/3 w-80 h-80 bg-cyan-600/15 rounded-full blur-[100px] pointer-events-none" />

      {/* Subtle Grid overlay */}
      <div className="absolute inset-0 bg-[linear-gradient(to_right,#1e293b15_1px,transparent_1px),linear-gradient(to_bottom,#1e293b15_1px,transparent_1px)] bg-[size:4rem_4rem] [mask-image:radial-gradient(ellipse_60%_50%_at_50%_50%,#000_70%,transparent_100%)] pointer-events-none" />

      <div className="max-w-5xl w-full grid grid-cols-1 lg:grid-cols-12 rounded-3xl border border-slate-800/80 bg-slate-900/70 backdrop-blur-2xl shadow-[0_0_50px_-12px_rgba(79,70,229,0.2)] overflow-hidden z-10">
        
        {/* Left Side Panel */}
        <div className="lg:col-span-5 p-8 lg:p-10 bg-gradient-to-br from-slate-900/90 via-slate-950 to-indigo-950/40 border-b lg:border-b-0 lg:border-r border-slate-800/80 flex flex-col justify-between relative overflow-hidden hidden md:flex">
          {/* Subtle accent sheen */}
          <div className="absolute -top-24 -left-24 w-48 h-48 bg-indigo-500/10 rounded-full blur-2xl" />

          {/* Top Brand Header */}
          <div>
            <div className="flex items-center space-x-3.5">
              <div className="relative group">
                <div className="absolute -inset-0.5 bg-gradient-to-r from-indigo-500 to-purple-500 rounded-2xl blur opacity-75 group-hover:opacity-100 transition duration-300" />
                <div className="relative p-3 bg-slate-900 rounded-2xl border border-slate-700/50 flex items-center justify-center">
                  <Cpu className="w-6 h-6 text-indigo-400" />
                </div>
              </div>
              <div>
                <div className="flex items-center space-x-2">
                  <h1 className="font-bold text-lg text-white tracking-tight">Smart Classroom</h1>
                  <span className="px-2 py-0.5 text-[10px] font-semibold bg-indigo-500/20 text-indigo-300 border border-indigo-500/30 rounded-full font-mono">
                    v2.5
                  </span>
                </div>
                <p className="text-xs text-slate-400 font-medium">Timetable & Resource Scheduling ERP</p>
              </div>
            </div>

            {/* Live System Status Pill */}
            <div className="mt-6 inline-flex items-center gap-2 px-3 py-1.5 rounded-full bg-slate-900/90 border border-slate-800 text-[11px] text-slate-300 shadow-inner">
              <span className="relative flex h-2 w-2">
                <span className="animate-ping absolute inline-flex h-full w-full rounded-full bg-emerald-400 opacity-75" />
                <span className="relative inline-flex rounded-full h-2 w-2 bg-emerald-500" />
              </span>
              <span className="font-medium text-slate-300">Genetic Engine Status:</span>
              <span className="text-emerald-400 font-semibold">100% Operational</span>
            </div>
          </div>

          {/* Center Info Section */}
          <div className="my-auto py-8 space-y-3">
            <h3 className="text-xl font-bold text-white tracking-tight leading-snug">
              Intelligent Academic Planning & Automated Scheduling
            </h3>
            <p className="text-xs text-slate-400 leading-relaxed">
              Empowering institutions with conflict-free timetable generation, dynamic leave substitutions, and real-time classroom analytics.
            </p>
          </div>

          {/* Bottom Copyright */}
          <div className="pt-5 border-t border-slate-800/80 text-[11px] text-slate-400 flex justify-between items-center">
            <span>Smart Classroom Scheduling Portal</span>
            <span>© 2026 Smart Classroom</span>
          </div>
        </div>


        {/* Right Side Form Container */}
        <div className="lg:col-span-7 p-8 lg:p-12 flex flex-col justify-center bg-slate-900/40 relative">
          {children}
        </div>
      </div>
    </div>
  );
};


