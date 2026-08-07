package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.modules.admin.dto.GlobalSearchResultDto;
import com.smartclassroom.scheduler.modules.admin.repository.AcademicYearRepository;
import com.smartclassroom.scheduler.modules.admin.repository.HolidayRepository;
import com.smartclassroom.scheduler.modules.admin.service.GlobalSearchService;
import com.smartclassroom.scheduler.modules.auth.repository.PermissionRepository;
import com.smartclassroom.scheduler.modules.auth.repository.RoleRepository;
import com.smartclassroom.scheduler.modules.auth.repository.TenantRepository;
import com.smartclassroom.scheduler.modules.auth.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class GlobalSearchServiceImpl implements GlobalSearchService {

    private final UserRepository userRepository;
    private final TenantRepository tenantRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final AcademicYearRepository academicYearRepository;
    private final HolidayRepository holidayRepository;

    public GlobalSearchServiceImpl(UserRepository userRepository, TenantRepository tenantRepository, RoleRepository roleRepository, PermissionRepository permissionRepository, AcademicYearRepository academicYearRepository, HolidayRepository holidayRepository) {
        this.userRepository = userRepository;
        this.tenantRepository = tenantRepository;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.academicYearRepository = academicYearRepository;
        this.holidayRepository = holidayRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<GlobalSearchResultDto> search(String tenantId, String query) {
        List<GlobalSearchResultDto> results = new ArrayList<>();
        if (query == null || query.trim().length() < 2) return results;

        String q = query.trim().toLowerCase();

        userRepository.findAll().stream()
                .filter(u -> tenantId.equals(u.getTenantId()))
                .filter(u -> u.getEmail().toLowerCase().contains(q) || u.getFirstName().toLowerCase().contains(q) || u.getLastName().toLowerCase().contains(q))
                .forEach(u -> results.add(new GlobalSearchResultDto(u.getId(), "USER", u.getFirstName() + " " + u.getLastName(), u.getEmail(), "/admin/users/" + u.getId())));

        academicYearRepository.findByTenantId(tenantId).stream()
                .filter(ay -> ay.getName().toLowerCase().contains(q) || ay.getCode().toLowerCase().contains(q))
                .forEach(ay -> results.add(new GlobalSearchResultDto(ay.getId(), "ACADEMIC_YEAR", ay.getName(), ay.getCode(), "/admin/academic-years/" + ay.getId())));

        holidayRepository.findByTenantId(tenantId).stream()
                .filter(h -> h.getName().toLowerCase().contains(q))
                .forEach(h -> results.add(new GlobalSearchResultDto(h.getId(), "HOLIDAY", h.getName(), h.getHolidayDate().toString(), "/admin/holidays/" + h.getId())));

        roleRepository.findAll().stream()
                .filter(r -> r.getName().toLowerCase().contains(q))
                .forEach(r -> results.add(new GlobalSearchResultDto(r.getId(), "ROLE", r.getName(), r.getDescription(), "/admin/roles/" + r.getId())));

        permissionRepository.findAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(q))
                .forEach(p -> results.add(new GlobalSearchResultDto(p.getId(), "PERMISSION", p.getName(), p.getModule(), "/admin/permissions/" + p.getId())));

        return results;
    }
}
