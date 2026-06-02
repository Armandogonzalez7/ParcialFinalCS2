package com.team.arrow.domain.affected.repository;

import com.team.arrow.domain.affected.entity.Affected;
import com.team.arrow.domain.affected.valueobject.AffectedId;

import java.util.List;
import java.util.Optional;

public interface AffectedRepository {
    void save(Affected affected);
    Optional<Affected> findById(AffectedId id);
    List<Affected> findAll();
    void update(Affected affected);
    void delete(AffectedId id);
    boolean existsById(AffectedId id);
}
