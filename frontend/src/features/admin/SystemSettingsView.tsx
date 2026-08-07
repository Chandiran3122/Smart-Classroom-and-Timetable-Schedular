import React, { useState, useEffect } from 'react';
import { adminService } from '../../services/adminService';
import { RuleConfiguration } from '../../types/api';
import { Card } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';

export const SystemSettingsView: React.FC = () => {
  const [rules, setRules] = useState<RuleConfiguration[]>([]);

  useEffect(() => {
    adminService.getRules().then(setRules);
  }, []);

  const handleToggleRule = (id: string) => {
    setRules((prev) =>
      prev.map((r) => (r.id === id ? { ...r, isEnabled: !r.isEnabled } : r))
    );
  };

  const handleWeightChange = (id: string, weight: number) => {
    setRules((prev) =>
      prev.map((r) => (r.id === id ? { ...r, weight } : r))
    );
  };

  return (
    <div className="space-y-6">
      <div>
        <h2 className="text-xl font-bold text-white tracking-tight">AI Genetic Algorithm Constraint Builder</h2>
        <p className="text-xs text-slate-400">Configure hard vs soft scheduling rules, penalty weights, and evolutionary thresholds.</p>
      </div>

      <div className="space-y-4">
        {rules.map((rule) => (
          <Card key={rule.id} hoverEffect>
            <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
              <div className="space-y-1">
                <div className="flex items-center gap-2">
                  <span className="font-bold text-sm text-white">{rule.ruleName}</span>
                  <Badge variant={rule.ruleType === 'HARD' ? 'danger' : 'purple'}>
                    {rule.ruleType} CONSTRAINT
                  </Badge>
                </div>
                <p className="text-xs text-slate-400">{rule.description}</p>
              </div>

              <div className="flex items-center gap-6">
                <div className="space-y-1">
                  <label className="text-[10px] font-semibold text-slate-400 uppercase">Penalty Weight: {rule.weight}</label>
                  <input
                    type="range"
                    min="1"
                    max="100"
                    value={rule.weight}
                    onChange={(e) => handleWeightChange(rule.id, parseInt(e.target.value))}
                    className="w-32 accent-indigo-500 bg-slate-800"
                  />
                </div>

                <label className="relative inline-flex items-center cursor-pointer">
                  <input
                    type="checkbox"
                    checked={rule.isEnabled}
                    onChange={() => handleToggleRule(rule.id)}
                    className="sr-only peer"
                  />
                  <div className="w-11 h-6 bg-slate-800 peer-focus:outline-none rounded-full peer peer-checked:after:translate-x-full peer-checked:after:border-white after:content-[''] after:absolute after:top-[2px] after:left-[2px] after:bg-white after:border-slate-300 after:border after:rounded-full after:h-5 after:w-5 after:transition-all peer-checked:bg-indigo-600"></div>
                </label>
              </div>
            </div>
          </Card>
        ))}
      </div>
    </div>
  );
};
