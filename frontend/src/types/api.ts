// Enterprise API Type Definitions for AI Smart Classroom & Timetable Scheduler

export interface ApiResponse<T> {
  status: 'SUCCESS' | 'ERROR' | 'WARN';
  message: string;
  data: T;
  timestamp: string;
  requestId: string;
  errors?: ApiErrorDetail[];
}

export interface ApiErrorDetail {
  field: string;
  code: string;
  message: string;
}

export interface LoginResponse {
  token: string;
  tokenType: string;
  userId: string;
  tenantId: string;
  email: string;
  firstName: string;
  lastName: string;
  department?: string;
  roles: string[];
}


export interface UserSummaryDto {
  id: string;
  tenantId: string;
  email: string;
  firstName: string;
  lastName: string;
  phone?: string;
  avatarUrl?: string;
  roles: string[];
}

export interface Department {
  id: string;
  tenantId: string;
  code: string;
  name: string;
  hodUserId?: string;
  createdAt: string;
  updatedAt: string;
}

export interface Course {
  id: string;
  departmentId: string;
  code: string;
  title: string;
  credits: number;
}

export interface LegacyCourseSubject {
  id: string;
  courseId: string;
  code: string;
  name: string;
  subjectType: 'THEORY' | 'PRACTICAL' | 'TUTORIAL';
  weeklyLectureHours: number;
  weeklyLabHours: number;
  requiredRoomType: string;
}

export interface RuleConfiguration {
  id: string;
  tenantId: string;
  ruleCode: string;
  ruleName: string;
  ruleType: 'HARD' | 'SOFT';
  weight: number;
  isEnabled: boolean;
  description?: string;
}

export interface AcademicTerm {
  id: string;
  tenantId: string;
  academicYearId: string;
  academicYearName?: string;
  code: string;
  name: string;
  startDate: string;
  endDate: string;
  termType: 'ODD' | 'EVEN' | 'SUMMER';
  isCurrent: boolean;
  status: 'ACTIVE' | 'INACTIVE' | 'ARCHIVED';
  description?: string;
}

export interface Semester {
  id: string;
  tenantId: string;
  programId: string;
  programName?: string;
  academicTermId: string;
  academicTermName?: string;
  semesterNumber: number;
  name: string;
  duration: number;
  startDate: string;
  endDate: string;
  maxCredits: number;
  minCredits: number;
  status: 'ACTIVE' | 'INACTIVE' | 'ARCHIVED';
  displayOrder: number;
  description?: string;
}

export interface Section {
  id: string;
  tenantId: string;
  departmentId: string;
  departmentName?: string;
  programId: string;
  programName?: string;
  semesterId: string;
  semesterName?: string;
  academicYearId?: string;
  code: string;
  name: string;
  maxCapacity: number;
  currentCapacity: number;
  status: 'ACTIVE' | 'INACTIVE' | 'ARCHIVED';
  description?: string;
}

export interface Batch {
  id: string;
  tenantId: string;
  departmentId: string;
  departmentName?: string;
  programId: string;
  programName?: string;
  semesterId?: string;
  sectionId?: string;
  code: string;
  name: string;
  admissionYear: number;
  graduationYear: number;
  currentStrength: number;
  maxStrength: number;
  status: 'ACTIVE' | 'INACTIVE' | 'ARCHIVED';
  description?: string;
}

export type SubjectType = 'THEORY' | 'LABORATORY' | 'THEORY_LAB' | 'PROJECT' | 'INTERNSHIP' | 'MINI_PROJECT' | 'SEMINAR' | 'WORKSHOP' | 'CAPSTONE';
export type SubjectCategory = 'CORE' | 'PROFESSIONAL_CORE' | 'PROFESSIONAL_ELECTIVE' | 'OPEN_ELECTIVE' | 'HUMANITIES' | 'SCIENCE' | 'MATHEMATICS' | 'SKILL_ENHANCEMENT' | 'VALUE_ADDED' | 'AUDIT' | 'ABILITY_ENHANCEMENT' | 'MANDATORY' | 'CUSTOM';
export type DifficultyLevel = 'INTRODUCTORY' | 'INTERMEDIATE' | 'ADVANCED' | 'EXPERT';
export type PrerequisiteType = 'PREREQUISITE' | 'COREQUISITE';
export type ElectiveType = 'PROFESSIONAL_ELECTIVE' | 'OPEN_ELECTIVE' | 'DEPARTMENT_ELECTIVE' | 'INSTITUTION_ELECTIVE' | 'CLUSTER_ELECTIVE';

