package com.team.arrow.application.affected.mapper;

import com.team.arrow.application.affected.dto.AffectedResponse;
import com.team.arrow.application.affected.dto.CreateAffectedRequest;
import com.team.arrow.domain.affected.entity.Affected;
import com.team.arrow.domain.affected.valueobject.*;
import org.springframework.stereotype.Component;

@Component
public class AffectedMapper {

    public AffectedResponse toResponse(Affected affected) {
        return AffectedResponse.builder()
            .id(affected.getId().getValue())
            .firstName(affected.getName().getFirstName())
            .lastName(affected.getName().getLastName())
            .riskLevel(affected.getRiskLevel().getLevel().name())
            .status(affected.getStatus().getState().name())
            .capabilities(affected.getCapabilities().getCapabilities())
            .location(affected.getLocation())
            .registrationDate(affected.getRegistrationDate())
            .lastUpdateDate(affected.getLastUpdateDate())
            .notes(affected.getNotes())
            .isHighThreat(affected.isHighThreat())
            .isActive(affected.isActive())
            .build();
    }

    public Affected toDomain(CreateAffectedRequest request) {
        return Affected.create(
            AffectedId.of(request.getId()),
            FullName.of(request.getFirstName(), request.getLastName()),
            RiskLevel.of(request.getRiskLevel()),
            EnhancedCapabilities.of(request.getCapabilities()),
            request.getLocation()
        );
    }
}
