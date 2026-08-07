import React, { useState } from 'react';
import { useAppDispatch, useAppSelector } from '../../store';
import { toggleAiDrawer } from '../../store/slices/themeSlice';
import { aiService, AIMessage } from '../../services/aiService';
import { X, Bot, Send, User } from 'lucide-react';
import { Button } from '../../components/ui/Button';
import { Input } from '../../components/ui/Input';
import { Badge } from '../../components/ui/Badge';

export const AICopilotDrawer: React.FC = () => {
  const dispatch = useAppDispatch();
  const { isAiDrawerOpen } = useAppSelector((state) => state.theme);

  const [inputPrompt, setInputPrompt] = useState('');
  const [isSending, setIsSending] = useState(false);
  const [messages, setMessages] = useState<AIMessage[]>([
    {
      id: 'msg-init',
      sender: 'ASSISTANT',
      content: 'Hello! I am your AI Academic Copilot. Ask me to analyze timetable fitness, suggest faculty leave substitutes, detect room capacity bottlenecks, or evaluate Genetic Algorithm rules.',
      timestamp: 'Just now',
      citations: ['Phase 23 AI Copilot Architecture Spec'],
    },
  ]);

  if (!isAiDrawerOpen) return null;

  const handleSend = async (e?: React.FormEvent) => {
    if (e) e.preventDefault();
    if (!inputPrompt.trim()) return;

    const userMsg: AIMessage = {
      id: `usr-${Date.now()}`,
      sender: 'USER',
      content: inputPrompt,
      timestamp: 'Just now',
    };
    setMessages((prev) => [...prev, userMsg]);
    const currentPrompt = inputPrompt;
    setInputPrompt('');
    setIsSending(true);

    try {
      const botMsg = await aiService.sendMessage(currentPrompt);
      setMessages((prev) => [...prev, botMsg]);
    } finally {
      setIsSending(false);
    }
  };

  const handlePromptClick = (text: string) => {
    setInputPrompt(text);
  };

  return (
    <div className="fixed inset-0 z-50 flex justify-end bg-slate-950/60 backdrop-blur-sm animate-in fade-in duration-200">
      <div className="w-full max-w-lg bg-slate-900 border-l border-slate-800 h-full flex flex-col shadow-2xl">
        {/* Header */}
        <div className="flex items-center justify-between p-4 border-b border-slate-800 bg-slate-950/50">
          <div className="flex items-center gap-2">
            <div className="p-1.5 bg-gradient-to-r from-indigo-600 to-purple-600 rounded-xl text-white">
              <Bot className="w-5 h-5" />
            </div>
            <div>
              <h3 className="font-bold text-white text-base leading-tight">AI Academic Copilot</h3>
              <p className="text-[10px] text-purple-400 font-mono">Phase 23 Streaming Copilot Engine</p>
            </div>
          </div>
          <button
            onClick={() => dispatch(toggleAiDrawer())}
            className="p-1 text-slate-400 hover:text-white rounded-lg hover:bg-slate-800"
          >
            <X className="w-5 h-5" />
          </button>
        </div>

        {/* Chat History */}
        <div className="flex-1 overflow-y-auto p-4 space-y-4">
          {messages.map((msg) => (
            <div key={msg.id} className={`flex gap-3 ${msg.sender === 'USER' ? 'flex-row-reverse' : ''}`}>
              <div className={`p-2 rounded-xl h-8 w-8 flex items-center justify-center shrink-0 ${msg.sender === 'USER' ? 'bg-indigo-600 text-white' : 'bg-purple-600/20 text-purple-400 border border-purple-500/30'}`}>
                {msg.sender === 'USER' ? <User className="w-4 h-4" /> : <Bot className="w-4 h-4" />}
              </div>
              <div className={`space-y-2 max-w-[82%] ${msg.sender === 'USER' ? 'items-end' : ''}`}>
                <div className={`p-3.5 rounded-2xl text-xs leading-relaxed ${msg.sender === 'USER' ? 'bg-indigo-600 text-white' : 'bg-slate-950/80 border border-slate-800 text-slate-200'}`}>
                  {msg.content}
                </div>

                {/* Citations */}
                {msg.citations && msg.citations.length > 0 && (
                  <div className="flex flex-wrap gap-1">
                    {msg.citations.map((cite, idx) => (
                      <span key={idx} className="px-2 py-0.5 bg-slate-950 border border-slate-800 text-[10px] text-slate-400 rounded-md">
                        Citation: {cite}
                      </span>
                    ))}
                  </div>
                )}

                {/* Predictive Recommendations */}
                {msg.recommendations && (
                  <div className="space-y-2 pt-1">
                    {msg.recommendations.map((rec, idx) => (
                      <div key={idx} className="p-3 bg-purple-500/10 border border-purple-500/20 rounded-xl space-y-1">
                        <div className="flex items-center justify-between text-xs">
                          <span className="font-bold text-white">{rec.title}</span>
                          <Badge variant="purple">{(rec.score * 100).toFixed(0)}% Confidence</Badge>
                        </div>
                        <p className="text-[11px] text-slate-300">{rec.rationale}</p>
                      </div>
                    ))}
                  </div>
                )}
              </div>
            </div>
          ))}
        </div>

        {/* Suggested Prompt Chips */}
        <div className="p-3 bg-slate-950/50 border-t border-slate-800/80 flex items-center gap-2 overflow-x-auto">
          {['Analyze room capacity', 'Find faculty substitute', 'GA Fitness Score'].map((promptText, idx) => (
            <button
              key={idx}
              onClick={() => handlePromptClick(promptText)}
              className="px-2.5 py-1 bg-slate-900 hover:bg-slate-800 text-indigo-300 border border-indigo-500/20 text-[11px] rounded-full shrink-0 transition-colors"
            >
              {promptText}
            </button>
          ))}
        </div>

        {/* Input Form */}
        <form onSubmit={handleSend} className="p-4 border-t border-slate-800 bg-slate-900 flex gap-2">
          <Input
            placeholder="Ask AI Copilot about schedule optimization..."
            value={inputPrompt}
            onChange={(e) => setInputPrompt(e.target.value)}
          />
          <Button type="submit" isLoading={isSending} leftIcon={<Send className="w-4 h-4" />}>
            Send
          </Button>
        </form>
      </div>
    </div>
  );
};
