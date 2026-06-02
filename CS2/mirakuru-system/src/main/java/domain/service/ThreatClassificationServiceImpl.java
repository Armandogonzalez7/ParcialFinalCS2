package domain.service;

import com.team.arrow.domain.affected.entity.Affected;
import com.team.arrow.domain.affected.valueobject.RiskLevel;
import org.springframework.stereotype.Service;

@Service
public class ThreatClassificationServiceImpl implements ThreatClassificationService {

    @Override
    public RiskLevel classifyThreat(Affected affected) {
        int threatScore = calculateThreatScore(affected);

        return switch (threatScore) {
            case 0, 1, 2 -> RiskLevel.of(RiskLevel.Level.LOW);
            case 3, 4, 5 -> RiskLevel.of(RiskLevel.Level.MEDIUM);
            case 6, 7 -> RiskLevel.of(RiskLevel.Level.HIGH);
            default -> RiskLevel.of(RiskLevel.Level.CRITICAL);
        };
    }

    @Override
    public boolean requiresImmediateAction(Affected affected) {
        return affected.isHighThreat() && affected.isActive();
    }

    @Override
    public String generateThreatAssessment(Affected affected) {
        StringBuilder assessment = new StringBuilder();
        assessment.append("Threat Assessment for: ").append(affected.getName().getFullName()).append("\n");
        assessment.append("Risk Level: ").append(affected.getRiskLevel()).append("\n");
        assessment.append("Status: ").append(affected.getStatus()).append("\n");
        assessment.append("Capabilities: ").append(affected.getCapabilities()).append("\n");
        assessment.append("Current Location: ").append(affected.getLocation()).append("\n");
        assessment.append("Requires Immediate Action: ").append(requiresImmediateAction(affected)).append("\n");

        return assessment.toString();
    }

    private int calculateThreatScore(Affected affected) {
        int score = 0;

        score += affected.getRiskLevel().getLevel().getSeverity();
        score += affected.getCapabilities().getCapabilityCount();

        if (!affected.isActive()) {
            score = Math.max(0, score - 3);
        }

        return score;
    }
}
