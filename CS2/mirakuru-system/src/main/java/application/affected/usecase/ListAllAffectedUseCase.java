package com.team.arrow.application.affected.usecase;

import com.team.arrow.application.affected.dto.AffectedResponse;
import com.team.arrow.application.affected.mapper.AffectedMapper;
import com.team.arrow.domain.affected.repository.AffectedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListAllAffectedUseCase {
    private final AffectedRepository affectedRepository;
    private final AffectedMapper mapper;

    public List<AffectedResponse> execute() {
        return affectedRepository.findAll()
            .stream()
            .map(mapper::toResponse)
            .toList();
    }
}
