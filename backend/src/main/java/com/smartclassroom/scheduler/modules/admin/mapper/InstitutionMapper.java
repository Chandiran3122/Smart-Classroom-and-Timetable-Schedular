package com.smartclassroom.scheduler.modules.admin.mapper;

import com.smartclassroom.scheduler.modules.admin.dto.InstitutionResponse;
import com.smartclassroom.scheduler.modules.auth.entity.TenantEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class InstitutionMapper {

    public InstitutionResponse toDto(TenantEntity entity) {
        if (entity == null) return null;
        return new InstitutionResponse(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getDomain(),
                entity.getStatus(),
                entity.getLogoUrl(),
                entity.getContactEmail(),
                entity.getContactPhone(),
                entity.getAddress(),
                entity.getWebsite(),
                entity.getTimezone(),
                entity.getLocale(),
                entity.getCreatedAt()
        );
    }

    public List<InstitutionResponse> toDtoList(List<TenantEntity> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toDto).collect(Collectors.toList());
    }
}
