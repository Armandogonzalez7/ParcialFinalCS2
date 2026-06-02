package com.team.arrow.application.affected.usecase;

import com.team.arrow.application.affected.dto.CreateAffectedRequest;
import com.team.arrow.application.affected.dto.AffectedResponse;
import com.team.arrow.application.affected.mapper.AffectedMapper;
import com.team.arrow.domain.affected.entity.Affected;
import com.team.arrow.domain.affected.repository.AffectedRepository;
import com.team.arrow.domain.affected.service.ThreatClassificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateAffectedUseCase {
    private final AffectedRepository affectedRepository;
    private final ThreatClassificationService threatClassificationService;
    private final AffectedMapper mapper;

    public AffectedResponse execute(CreateAffectedRequest request) {
        Affected affected = mapper.toDomain(request);

        if (affectedRepository.existsById(affected.getId())) {
            throw new IllegalArgumentException("Affected with ID " + affected.getId() + " already exists");
        }

        affectedRepository.save(affected);

        if (request.getNotes() != null && !request.getNotes().isEmpty()) {
            affected.addNote(request.getNotes());
        }

        return mapper.toResponse(affected);
    }
}
