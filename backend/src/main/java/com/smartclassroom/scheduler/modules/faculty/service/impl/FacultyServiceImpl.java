package com.smartclassroom.scheduler.modules.faculty.service.impl;

import com.smartclassroom.scheduler.common.exception.BadRequestException;
import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.department.repository.DepartmentRepository;
import com.smartclassroom.scheduler.modules.faculty.dto.*;
import com.smartclassroom.scheduler.modules.faculty.entity.*;
import com.smartclassroom.scheduler.modules.faculty.mapper.FacultyMapper;
import com.smartclassroom.scheduler.modules.faculty.repository.*;
import com.smartclassroom.scheduler.modules.faculty.service.FacultyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class FacultyServiceImpl implements FacultyService {

    private final FacultyRepository facultyRepository;
    private final DepartmentRepository departmentRepository;
    private final FacultyWorkloadRepository workloadRepository;
    private final FacultyPreferenceRepository preferenceRepository;
    private final FacultyAvailabilityRepository availabilityRepository;
    private final FacultySubjectRepository subjectRepository;
    private final FacultyMapper facultyMapper;

    public FacultyServiceImpl(FacultyRepository facultyRepository, DepartmentRepository departmentRepository, FacultyWorkloadRepository workloadRepository, FacultyPreferenceRepository preferenceRepository, FacultyAvailabilityRepository availabilityRepository, FacultySubjectRepository subjectRepository, FacultyMapper facultyMapper) {
        this.facultyRepository = facultyRepository;
        this.departmentRepository = departmentRepository;
        this.workloadRepository = workloadRepository;
        this.preferenceRepository = preferenceRepository;
        this.availabilityRepository = availabilityRepository;
        this.subjectRepository = subjectRepository;
        this.facultyMapper = facultyMapper;
    }

    @Override
    @Transactional
    public FacultyResponse createFaculty(String tenantId, String currentUserId, FacultyCreateRequest request) {
        if (!departmentRepository.existsById(request.getDepartmentId())) {
            throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
        }

        String cleanCode = request.getEmployeeCode().trim().toUpperCase();
        if (facultyRepository.existsByTenantIdAndEmployeeCodeAndIsDeletedFalse(tenantId, cleanCode)) {
            throw new BadRequestException("Faculty employee code already exists: " + cleanCode);
        }

        String cleanEmail = request.getEmail().trim().toLowerCase();
        if (facultyRepository.existsByTenantIdAndEmailAndIsDeletedFalse(tenantId, cleanEmail)) {
            throw new BadRequestException("Faculty email already registered: " + cleanEmail);
        }

        FacultyEntity entity = FacultyEntity.builder()
                .tenantId(tenantId)
                .employeeCode(cleanCode)
                .fullName(request.getFullName().trim())
                .gender(request.getGender())
                .dateOfBirth(request.getDateOfBirth())
                .email(cleanEmail)
                .phoneNumber(request.getPhoneNumber())
                .designation(request.getDesignation())
                .employmentType(request.getEmploymentType())
                .departmentId(request.getDepartmentId())
                .institutionName(request.getInstitutionName())
                .dateOfJoining(request.getDateOfJoining())
                .experienceYears(request.getExperienceYears() != null ? request.getExperienceYears() : 0)
                .highestQualification(request.getHighestQualification())
                .specialization(request.getSpecialization())
                .researchArea(request.getResearchArea())
                .officeRoom(request.getOfficeRoom())
                .officeExtension(request.getOfficeExtension())
                .officeHoursJson(request.getOfficeHoursJson())
                .employmentStatus(request.getEmploymentStatus() != null ? request.getEmploymentStatus() : EmploymentStatus.ACTIVE)
                .profilePhotoUrl(request.getProfilePhotoUrl())
                .biography(request.getBiography())
                .isDeleted(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();

        FacultyEntity saved = facultyRepository.save(entity);

        // Auto-initialize default workload entity
        FacultyWorkloadEntity workload = FacultyWorkloadEntity.builder()
                .tenantId(tenantId)
                .facultyId(saved.getId())
                .maxWeeklyHours(20)
                .minWeeklyHours(10)
                .remainingCapacity(20)
                .isOverloaded(false)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();
        workloadRepository.save(workload);

        // Auto-initialize default preference entity
        FacultyPreferenceEntity preference = FacultyPreferenceEntity.builder()
                .tenantId(tenantId)
                .facultyId(saved.getId())
                .preferredShift(TimeSlotPreference.FLEXIBLE)
                .maxConsecutiveClasses(3)
                .maxDailyClasses(4)
                .maxContinuousHours(4)
                .createdBy(currentUserId)
                .updatedBy(currentUserId)
                .build();
        preferenceRepository.save(preference);

        return facultyMapper.toDto(saved);
    }

    @Override
    @Transactional
    public FacultyResponse updateFaculty(String id, String currentUserId, FacultyUpdateRequest request) {
        FacultyEntity entity = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + id));

        if (entity.getIsDeleted()) {
            throw new BadRequestException("Cannot update soft-deleted faculty profile");
        }

        if (request.getFullName() != null) entity.setFullName(request.getFullName().trim());
        if (request.getGender() != null) entity.setGender(request.getGender());
        if (request.getDateOfBirth() != null) entity.setDateOfBirth(request.getDateOfBirth());
        if (request.getPhoneNumber() != null) entity.setPhoneNumber(request.getPhoneNumber());
        if (request.getDesignation() != null) entity.setDesignation(request.getDesignation());
        if (request.getEmploymentType() != null) entity.setEmploymentType(request.getEmploymentType());
        if (request.getDepartmentId() != null) {
            if (!departmentRepository.existsById(request.getDepartmentId())) {
                throw new ResourceNotFoundException("Department not found with ID: " + request.getDepartmentId());
            }
            entity.setDepartmentId(request.getDepartmentId());
        }
        if (request.getInstitutionName() != null) entity.setInstitutionName(request.getInstitutionName());
        if (request.getDateOfJoining() != null) entity.setDateOfJoining(request.getDateOfJoining());
        if (request.getExperienceYears() != null) entity.setExperienceYears(request.getExperienceYears());
        if (request.getHighestQualification() != null) entity.setHighestQualification(request.getHighestQualification());
        if (request.getSpecialization() != null) entity.setSpecialization(request.getSpecialization());
        if (request.getResearchArea() != null) entity.setResearchArea(request.getResearchArea());
        if (request.getOfficeRoom() != null) entity.setOfficeRoom(request.getOfficeRoom());
        if (request.getOfficeExtension() != null) entity.setOfficeExtension(request.getOfficeExtension());
        if (request.getOfficeHoursJson() != null) entity.setOfficeHoursJson(request.getOfficeHoursJson());
        if (request.getEmploymentStatus() != null) entity.setEmploymentStatus(request.getEmploymentStatus());
        if (request.getProfilePhotoUrl() != null) entity.setProfilePhotoUrl(request.getProfilePhotoUrl());
        if (request.getBiography() != null) entity.setBiography(request.getBiography());

        entity.setUpdatedBy(currentUserId);
        return facultyMapper.toDto(facultyRepository.save(entity));
    }

    @Override
    @Transactional
    public void softDeleteFaculty(String id, String currentUserId) {
        FacultyEntity entity = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + id));

        entity.markDeleted(currentUserId);
        entity.setEmploymentStatus(EmploymentStatus.TERMINATED);
        facultyRepository.save(entity);
    }

    @Override
    @Transactional
    public FacultyResponse restoreFaculty(String id, String currentUserId) {
        FacultyEntity entity = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + id));

        entity.restore();
        entity.setEmploymentStatus(EmploymentStatus.ACTIVE);
        entity.setUpdatedBy(currentUserId);
        return facultyMapper.toDto(facultyRepository.save(entity));
    }

    @Override
    @Transactional
    public FacultyResponse updateStatus(String id, String currentUserId, EmploymentStatus status) {
        FacultyEntity entity = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + id));

        entity.setEmploymentStatus(status);
        entity.setUpdatedBy(currentUserId);
        return facultyMapper.toDto(facultyRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyResponse getFacultyById(String id) {
        FacultyEntity entity = facultyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + id));
        return facultyMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyResponse getFacultyByEmployeeCode(String tenantId, String employeeCode) {
        FacultyEntity entity = facultyRepository.findByTenantIdAndEmployeeCodeAndIsDeletedFalse(tenantId, employeeCode.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with employee code: " + employeeCode));
        return facultyMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyResponse getFacultyByEmail(String tenantId, String email) {
        FacultyEntity entity = facultyRepository.findByTenantIdAndEmailAndIsDeletedFalse(tenantId, email.toLowerCase())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with email: " + email));
        return facultyMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyResponse> getAllFaculty(String tenantId) {
        return facultyMapper.toDtoList(facultyRepository.findByTenantIdAndIsDeletedFalse(tenantId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacultyResponse> getFacultyByDepartment(String tenantId, String departmentId) {
        return facultyMapper.toDtoList(facultyRepository.findByTenantIdAndDepartmentIdAndIsDeletedFalse(tenantId, departmentId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<FacultyResponse> searchFaculty(String tenantId, FacultySearchRequest request) {
        Sort sort = Sort.by(
                "ASC".equalsIgnoreCase(request.getSortDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC,
                request.getSortBy() != null ? request.getSortBy() : "fullName"
        );
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize(), sort);
        Specification<FacultyEntity> spec = FacultySpecification.build(tenantId, request);

        Page<FacultyEntity> page = facultyRepository.findAll(spec, pageable);
        return page.map(facultyMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public FacultyConstraintModel getFacultyConstraintModel(String facultyId) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        FacultyWorkloadEntity workload = workloadRepository.findByFacultyId(facultyId).orElse(null);
        FacultyPreferenceEntity pref = preferenceRepository.findByFacultyId(facultyId).orElse(null);
        List<FacultyAvailabilityEntity> availList = availabilityRepository.findByFacultyId(facultyId);

        List<FacultyAvailabilityMatrix.TimeSlotAvailability> grid = new ArrayList<>();
        for (FacultyAvailabilityEntity a : availList) {
            grid.add(FacultyAvailabilityMatrix.TimeSlotAvailability.builder()
                    .dayOfWeek(a.getDayOfWeek())
                    .startTime(a.getStartTime())
                    .endTime(a.getEndTime())
                    .availabilityType(a.getAvailabilityType())
                    .isAvailableForScheduling(a.getAvailabilityType() == AvailabilityType.AVAILABLE || a.getAvailabilityType() == AvailabilityType.PREFERRED)
                    .build());
        }

        FacultyAvailabilityMatrix availMatrix = FacultyAvailabilityMatrix.builder()
                .facultyId(facultyId)
                .employeeCode(faculty.getEmployeeCode())
                .availabilityGrid(grid)
                .build();

        FacultyWorkloadMatrix workloadMatrix = FacultyWorkloadMatrix.builder()
                .facultyId(facultyId)
                .employeeCode(faculty.getEmployeeCode())
                .maxWeeklyHours(workload != null ? workload.getMaxWeeklyHours() : 20)
                .minWeeklyHours(workload != null ? workload.getMinWeeklyHours() : 10)
                .currentAssignedHours(workload != null ? workload.getCurrentAssignedHours() : 0)
                .remainingCapacityHours(workload != null ? workload.getRemainingCapacity() : 20)
                .isOverloaded(workload != null && Boolean.TRUE.equals(workload.getIsOverloaded()))
                .build();

        FacultyPreferenceMatrix prefMatrix = FacultyPreferenceMatrix.builder()
                .facultyId(facultyId)
                .preferredShift(pref != null ? pref.getPreferredShift() : TimeSlotPreference.FLEXIBLE)
                .maxConsecutiveClasses(pref != null ? pref.getMaxConsecutiveClasses() : 3)
                .maxDailyClasses(pref != null ? pref.getMaxDailyClasses() : 4)
                .maxContinuousHours(pref != null ? pref.getMaxContinuousHours() : 4)
                .build();

        return FacultyConstraintModel.builder()
                .facultyId(facultyId)
                .availabilityMatrix(availMatrix)
                .workloadMatrix(workloadMatrix)
                .preferenceMatrix(prefMatrix)
                .isFullyAvailable(faculty.getEmploymentStatus() == EmploymentStatus.ACTIVE)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public TeachingEligibilityModel getTeachingEligibilityModel(String facultyId) {
        FacultyEntity faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        List<FacultySubjectEntity> mappings = subjectRepository.findByFacultyId(facultyId);
        List<TeachingEligibilityModel.SubjectEligibilityItem> items = new ArrayList<>();

        for (FacultySubjectEntity fs : mappings) {
            items.add(TeachingEligibilityModel.SubjectEligibilityItem.builder()
                    .subjectId(fs.getSubjectId())
                    .priority(fs.getTeachingPriority())
                    .minQualificationMet(Boolean.TRUE.equals(fs.getMinQualificationMet()))
                    .maxWeeklyTeachingHours(fs.getMaxTeachingHoursPerWeek() != null ? fs.getMaxTeachingHoursPerWeek() : 16)
                    .build());
        }

        return TeachingEligibilityModel.builder()
                .facultyId(facultyId)
                .employeeCode(faculty.getEmployeeCode())
                .facultyName(faculty.getFullName())
                .eligibleSubjects(items)
                .build();
    }
}
