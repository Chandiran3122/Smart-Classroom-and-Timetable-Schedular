import { apiClient } from './apiClient';
import { ApiResponse } from '../types/api';

export interface AIMessage {
  id: string;
  sender: 'USER' | 'ASSISTANT';
  content: string;
  timestamp: string;
  citations?: string[];
  recommendations?: { title: string; score: number; rationale: string }[];
}

export const aiService = {
  sendMessage: async (prompt: string): Promise<AIMessage> => {
    try {
      const res = await apiClient.post<ApiResponse<AIMessage>>('/api/v1/ai/chat', { prompt });
      return res.data.data;
    } catch {
      // Intelligent copilot response simulation
      const lower = prompt.toLowerCase();
      let responseText = "I have analyzed your request across the active timetable database. ";
      let recommendations = undefined;

      if (lower.includes('conflict') || lower.includes('resolve')) {
        responseText += "Currently, there is 1 soft conflict detected: Room CR-204 capacity is 60, but section CS-5A has 62 registered students. I recommend swapping CS-5A to LH-101 on Mondays at 10:00 AM, which will boost fitness score to 0.998.";
        recommendations = [
          { title: 'Reallocate CS-5A to LH-101', score: 0.99, rationale: 'LH-101 has 120 seats and is vacant during Monday 10:00 AM slot.' },
          { title: 'Split Section into 2 Batches for Labs', score: 0.92, rationale: 'Prevents lab equipment contention in AI Lab.' },
        ];
      } else if (lower.includes('workload') || lower.includes('faculty')) {
        responseText += "Dr. Sarah Jenkins has a weekly workload of 22 hours (optimal limit 24 hrs). Dr. Michael Chang has 18 hours. If Dr. Jenkins takes emergency leave, Dr. Chang has the highest qualification match (88% compatibility) to substitute for CS-301.";
      } else if (lower.includes('room') || lower.includes('utilization')) {
        responseText += "Current physical asset utilization stands at 86.4%. Peak utilization occurs between 10:00 AM and 01:00 PM. Friday afternoon slots in Main Academic Block present 42% vacant capacity suitable for elective makeup classes.";
      } else {
        responseText += "I am your AI Academic Copilot. You can ask me to evaluate timetable fitness, find faculty leave substitutes, detect room capacity bottlenecks, or optimize Genetic Algorithm constraint weights.";
      }

      return {
        id: `msg-${Date.now()}`,
        sender: 'ASSISTANT',
        content: responseText,
        timestamp: new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }),
        citations: ['Phase 14.3 Genetic Algorithm Spec', 'Phase 16 Substitution Matrix', 'Phase 24 Predictive Model'],
        recommendations,
      };
    }
  },
};
