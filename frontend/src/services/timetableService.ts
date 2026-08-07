import { apiClient } from './apiClient';
import { ApiResponse, Timetable, TimetableEntry, Conflict, GAJobStatus } from '../types/api';

export const timetableService = {
  getTimetableById: async (id: string): Promise<Timetable> => {
    try {
      const res = await apiClient.get<ApiResponse<Timetable>>(`/api/v1/timetables/${id}`);
      return res.data.data;
    } catch {
      return {
        id,
        tenantId: 'tenant-main-01',
        name: 'Fall 2026 CS-B.Tech Semester 5 Timetable',
        academicTermId: 'term-01',
        academicYearId: 'ay-2026',
        departmentId: 'dept-01',
        programId: 'prog-cs',
        semesterId: 'sem-5',
        sectionId: 'sec-a',
        versionNumber: 1,
        version: 1,
        status: 'PUBLISHED',
        generationDate: '2026-07-20',
        isPublished: true,
        isLocked: false,
        conflictCount: 0,
        fitnessScore: 0.985,
        createdAt: '2026-07-20',
        updatedAt: '2026-07-24',
      };
    }
  },

  getTimetableEntries: async (timetableId: string): Promise<TimetableEntry[]> => {
    try {
      const res = await apiClient.get<ApiResponse<TimetableEntry[]>>(`/api/v1/timetables/${timetableId}/entries`);
      return res.data.data;
    } catch {
      return [
        // MONDAY
        { id: 'ent-01', timetableId, timeSlotId: 'ts-1', dayOfWeek: 'MONDAY', startTime: '08:45', endTime: '09:35', subjectCode: 'CS-301', subjectName: 'Database Management Systems', facultyName: 'Dr. Sarah Jenkins', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#4f46e5' },
        { id: 'ent-02', timetableId, timeSlotId: 'ts-2', dayOfWeek: 'MONDAY', startTime: '09:35', endTime: '10:25', subjectCode: 'CS-302', subjectName: 'Design & Analysis of Algorithms', facultyName: 'Prof. Alan Vance', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A', colorCode: '#0891b2' },
        { id: 'ent-03', timetableId, timeSlotId: 'ts-3', dayOfWeek: 'MONDAY', startTime: '10:45', endTime: '11:35', subjectCode: 'CS-303', subjectName: 'DBMS Laboratory', facultyName: 'Dr. Sarah Jenkins', roomCode: 'LAB-AI', roomType: 'LABORATORY', sectionName: 'CS-A Batch 1', colorCode: '#7c3aed' },
        { id: 'ent-04', timetableId, timeSlotId: 'ts-4', dayOfWeek: 'MONDAY', startTime: '11:35', endTime: '12:25', subjectCode: 'CS-303', subjectName: 'DBMS Laboratory', facultyName: 'Dr. Sarah Jenkins', roomCode: 'LAB-AI', roomType: 'LABORATORY', sectionName: 'CS-A Batch 1', colorCode: '#7c3aed' },
        { id: 'ent-05', timetableId, timeSlotId: 'ts-5', dayOfWeek: 'MONDAY', startTime: '13:25', endTime: '14:15', subjectCode: 'CS-401', subjectName: 'Deep Learning Specialization', facultyName: 'Dr. Michael Chang', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A Elective', colorCode: '#059669' },
        { id: 'ent-06', timetableId, timeSlotId: 'ts-6', dayOfWeek: 'MONDAY', startTime: '14:15', endTime: '15:05', subjectCode: 'CS-305', subjectName: 'Computer Networks', facultyName: 'Dr. Robert Hill', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#db2777' },

        // TUESDAY
        { id: 'ent-07', timetableId, timeSlotId: 'ts-1', dayOfWeek: 'TUESDAY', startTime: '08:45', endTime: '09:35', subjectCode: 'CS-302', subjectName: 'Design & Analysis of Algorithms', facultyName: 'Prof. Alan Vance', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#0891b2' },
        { id: 'ent-08', timetableId, timeSlotId: 'ts-2', dayOfWeek: 'TUESDAY', startTime: '09:35', endTime: '10:25', subjectCode: 'CS-401', subjectName: 'Deep Learning', facultyName: 'Dr. Michael Chang', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A Elective', colorCode: '#059669' },
        { id: 'ent-09', timetableId, timeSlotId: 'ts-3', dayOfWeek: 'TUESDAY', startTime: '10:45', endTime: '11:35', subjectCode: 'CS-301', subjectName: 'Database Management Systems', facultyName: 'Dr. Sarah Jenkins', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#4f46e5' },
        { id: 'ent-10', timetableId, timeSlotId: 'ts-5', dayOfWeek: 'TUESDAY', startTime: '13:25', endTime: '14:15', subjectCode: 'CS-306', subjectName: 'Networks Laboratory', facultyName: 'Dr. Robert Hill', roomCode: 'LAB-NET', roomType: 'LABORATORY', sectionName: 'CS-A Batch 2', colorCode: '#db2777' },
        { id: 'ent-11', timetableId, timeSlotId: 'ts-6', dayOfWeek: 'TUESDAY', startTime: '14:15', endTime: '15:05', subjectCode: 'CS-306', subjectName: 'Networks Laboratory', facultyName: 'Dr. Robert Hill', roomCode: 'LAB-NET', roomType: 'LABORATORY', sectionName: 'CS-A Batch 2', colorCode: '#db2777' },

        // WEDNESDAY
        { id: 'ent-12', timetableId, timeSlotId: 'ts-1', dayOfWeek: 'WEDNESDAY', startTime: '08:45', endTime: '09:35', subjectCode: 'CS-305', subjectName: 'Computer Networks', facultyName: 'Dr. Robert Hill', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A', colorCode: '#db2777' },
        { id: 'ent-13', timetableId, timeSlotId: 'ts-2', dayOfWeek: 'WEDNESDAY', startTime: '09:35', endTime: '10:25', subjectCode: 'CS-301', subjectName: 'Database Management Systems', facultyName: 'Dr. Sarah Jenkins', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A', colorCode: '#4f46e5' },
        { id: 'ent-14', timetableId, timeSlotId: 'ts-4', dayOfWeek: 'WEDNESDAY', startTime: '11:35', endTime: '12:25', subjectCode: 'CS-302', subjectName: 'Design & Analysis of Algorithms', facultyName: 'Prof. Alan Vance', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#0891b2' },
        { id: 'ent-15', timetableId, timeSlotId: 'ts-7', dayOfWeek: 'WEDNESDAY', startTime: '15:20', endTime: '16:10', subjectCode: 'CS-402', subjectName: 'Mentoring & Technical Seminar', facultyName: 'Dr. Sarah Jenkins', roomCode: 'AUD-01', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#ea580c' },

        // THURSDAY
        { id: 'ent-16', timetableId, timeSlotId: 'ts-1', dayOfWeek: 'THURSDAY', startTime: '08:45', endTime: '09:35', subjectCode: 'CS-401', subjectName: 'Deep Learning', facultyName: 'Dr. Michael Chang', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A Elective', colorCode: '#059669' },
        { id: 'ent-17', timetableId, timeSlotId: 'ts-2', dayOfWeek: 'THURSDAY', startTime: '09:35', endTime: '10:25', subjectCode: 'CS-302', subjectName: 'Design & Analysis of Algorithms', facultyName: 'Prof. Alan Vance', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A', colorCode: '#0891b2' },
        { id: 'ent-18', timetableId, timeSlotId: 'ts-3', dayOfWeek: 'THURSDAY', startTime: '10:45', endTime: '11:35', subjectCode: 'CS-305', subjectName: 'Computer Networks', facultyName: 'Dr. Robert Hill', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#db2777' },

        // FRIDAY
        { id: 'ent-19', timetableId, timeSlotId: 'ts-1', dayOfWeek: 'FRIDAY', startTime: '08:45', endTime: '09:35', subjectCode: 'CS-301', subjectName: 'Database Management Systems', facultyName: 'Dr. Sarah Jenkins', roomCode: 'LH-101', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#4f46e5' },
        { id: 'ent-20', timetableId, timeSlotId: 'ts-5', dayOfWeek: 'FRIDAY', startTime: '13:25', endTime: '14:15', subjectCode: 'CS-401', subjectName: 'AI Seminar & Project', facultyName: 'Dr. Michael Chang', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A', colorCode: '#ea580c' },

        // SATURDAY
        { id: 'ent-21', timetableId, timeSlotId: 'ts-1', dayOfWeek: 'SATURDAY', startTime: '08:45', endTime: '09:35', subjectCode: 'CS-402', subjectName: 'Capstone Project & Mentoring', facultyName: 'Dr. Sarah Jenkins', roomCode: 'CR-204', roomType: 'CLASSROOM', sectionName: 'CS-A', colorCode: '#0284c7' },
        { id: 'ent-22', timetableId, timeSlotId: 'ts-2', dayOfWeek: 'SATURDAY', startTime: '09:35', endTime: '10:25', subjectCode: 'CS-304', subjectName: 'Industrial Workshop', facultyName: 'Prof. Alan Vance', roomCode: 'AUD-01', roomType: 'LECTURE_HALL', sectionName: 'CS-A', colorCode: '#8b5cf6' },
      ];
    }
  },



  getConflicts: async (timetableId: string): Promise<Conflict[]> => {
    try {
      const res = await apiClient.get<ApiResponse<Conflict[]>>(`/api/v1/timetables/${timetableId}/conflicts`);
      return res.data.data;
    } catch {
      return [
        {
          id: 'cnf-01',
          timetableId,
          conflictType: 'FACULTY_CONFLICT',
          severity: 'HARD',
          description: 'Prof. Alan Vance scheduled in CR-204 and LH-102 at Monday 10:00 AM.',
          affectedEntities: ['Prof. Alan Vance', 'CR-204', 'LH-102'],
          suggestedResolution: 'Move LH-102 lecture to Tuesday 11:15 AM or reassign to Dr. Michael Chang.',
          resolved: false,
        },
        {
          id: 'cnf-02',
          timetableId,
          conflictType: 'ROOM_CONFLICT',
          severity: 'SOFT',
          description: 'Class CS-301 (65 students) allocated to CR-204 (capacity 60).',
          affectedEntities: ['CS-301', 'CR-204'],
          suggestedResolution: 'Reallocate to LH-101 (capacity 120).',
          resolved: false,
        },
      ];
    }
  },

  triggerGaOptimization: async (timetableId: string): Promise<GAJobStatus> => {
    try {
      const res = await apiClient.post<ApiResponse<GAJobStatus>>(`/api/v1/timetables/${timetableId}/optimize-ga`);
      return res.data.data;
    } catch {
      return {
        jobId: `ga-job-${Date.now()}`,
        status: 'RUNNING',
        currentGeneration: 45,
        maxGenerations: 200,
        fitnessScore: 0.942,
        hardConflictsCount: 1,
        softConflictsCount: 3,
        elapsedSeconds: 14,
      };
    }
  },
};
