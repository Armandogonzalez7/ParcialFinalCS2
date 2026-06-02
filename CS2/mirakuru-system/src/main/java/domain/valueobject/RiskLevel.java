package domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class RiskLevel {
    public enum Level {
        LOW(1, "Low risk, minimal enhanced capabilities"),
        MEDIUM(2, "Medium risk, moderate threat level"),
        HIGH(3, "High risk, severe enhanced capabilities"),
        CRITICAL(4, "Critical, immediate threat to safety");

        private final int severity;
        private final String description;

        Level(int severity, String description) {
            this.severity = severity;
            this.description = description;
        }

        public int getSeverity() {
            return severity;
        }

        public String getDescription() {
            return description;
        }
    }

    private final Level level;

    private RiskLevel(Level level) {
        if (level == null) {
            throw new IllegalArgumentException("Risk level cannot be null");
        }
        this.level = level;
    }

    public static RiskLevel of(Level level) {
        return new RiskLevel(level);
    }

    public static RiskLevel of(String levelString) {
        try {
            return new RiskLevel(Level.valueOf(levelString.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid risk level: " + levelString);
        }
    }

    public boolean isHighThreat() {
        return level.getSeverity() >= Level.HIGH.getSeverity();
    }

    @Override
    public String toString() {
        return level.name();
    }
}
