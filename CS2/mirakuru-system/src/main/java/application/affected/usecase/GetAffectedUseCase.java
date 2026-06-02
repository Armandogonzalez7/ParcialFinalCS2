package com.team.arrow.application.affected.usecase;

import com.team.arrow.application.affected.dto.AffectedResponse;
import com.team.arrow.application.affected.mapper.AffectedMapper;
import com.team.arrow.domain.affected.repository.AffectedRepository;
import com.team.arrow.domain.affected.valueobject.AffectedId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetAffectedUseCase {
    private final AffectedRepository affectedRepository;
    private final AffectedMapper mapper;

    public AffectedResponse execute(String id) {
        return affectedRepository.findById(AffectedId.of(id))
            .map(mapper::toResponse)
            .orElseThrow(() -> new IllegalArgumentException("Affected not found with ID: " + id));
    }
}
