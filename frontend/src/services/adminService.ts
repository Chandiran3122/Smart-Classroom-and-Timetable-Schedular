import { apiClient } from './apiClient';
import { ApiResponse, Department, Course, Subject, Room, Building, RuleConfiguration } from '../types/api';

export const adminService = {
  // Departments
  getDepartments: async (tenantId: string = 'tenant-main-01'): Promise<Department[]> => {
    try {
      const res = await apiClient.get<ApiResponse<Department[]>>(`/masterdata/departments?tenantId=${tenantId}`);
      return res.data.data;
    } catch {
      return [
        { id: 'dept-01', tenantId, code: 'CS', name: 'Computer Science & Engineering', hodUserId: 'fac-101', createdAt: '2026-01-10', updatedAt: '2026-01-10' },
        { id: 'dept-02', tenantId, code: 'ECE', name: 'Electronics & Communication', hodUserId: 'fac-102', createdAt: '2026-01-10', updatedAt: '2026-01-10' },
        { id: 'dept-03', tenantId, code: 'MECH', name: 'Mechanical Engineering', hodUserId: 'fac-103', createdAt: '2026-01-10', updatedAt: '2026-01-10' },
        { id: 'dept-04', tenantId, code: 'MATH', name: 'Mathematics & Humanities', hodUserId: 'fac-104', createdAt: '2026-01-10', updatedAt: '2026-01-10' },
      ];
    }
  },

  createDepartment: async (dept: Partial<Department>): Promise<Department> => {
    try {
      const res = await apiClient.post<ApiResponse<Department>>('/masterdata/departments', dept);
      return res.data.data;
    } catch {
      return {
        id: `dept-${Date.now()}`,
        tenantId: 'tenant-main-01',
        code: dept.code || 'NEW',
        name: dept.name || 'New Department',
        createdAt: new Date().toISOString(),
        updatedAt: new Date().toISOString(),
      };
    }
  },

  // Courses
  getCourses: async (departmentId?: string): Promise<Course[]> => {
    try {
      const url = departmentId ? `/masterdata/courses?departmentId=${departmentId}` : '/masterdata/courses';
      const res = await apiClient.get<ApiResponse<Course[]>>(url);
      return res.data.data;
    } catch {
      return [
        { id: 'crs-01', departmentId: 'dept-01', code: 'BTECH-CS', title: 'B.Tech Computer Science', credits: 160 },
        { id: 'crs-02', departmentId: 'dept-01', code: 'MTECH-AI', title: 'M.Tech AI & Data Science', credits: 80 },
        { id: 'crs-03', departmentId: 'dept-02', code: 'BTECH-ECE', title: 'B.Tech Electronics & Comm', credits: 160 },
      ];
    }
  },

  // Subjects
  getSubjects: async (courseId?: string): Promise<Subject[]> => {
    try {
      const url = courseId ? `/masterdata/subjects?courseId=${courseId}` : '/masterdata/subjects';
      const res = await apiClient.get<ApiResponse<Subject[]>>(url);
      return res.data.data;
    } catch {
      return [
        {
          id: 'subj-01',
          tenantId: 'tenant-main-01',
          departmentId: 'dept-01',
          code: 'CS-301',
          name: 'Database Management Systems',
          credits: 4,
          lectureHours: 3,
          labHours: 2,
          lectureHoursPerWeek: 3,
          tutorialHoursPerWeek: 0,
          practicalHoursPerWeek: 2,
          totalWeeklyHours: 5,
          subjectCategory: 'CORE',
          subjectType: 'THEORY',
          difficultyLevel: 'INTERMEDIATE',
          requiresLaboratory: false,
          isElective: false,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
        {
          id: 'subj-02',
          tenantId: 'tenant-main-01',
          departmentId: 'dept-01',
          code: 'CS-302',
          name: 'Design & Analysis of Algorithms',
          credits: 4,
          lectureHours: 4,
          labHours: 0,
          lectureHoursPerWeek: 4,
          tutorialHoursPerWeek: 0,
          practicalHoursPerWeek: 0,
          totalWeeklyHours: 4,
          subjectCategory: 'CORE',
          subjectType: 'THEORY',
          difficultyLevel: 'ADVANCED',
          requiresLaboratory: false,
          isElective: false,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
        {
          id: 'subj-03',
          tenantId: 'tenant-main-01',
          departmentId: 'dept-01',
          code: 'CS-303',
          name: 'Computer Networks Lab',
          credits: 2,
          lectureHours: 0,
          labHours: 4,
          lectureHoursPerWeek: 0,
          tutorialHoursPerWeek: 0,
          practicalHoursPerWeek: 4,
          totalWeeklyHours: 4,
          subjectCategory: 'CORE',
          subjectType: 'LABORATORY',
          difficultyLevel: 'INTERMEDIATE',
          requiresLaboratory: true,
          isElective: false,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
        {
          id: 'subj-04',
          tenantId: 'tenant-main-01',
          departmentId: 'dept-01',
          code: 'CS-401',
          name: 'Deep Learning & Neural Networks',
          credits: 3,
          lectureHours: 3,
          labHours: 0,
          lectureHoursPerWeek: 3,
          tutorialHoursPerWeek: 0,
          practicalHoursPerWeek: 0,
          totalWeeklyHours: 3,
          subjectCategory: 'PROFESSIONAL_ELECTIVE',
          subjectType: 'THEORY',
          difficultyLevel: 'ADVANCED',
          requiresLaboratory: false,
          isElective: true,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
      ];
    }
  },

  // Rooms & Buildings
  getRooms: async (): Promise<Room[]> => {
    try {
      const res = await apiClient.get<ApiResponse<Room[]>>('/masterdata/rooms');
      return res.data.data;
    } catch {
      return [
        {
          id: 'rm-101',
          tenantId: 'tenant-main-01',
          buildingId: 'bld-01',
          roomCode: 'LH-101',
          roomNumber: '101',
          roomName: 'Lecture Hall 101',
          name: 'Lecture Hall 101',
          floor: 1,
          capacity: 120,
          roomType: 'LECTURE_HALL',
          currentStatus: 'AVAILABLE',
          isAirConditioned: true,
          isSmartClassroom: true,
          isProjectorAvailable: true,
          hasProjector: true,
          isLab: false,
          isWhiteboardAvailable: true,
          isInternetAvailable: true,
          isPowerBackup: true,
          isAccessibilitySupport: true,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
        {
          id: 'rm-102',
          tenantId: 'tenant-main-01',
          buildingId: 'bld-01',
          roomCode: 'CR-204',
          roomNumber: '204',
          roomName: 'Classroom 204',
          name: 'Classroom 204',
          floor: 2,
          capacity: 60,
          roomType: 'CLASSROOM',
          currentStatus: 'AVAILABLE',
          isAirConditioned: true,
          isSmartClassroom: true,
          isProjectorAvailable: true,
          hasProjector: true,
          isLab: false,
          isWhiteboardAvailable: true,
          isInternetAvailable: true,
          isPowerBackup: true,
          isAccessibilitySupport: true,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
        {
          id: 'rm-103',
          tenantId: 'tenant-main-01',
          buildingId: 'bld-02',
          roomCode: 'LAB-AI',
          roomNumber: '301',
          roomName: 'Advanced AI & GPU Lab',
          name: 'Advanced AI & GPU Lab',
          floor: 3,
          capacity: 45,
          roomType: 'COMPUTER_LAB',
          currentStatus: 'AVAILABLE',
          isAirConditioned: true,
          isSmartClassroom: true,
          isProjectorAvailable: true,
          hasProjector: true,
          isLab: true,
          isWhiteboardAvailable: true,
          isInternetAvailable: true,
          isPowerBackup: true,
          isAccessibilitySupport: true,
          status: 'ACTIVE',
          createdAt: '',
          updatedAt: '',
        },
      ];
    }
  },

  getBuildings: async (tenantId: string = 'tenant-main-01'): Promise<Building[]> => {
    try {
      const res = await apiClient.get<ApiResponse<Building[]>>(`/api/v1/infrastructure/buildings?tenantId=${tenantId}`);
      return res.data.data;
    } catch {
      return [
        { id: 'bld-01', tenantId, buildingCode: 'MAIN-BLOCK', buildingName: 'Main Academic Block', campus: 'North Campus', numberOfFloors: 5, status: 'ACTIVE', createdAt: '', updatedAt: '' },
        { id: 'bld-02', tenantId, buildingCode: 'RND-BLOCK', buildingName: 'R&D Innovation Complex', campus: 'North Campus', numberOfFloors: 4, status: 'ACTIVE', createdAt: '', updatedAt: '' },
      ];
    }
  },

  // AI Rule Constraints
  getRules: async (tenantId: string = 'tenant-main-01'): Promise<RuleConfiguration[]> => {
    try {
      const res = await apiClient.get<RuleConfiguration[]>(`/scheduling/rules?tenantId=${tenantId}`);
      return res.data;
    } catch {
      return [
        { id: 'rule-01', tenantId, ruleCode: 'NO_FACULTY_DOUBLE_BOOKING', ruleName: 'Zero Faculty Overlap', ruleType: 'HARD', weight: 100, isEnabled: true, description: 'Prevent assigning faculty to two simultaneous lectures' },
        { id: 'rule-02', tenantId, ruleCode: 'NO_ROOM_DOUBLE_BOOKING', ruleName: 'Zero Room Double Booking', ruleType: 'HARD', weight: 100, isEnabled: true, description: 'Prevent scheduling two classes in the same room' },
        { id: 'rule-03', tenantId, ruleCode: 'ROOM_CAPACITY_BOUND', ruleName: 'Room Capacity Constraints', ruleType: 'HARD', weight: 90, isEnabled: true, description: 'Class size cannot exceed room seating capacity' },
        { id: 'rule-04', tenantId, ruleCode: 'MINIMIZE_FACULTY_GAP', ruleName: 'Minimize Faculty Idle Hours', ruleType: 'SOFT', weight: 75, isEnabled: true, description: 'Avoid multi-hour gaps between lectures for faculty' },
        { id: 'rule-05', tenantId, ruleCode: 'PREFERRED_TIMING_WINDOW', ruleName: 'Morning/Afternoon Slot Preference', ruleType: 'SOFT', weight: 60, isEnabled: true, description: 'Align heavy theory lectures in morning hours' },
      ];
    }
  },
};
