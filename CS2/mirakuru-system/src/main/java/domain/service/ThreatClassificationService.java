package domain.service;

import com.team.arrow.domain.affected.entity.Affected;
import com.team.arrow.domain.affected.valueobject.RiskLevel;

public interface ThreatClassificationService {
    RiskLevel classifyThreat(Affected affected);
    boolean requiresImmediateAction(Affected affected);
    String generateThreatAssessment(Affected affected);
}
