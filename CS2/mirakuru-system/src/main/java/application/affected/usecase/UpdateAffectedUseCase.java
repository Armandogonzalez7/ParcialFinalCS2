package com.team.arrow.application.affected.usecase;

import com.team.arrow.application.affected.dto.UpdateAffectedRequest;
import com.team.arrow.application.affected.dto.AffectedResponse;
import com.team.arrow.application.affected.mapper.AffectedMapper;
import com.team.arrow.domain.affected.entity.Affected;
import com.team.arrow.domain.affected.repository.AffectedRepository;
import com.team.arrow.domain.affected.valueobject.AffectedId;
import com.team.arrow.domain.affected.valueobject.RiskLevel;
import com.team.arrow.domain.affected.valueobject.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateAffectedUseCase {
    private final AffectedRepository affectedRepository;
    private final AffectedMapper mapper;

    public AffectedResponse execute(String id, UpdateAffectedRequest request) {
        Affected affected = affectedRepository.findById(AffectedId.of(id))
            .orElseThrow(() -> new IllegalArgumentException("Affected not found with ID: " + id));

        if (request.getRiskLevel() != null && !request.getRiskLevel().isEmpty()) {
            affected.updateRiskLevel(RiskLevel.of(request.getRiskLevel()));
        }

        if (request.getLocation() != null && !request.getLocation().isEmpty()) {
            affected.updateLocation(request.getLocation());
        }

        if (request.getStatus() != null && !request.getStatus().isEmpty()) {
            affected.transitionStatus(Status.State.valueOf(request.getStatus().toUpperCase()));
        }

        if (request.getNotes() != null && !request.getNotes().isEmpty()) {
            affected.addNote(request.getNotes());
        }

        affectedRepository.update(affected);

        return mapper.toResponse(affected);
    }
}
