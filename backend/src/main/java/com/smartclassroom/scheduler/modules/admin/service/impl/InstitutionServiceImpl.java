package com.smartclassroom.scheduler.modules.admin.service.impl;

import com.smartclassroom.scheduler.common.exception.ResourceNotFoundException;
import com.smartclassroom.scheduler.modules.admin.dto.InstitutionResponse;
import com.smartclassroom.scheduler.modules.admin.dto.InstitutionUpdateRequest;
import com.smartclassroom.scheduler.modules.admin.mapper.InstitutionMapper;
import com.smartclassroom.scheduler.modules.admin.service.InstitutionService;
import com.smartclassroom.scheduler.modules.auth.entity.TenantEntity;
import com.smartclassroom.scheduler.modules.auth.repository.TenantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InstitutionServiceImpl implements InstitutionService {

    private final TenantRepository tenantRepository;
    private final InstitutionMapper institutionMapper;

    public InstitutionServiceImpl(TenantRepository tenantRepository, InstitutionMapper institutionMapper) {
        this.tenantRepository = tenantRepository;
        this.institutionMapper = institutionMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public InstitutionResponse getInstitution(String tenantId) {
        TenantEntity tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Institution not found with ID: " + tenantId));
        return institutionMapper.toDto(tenant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InstitutionResponse> getAllInstitutions() {
        return institutionMapper.toDtoList(tenantRepository.findAll());
    }

    @Override
    @Transactional
    public InstitutionResponse updateInstitution(String tenantId, InstitutionUpdateRequest request) {
        TenantEntity tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Institution not found with ID: " + tenantId));

        if (request.getName() != null) tenant.setName(request.getName());
        if (request.getContactEmail() != null) tenant.setContactEmail(request.getContactEmail());
        if (request.getContactPhone() != null) tenant.setContactPhone(request.getContactPhone());
        if (request.getAddress() != null) tenant.setAddress(request.getAddress());
        if (request.getWebsite() != null) tenant.setWebsite(request.getWebsite());
        if (request.getTimezone() != null) tenant.setTimezone(request.getTimezone());
        if (request.getLocale() != null) tenant.setLocale(request.getLocale());
        if (request.getLogoUrl() != null) tenant.setLogoUrl(request.getLogoUrl());

        return institutionMapper.toDto(tenantRepository.save(tenant));
    }

    @Override
    @Transactional
    public void deactivateInstitution(String tenantId) {
        TenantEntity tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Institution not found with ID: " + tenantId));
        tenant.setStatus("INACTIVE");
        tenantRepository.save(tenant);
    }
}
