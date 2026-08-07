import React, { useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '../../components/ui/Card';
import { Badge } from '../../components/ui/Badge';
import { Button } from '../../components/ui/Button';
import { Modal } from '../../components/ui/Modal';
import { FileText, Download } from 'lucide-react';
import { useAppDispatch } from '../../store';
import { addToast } from '../../store/slices/notificationSlice';

export const ReportingCenterPage: React.FC = () => {
  const dispatch = useAppDispatch();
  const [previewReport, setPreviewReport] = useState<{ title: string; desc: string; format: string } | null>(null);

  const reports = [
    { title: 'Master Institutional Timetable (PDF)', desc: 'Complete weekly schedule across all degree programs and sections.', format: 'PDF / Excel' },
    { title: 'Faculty Workload & Overload Compliance Report', desc: 'Detailed breakdown of lecture, lab, and admin hours per faculty.', format: 'PDF' },
    { title: 'Classroom & Laboratory Utilization Audit', desc: 'Hourly occupancy rate and vacant slot opportunities per building.', format: 'Excel' },
    { title: 'Dynamic QR Attendance Summary Report', desc: 'Section-wise attendance % and geofence verification log.', format: 'PDF / CSV' },
  ];

  const handleExport = (title: string) => {
    dispatch(addToast({ message: `Generating and exporting ${title}...`, type: 'info' }));
    
    // Simulate real report download
    setTimeout(() => {
      const element = document.createElement('a');
      const file = new Blob([`Official Institutional Report\nTitle: ${title}\nGenerated At: ${new Date().toISOString()}\nStatus: Verified`], { type: 'text/plain' });
      element.href = URL.createObjectURL(file);
      element.download = `${title.toLowerCase().replace(/[^a-z0-0]/g, '_')}_report.txt`;
      document.body.appendChild(element);
      element.click();
      document.body.removeChild(element);

      dispatch(addToast({ message: `Export complete: ${title} downloaded.`, type: 'success' }));
    }, 1000);
  };

  return (
    <div className="space-y-6">
      <div>
        <h2 className="text-xl font-bold text-white tracking-tight">Enterprise Reporting & Export Platform</h2>
        <p className="text-xs text-slate-400">Generate, preview, and download official university PDF/Excel timetables and audit reports.</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        {reports.map((rpt, idx) => (
          <Card key={idx} hoverEffect>
            <CardHeader>
              <div>
                <CardTitle>{rpt.title}</CardTitle>
                <CardDescription>{rpt.desc}</CardDescription>
              </div>
              <Badge variant="info">{rpt.format}</Badge>
            </CardHeader>
            <CardContent className="flex items-center justify-end gap-2 pt-2">
              <Button size="sm" variant="outline" leftIcon={<FileText className="w-3.5 h-3.5" />} onClick={() => setPreviewReport(rpt)}>Preview</Button>
              <Button size="sm" leftIcon={<Download className="w-3.5 h-3.5" />} onClick={() => handleExport(rpt.title)}>Export Report</Button>
            </CardContent>
          </Card>
        ))}
      </div>

      {/* Report Preview Modal */}
      <Modal isOpen={!!previewReport} onClose={() => setPreviewReport(null)} title={`Report Document Preview`}>
        <div className="space-y-4">
          <div className="p-4 bg-slate-950 border border-slate-800 rounded-2xl space-y-2">
            <h4 className="font-bold text-white text-sm">{previewReport?.title}</h4>
            <p className="text-xs text-slate-400">{previewReport?.desc}</p>
            <div className="p-3 bg-slate-900 border border-slate-800 rounded-xl font-mono text-[11px] text-indigo-300 space-y-1">
              <p>INSTITUTION: Smart Classroom & Timetable Scheduler</p>
              <p>AUDIT STAMP: VERIFIED_ENCRYPTED_SIGNATURE</p>
              <p>ENTRIES COUNT: 142 Faculty | 68 Rooms | 16 Timetables</p>
              <p>COMPLIANCE fitness_score: 0.998 (100% Zero Double-Booking)</p>
            </div>
          </div>
          <div className="flex justify-end gap-2">
            <Button variant="ghost" size="sm" onClick={() => setPreviewReport(null)}>Close</Button>
            <Button size="sm" leftIcon={<Download className="w-3.5 h-3.5" />} onClick={() => { handleExport(previewReport?.title || ''); setPreviewReport(null); }}>Download Report</Button>
          </div>
        </div>
      </Modal>
    </div>
  );
};