export interface Subject {
  id: string;
  tenantId: string;
  departmentId: string;
  departmentName?: string;
  programId?: string;
  programName?: string;
  semesterId?: string;
  semesterName?: string;
  academicTermId?: string;
  code: string;
  name: string;
  shortName?: string;
  description?: string;
  credits: number;
  lectureHoursPerWeek: number;
  tutorialHoursPerWeek: number;
  practicalHoursPerWeek: number;
  totalWeeklyHours: number;
  subjectCategory: SubjectCategory;
  subjectType: SubjectType;
  difficultyLevel: DifficultyLevel;
  requiresLaboratory: boolean;
  equipmentTagsJson?: string;
  status: 'ACTIVE' | 'INACTIVE' | 'ARCHIVED';
  lectureHours?: number;
  labHours?: number;
  isElective?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

export interface EvaluationScheme {
  internalAssessment: number;
  assignment: number;
  quiz: number;
  labPractical: number;
  project: number;
  seminar: number;
  endSemesterExam: number;
  passingMarks: number;
}

export interface CurriculumSubject {
  id: string;
  curriculumId: string;
  semesterId: string;
  semesterName?: string;
  semesterNumber: number;
  subjectId: string;
  subjectCode: string;
  subjectName: string;
  credits: number;
  lectureHours: number;
  tutorialHours: number;
  practicalHours: number;
  isMandatory: boolean;
  evaluationScheme?: EvaluationScheme;
}

export interface Curriculum {
  id: string;
  tenantId: string;
  departmentId: string;
  departmentName?: string;
  programId: string;
  programName?: string;
  code: string;
  name: string;
  academicRegulation: string;
  academicYearId?: string;
  effectiveFrom: string;
  effectiveTo?: string;
  totalCredits: number;
  status: 'DRAFT' | 'ACTIVE' | 'DEPRECATED' | 'ARCHIVED';
  versionNumber: number;
  description?: string;
  subjects?: CurriculumSubject[];
}

export interface ElectiveGroup {
  id: string;
  tenantId: string;
  curriculumId: string;
  curriculumName?: string;
  semesterId: string;
  semesterName?: string;
  code: string;
  name: string;
  electiveType: ElectiveType;
  minimumSelection: number;
  maximumSelection: number;
  totalCredits: number;
  description?: string;
  status: 'ACTIVE' | 'INACTIVE' | 'ARCHIVED';
  subjects?: Subject[];
}

export interface Prerequisite {
  id: string;
  tenantId: string;
  subjectId: string;
  subjectCode: string;
  subjectName: string;
  prerequisiteSubjectId: string;
  prerequisiteSubjectCode: string;
  prerequisiteSubjectName: string;
  prerequisiteType: PrerequisiteType;
  minimumGrade: string;
  isMandatory: boolean;
  description?: string;
}

export type Designation = 'PROFESSOR' | 'ASSOCIATE_PROFESSOR' | 'ASSISTANT_PROFESSOR' | 'SENIOR_LECTURER' | 'LECTURER' | 'VISITING_PROFESSOR' | 'ADJUNCT_FACULTY' | 'TEACHING_ASSISTANT' | 'LAB_INSTRUCTOR' | 'EMERITUS_PROFESSOR';
export type EmploymentType = 'FULL_TIME' | 'PART_TIME' | 'CONTRACT' | 'ADJUNCT' | 'GUEST_LECTURER' | 'PROBATIONARY';
export type EmploymentStatus = 'ACTIVE' | 'ON_LEAVE' | 'SABBATICAL' | 'SUSPENDED' | 'TERMINATED' | 'RETIRED';
export type QualificationType = 'BACHELOR' | 'MASTER' | 'MPHIL' | 'PHD' | 'POST_DOC' | 'INDUSTRY_CERTIFICATION' | 'TEACHING_CERTIFICATION' | 'RESEARCH_PUBLICATION' | 'PROFESSIONAL_MEMBERSHIP';
export type TeachingPriority = 'PRIMARY' | 'SECONDARY' | 'PREFERRED' | 'EMERGENCY_ONLY';
export type AvailabilityType = 'AVAILABLE' | 'UNAVAILABLE' | 'PREFERRED' | 'BLOCKED' | 'LEAVE';

export interface Faculty {
  id: string;
  tenantId: string;
  employeeCode: string;
  fullName: string;
  gender?: string;
  dateOfBirth?: string;
  email: string;
  phoneNumber?: string;
  designation: Designation;
  employmentType: EmploymentType;
  departmentId: string;
  departmentName?: string;
  institutionName?: string;
  dateOfJoining?: string;
  experienceYears?: number;
  highestQualification?: string;
  specialization?: string;
  researchArea?: string;
  officeRoom?: string;
  officeExtension?: string;
  officeHoursJson?: string;
  employmentStatus: EmploymentStatus;
  profilePhotoUrl?: string;
  biography?: string;
}

export interface FacultyQualification {
  id: string;
  tenantId: string;
  facultyId: string;
  qualificationType: QualificationType;
  degreeName: string;
  institutionName: string;
  yearOfPassing: number;
  specialization?: string;
  gradeOrGpa?: string;
  documentUrl?: string;
}

export interface FacultySubjectEligibility {
  id: string;
  tenantId: string;
  facultyId: string;
  facultyName?: string;
  subjectId: string;
  subjectCode?: string;
  subjectName?: string;
  teachingPriority: TeachingPriority;
  isQualified: boolean;
  minQualificationMet: boolean;
  maxTeachingHoursPerWeek: number;
}

export interface FacultyAvailability {
  id: string;
  tenantId: string;
  facultyId: string;
  dayOfWeek: string;
  startTime: string;
  endTime: string;
  availabilityType: AvailabilityType;
  isRecurring: boolean;
  specificDate?: string;
}

export interface FacultyPreference {
  id: string;
  tenantId: string;
  facultyId: string;
  preferredShift: 'MORNING' | 'AFTERNOON' | 'EVENING' | 'FLEXIBLE';
  maxConsecutiveClasses: number;
  maxDailyClasses: number;
  maxContinuousHours: number;
  preferredBreakTimeJson?: string;
  preferredClassroomTypesJson?: string;
  preferredLaboratoryTypesJson?: string;
}

export interface FacultyWorkload {
  id: string;
  tenantId: string;
  facultyId: string;
  facultyName?: string;
  academicTermId?: string;
  maxWeeklyHours: number;
  minWeeklyHours: number;
  lectureHours: number;
  labHours: number;
  tutorialHours: number;
  adminHours: number;
  researchHours: number;
  mentoringHours: number;
  currentAssignedHours: number;
  remainingCapacity: number;
  isOverloaded: boolean;
}

export interface FacultyMentorship {
  id: string;
  tenantId: string;
  facultyId: string;
  facultyName?: string;
  batchId?: string;
  sectionId?: string;
  maxMentees: number;
  currentMentees: number;
  status: string;
}

export type StudentStatus = 'ADMITTED' | 'ACTIVE' | 'PROMOTED' | 'SUSPENDED' | 'WITHDRAWN' | 'TRANSFERRED' | 'ALUMNI' | 'GRADUATED';
export type EnrollmentStatus = 'ADMITTED' | 'ENROLLED' | 'PROMOTED' | 'WITHDRAWN' | 'TRANSFERRED' | 'REPEAT_SEMESTER' | 'GRADUATED';
export type AcademicStanding = 'GOOD_STANDING' | 'ACADEMIC_PROBATION' | 'HONORS' | 'DEANS_LIST' | 'SUSPENDED';

export interface Student {
  id: string;
  tenantId: string;
  universityRegistrationNumber: string;
  rollNumber: string;
  admissionNumber: string;
  fullName: string;
  gender?: string;
  dateOfBirth?: string;
  bloodGroup?: string;
  nationality?: string;
  category?: string;
  email: string;
  phoneNumber?: string;
  guardianName?: string;
  guardianContact?: string;
  emergencyContact?: string;
  permanentAddress?: string;
  communicationAddress?: string;
  admissionDate: string;
  currentAcademicYearId?: string;
  departmentId: string;
  departmentName?: string;
  programId: string;
  programName?: string;
  semesterId?: string;
  semesterName?: string;
  sectionId?: string;
  sectionName?: string;
  batchId?: string;
  batchName?: string;
  mentorFacultyId?: string;
  mentorFacultyName?: string;
  currentStatus: StudentStatus;
  profilePhotoUrl?: string;
  cgpa: number;
  earnedCredits: number;
  academicStanding: AcademicStanding;
}

export interface StudentEnrollment {
  id: string;
  tenantId: string;
  studentId: string;
  studentName?: string;
  programId: string;
  programName?: string;
  semesterId: string;
  semesterName?: string;
  sectionId?: string;
  sectionName?: string;
  batchId?: string;
  batchName?: string;
  academicYearId: string;
  enrollmentDate: string;
  enrollmentStatus: EnrollmentStatus;
  registeredCredits: number;
  completedCredits: number;
  gpa: number;
  remarks?: string;
}

export interface StudentElectiveRegistration {
  id: string;
  tenantId: string;
  studentId: string;
  studentName?: string;
  curriculumId: string;
  electiveGroupId: string;
  electiveGroupName?: string;
  subjectId: string;
  subjectCode?: string;
  subjectName?: string;
  preferencePriority: number;
  registrationStatus: string;
  remarks?: string;
}

export interface StudentMentorAssignment {
  id: string;
  tenantId: string;
  studentId: string;
  studentName?: string;
  facultyId: string;
  facultyName?: string;
  assignedDate: string;
  status: string;
  remarks?: string;
}

export type RoomType = 'LECTURE_HALL' | 'CLASSROOM' | 'COMPUTER_LAB' | 'ELECTRONICS_LAB' | 'MECHANICAL_LAB' | 'PHYSICS_LAB' | 'CHEMISTRY_LAB' | 'SEMINAR_HALL' | 'AUDITORIUM' | 'CONFERENCE_ROOM' | 'LIBRARY' | 'EXAMINATION_HALL' | 'CUSTOM';
export type RoomStatus = 'AVAILABLE' | 'OCCUPIED' | 'UNDER_MAINTENANCE' | 'RESERVED' | 'BLOCKED' | 'INACTIVE';
export type EquipmentCategory = 'PROJECTOR' | 'COMPUTER' | 'PRINTER' | 'SMART_BOARD' | 'LABORATORY_EQUIPMENT' | 'NETWORKING_DEVICE' | 'FURNITURE' | 'OTHER';
export type EquipmentStatus = 'OPERATIONAL' | 'UNDER_REPAIR' | 'DAMAGED' | 'DECOMMISSIONED' | 'STANDBY';

export interface Building {
  id: string;
  tenantId: string;
  buildingCode: string;
  buildingName: string;
  campus: string;
  address?: string;
  numberOfFloors: number;
  description?: string;
  status: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface Room {
  id: string;
  tenantId: string;
  buildingId: string;
  buildingName?: string;
  roomCode: string;
  roomNumber: string;
  roomName?: string;
  name?: string;
  floor: number;
  roomType: RoomType;
  departmentId?: string;
  departmentName?: string;
  capacity: number;
  currentStatus: RoomStatus;
  isAirConditioned: boolean;
  isSmartClassroom: boolean;
  isProjectorAvailable: boolean;
  hasProjector?: boolean;
  isLab?: boolean;
  isWhiteboardAvailable: boolean;
  isInternetAvailable: boolean;
  isPowerBackup: boolean;
  isAccessibilitySupport: boolean;
  description?: string;
  status?: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface Laboratory {
  id: string;
  tenantId: string;
  laboratoryCode: string;
  laboratoryName: string;
  laboratoryType: RoomType;
  departmentId: string;
  departmentName?: string;
  buildingId: string;
  buildingName?: string;
  roomId: string;
  roomCode?: string;
  capacity: number;
  supervisorFacultyId?: string;
  supervisorFacultyName?: string;
  safetyLevel: string;
  operatingHours?: string;
  status: string;
}

export interface Equipment {
  id: string;
  tenantId: string;
  assetNumber: string;
  serialNumber?: string;
  name: string;
  category: EquipmentCategory;
  purchaseDate?: string;
  warrantyExpiryDate?: string;
  lastMaintenanceDate?: string;
  assignedRoomId?: string;
  assignedRoomCode?: string;
  equipmentStatus: EquipmentStatus;
  remarks?: string;
}

export interface RoomAvailability {
  id: string;
  tenantId: string;
  roomId: string;
  roomCode?: string;
  dayOfWeek: string;
  startTime: string;
  endTime: string;
  slotType: string;
  isRecurring: boolean;
  remarks?: string;
}

export interface RoomMaintenance {
  id: string;
  tenantId: string;
  roomId: string;
  roomCode?: string;
  title: string;
  description?: string;
  startTime: string;
  endTime: string;
  maintenanceStatus: string;
  priority: string;
}

export interface SubjectRoomRequirement {
  id: string;
  tenantId: string;
  subjectId: string;
  subjectCode?: string;
  subjectName?: string;
  requiredRoomType: RoomType;
  requiresLaboratory: boolean;
  requiredEquipmentCategory?: EquipmentCategory;
  minSeatingCapacity: number;
}

// ========================================================
// Phase 13 – Timetable Engine Foundation
// ========================================================

export type TimetableStatus = 'DRAFT' | 'GENERATING' | 'VALIDATED' | 'PUBLISHED' | 'ARCHIVED';
export type EntryType = 'LECTURE' | 'LAB' | 'TUTORIAL' | 'SEMINAR' | 'PROJECT' | 'EXAM' | 'WORKSHOP';
export type ConflictType = 'FACULTY_CONFLICT' | 'ROOM_CONFLICT' | 'STUDENT_CONFLICT' | 'SECTION_CONFLICT' | 'BATCH_CONFLICT' | 'SUBJECT_CONFLICT' | 'EQUIPMENT_CONFLICT';
export type ConstraintSeverity = 'HARD' | 'SOFT';

export interface TimeSlot {
  id: string;
  tenantId: string;
  slotNumber: number;
  startTime: string;
  endTime: string;
  durationMinutes: number;
  workingDay: string;
  isBreakSlot: boolean;
  isLunchSlot: boolean;
  status: string;
}

export interface Timetable {
  id: string;
  tenantId: string;
  academicYearId: string;
  academicTermId: string;
  departmentId: string;
  programId: string;
  semesterId: string;
  sectionId?: string;
  batchId?: string;
  versionNumber: number;
  version?: number;
  name?: string;
  status: TimetableStatus;
  generationDate: string;
  generatedBy?: string;
  isPublished: boolean;
  isLocked: boolean;
  conflictCount?: number;
  fitnessScore?: number;
  description?: string;
  createdAt: string;
  updatedAt: string;
}

export interface TimetableEntry {
  id: string;
  timetableId: string;
  dayOfWeek: string;
  timeSlotId: string;
  startTime?: string;
  endTime?: string;
  subjectId?: string;
  subjectCode?: string;
  subjectName?: string;
  facultyId?: string;
  facultyName?: string;
  sectionId?: string;
  sectionName?: string;
  batchId?: string;
  batchCode?: string;
  roomId?: string;
  roomCode?: string;
  roomType?: string;
  laboratoryId?: string;
  laboratoryCode?: string;
  durationMinutes?: number;
  entryType?: EntryType;
  priority?: number;
  colorCode?: string;
}

export interface TimetableConflict {
  id: string;
  timetableId: string;
  conflictType: ConflictType | string;
  severity: ConstraintSeverity | string;
  description: string;
  penaltyScore?: number;
  entityIds?: string[];
  affectedEntities?: string[];
  suggestedResolution?: string;
  resolved?: boolean;
  detectedAt?: string;
}

export type Conflict = TimetableConflict;

export interface GAJobStatus {
  jobId: string;
  status: 'QUEUED' | 'RUNNING' | 'COMPLETED' | 'FAILED' | 'CANCELLED';
  currentGeneration: number;
  maxGenerations: number;
  fitnessScore: number;
  hardConflictsCount: number;
  softConflictsCount: number;
  elapsedSeconds: number;
}

export interface ValidationResult {
  timetableId: string;
  isValid: boolean;
  hardViolationCount: number;
  softPenaltyScore: number;
  hardViolationMessages: string[];
  softViolationMessages: string[];
  summary: string;
}

// ========================================================
// Phase 14.1 – AI Genetic Algorithm Scheduler
// ========================================================

export type JobStatus = 'QUEUED' | 'RUNNING' | 'COMPLETED' | 'FAILED' | 'CANCELLED';

export interface GaScheduleJobRequest {
  timetableId: string;
  populationSize?: number;
  maxGenerations?: number;
  crossoverRate?: number;
  mutationRate?: number;
  eliteCount?: number;
}

export interface GaScheduleJobResponse {
  id: string;
  tenantId: string;
  timetableId: string;
  jobStatus: JobStatus;
  populationSize: number;
  maxGenerations: number;
  crossoverRate: number;
  mutationRate: number;
  eliteCount: number;
  currentGeneration: number;
  bestFitness?: number;
  hardViolations?: number;
  softPenalty?: number;
  isConverged: boolean;
  startedAt?: string;
  completedAt?: string;
  errorMessage?: string;
}

// ========================================================
// Phase 14.3 – Genetic Algorithm Fitness & Optimization
// ========================================================

export interface FitnessReportResponse {
  chromosomeId: string;
  overallFitnessScore: number;
  hardPenaltyScore: number;
  softPenaltyScore: number;
  rewardScore: number;
  isFeasible: boolean;
}

export interface ConstraintReportResponse {
  hardViolationCount: number;
  softPenaltyTotal: number;
  constraintSatisfactionPercentage: number;
  violationDetails?: string[];
  rewardDetails?: string[];
}

export interface OptimizationProgressResponse {
  jobId: string;
  timetableId: string;
  status: JobStatus;
  currentGeneration: number;
  maxGenerations: number;
  bestFitness: number;
  avgFitness: number;
  minHardViolations: number;
  feasibleCount: number;
  diversityScore: number;
  elapsedTimeMs: number;
}

export interface OptimizationResultResponse {
  jobId: string;
  timetableId: string;
  isFeasible: boolean;
  finalBestFitness: number;
  totalGenerationsExecuted: number;
  terminationReason: string;
  totalDurationMs: number;
  fitnessReport: FitnessReportResponse;
  constraintReport: ConstraintReportResponse;
  generationFitnessTrend: number[];
}

export interface TimetableGenerationResponse {
  timetable: Timetable;
  entries: TimetableEntry[];
  fitnessReport: FitnessReportResponse;
  statusMessage: string;
}

// ========================================================
// Phase 15 – Enterprise Conflict Management & Auto-Repair
// ========================================================

export type ConflictCategoryType = 
  | 'FACULTY_SIMULTANEOUS' 
  | 'STUDENT_SECTION_OVERLAP' 
  | 'ROOM_DOUBLE_BOOKING' 
  | 'LABORATORY_DOUBLE_BOOKING' 
  | 'FACULTY_AVAILABILITY' 
  | 'ROOM_AVAILABILITY' 
  | 'CAPACITY_EXCEEDED' 
  | 'EQUIPMENT_UNAVAILABLE' 
  | 'HOLIDAY_VIOLATION' 
  | 'WORKING_HOURS_VIOLATION' 
  | 'DEPARTMENT_RULE_VIOLATION' 
  | 'DUPLICATE_ENTRY';

export type ConflictSeverityLevel = 'CRITICAL' | 'HIGH' | 'MEDIUM' | 'LOW' | 'INFORMATIONAL';
export type RepairActionType = 'ROOM_REASSIGNMENT' | 'FACULTY_REASSIGNMENT' | 'TIME_SLOT_SWAP' | 'LABORATORY_SWAP' | 'SECTION_ADJUSTMENT' | 'BATCH_ADJUSTMENT' | 'ALTERNATIVE_SLOT_SEARCH' | 'PARTIAL_REGENERATION';

export interface ConflictDetailsDto {
  conflictId: string;
  timetableId: string;
  category: ConflictCategoryType;
  severity: ConflictSeverityLevel;
  code: string;
  description: string;
  affectedEntityIds: string[];
  dayOfWeek?: string;
  timeSlotId?: string;
  suggestedFixes?: RepairActionType[];
}

export interface ConflictResponseDto {
  timetableId: string;
  isClean: boolean;
  totalConflictsCount: number;
  criticalCount: number;
  highCount: number;
  mediumCount: number;
  lowCount: number;
  conflicts: ConflictDetailsDto[];
}

export interface ConflictSummaryResponse {
  timetableId: string;
  totalConflicts: number;
  categoryBreakdown: Record<string, number>;
  severityBreakdown: Record<string, number>;
  healthScore: number;
}

export interface RepairRequestDto {
  timetableId: string;
  conflictId?: string;
  preferredAction?: RepairActionType;
  targetEntryId?: string;
  replacementRoomId?: string;
  replacementFacultyId?: string;
  replacementSlotId?: string;
}

export interface RepairResponseDto {
  timetableId: string;
  isSuccess: boolean;
  conflictsResolved: number;
  remainingConflicts: number;
  actionTaken: RepairActionType;
  modifiedEntryIds?: string[];
  message: string;
}

// ========================================================
// Phase 16 – Faculty Leave Management & Dynamic Substitution
// ========================================================

export type LeaveType = 'PLANNED' | 'EMERGENCY' | 'SICK' | 'CASUAL' | 'ACADEMIC_DUTY';
export type LeaveStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED';
export type SubstitutionStatus = 'PROPOSED' | 'CONFIRMED' | 'DECLINED' | 'AUTO_ASSIGNED';
export type BlockoutReason = 'MAINTENANCE' | 'EVENT_RESERVATION' | 'RENOVATION' | 'EXAM_HALL';

export interface LeaveRequestDto {
  facultyId: string;
  leaveType: LeaveType;
  startDate: string;
  endDate: string;
  reason?: string;
}

export interface LeaveResponseDto {
  id: string;
  tenantId: string;
  facultyId: string;
  leaveType: LeaveType;
  leaveStatus: LeaveStatus;
  startDate: string;
  endDate: string;
  reason?: string;
  approvedBy?: string;
  approvedAt?: string;
  createdAt: string;
}

export interface SubstituteCandidateDto {
  facultyId: string;
  facultyName: string;
  departmentId: string;
  isQualifiedForSubject: boolean;
  isAvailableInSlot: boolean;
  currentWeeklyWorkloadHours: number;
  suitabilityScore: number;
}

export interface SubstitutionAssignmentDto {
  id?: string;
  leaveRequestId: string;
  timetableEntryId: string;
  originalFacultyId: string;
  substituteFacultyId: string;
  substitutionDate: string;
  status?: SubstitutionStatus;
  notes?: string;
}

export interface RoomBlockoutRequestDto {
  roomId?: string;
  laboratoryId?: string;
  blockoutReason: BlockoutReason;
  startDateTime: string;
  endDateTime: string;
  description?: string;
}

export interface RoomBlockoutResponseDto {
  id: string;
  tenantId: string;
  roomId?: string;
  laboratoryId?: string;
  blockoutReason: BlockoutReason;
  startDateTime: string;
  endDateTime: string;
  description?: string;
  isActive: boolean;
}

export interface DynamicRegenerationRequestDto {
  timetableId: string;
  targetDate: string;
  autoAssignSubstitutes: boolean;
  autoReassignRooms: boolean;
}

export interface DynamicRegenerationResponseDto {
  timetableId: string;
  targetDate: string;
  isSuccess: boolean;
  totalImpactedSessions: number;
  substitutesAssigned: number;
  roomsReassigned: number;
  warnings?: string[];
  message: string;
}










