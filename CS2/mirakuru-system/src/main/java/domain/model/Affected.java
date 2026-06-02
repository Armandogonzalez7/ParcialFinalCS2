package domain.model.entity;

import com.team.arrow.domain.affected.valueobject.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Affected {
    private AffectedId id;
    private FullName name;
    private RiskLevel riskLevel;
    private Status status;
    private EnhancedCapabilities capabilities;
    private String location;
    private LocalDateTime registrationDate;
    private LocalDateTime lastUpdateDate;
    private String notes;

    public static Affected create(
            AffectedId id,
            FullName name,
            RiskLevel riskLevel,
            EnhancedCapabilities capabilities,
            String location) {

        Objects.requireNonNull(id, "ID cannot be null");
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(riskLevel, "Risk level cannot be null");
        Objects.requireNonNull(capabilities, "Capabilities cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");

        Affected affected = new Affected();
        affected.id = id;
        affected.name = name;
        affected.riskLevel = riskLevel;
        affected.status = Status.of(Status.State.REGISTERED);
        affected.capabilities = capabilities;
        affected.location = location;
        affected.registrationDate = LocalDateTime.now();
        affected.lastUpdateDate = LocalDateTime.now();
        affected.notes = "";

        return affected;
    }

    public void updateRiskLevel(RiskLevel newRiskLevel) {
        Objects.requireNonNull(newRiskLevel, "New risk level cannot be null");
        this.riskLevel = newRiskLevel;
        this.lastUpdateDate = LocalDateTime.now();
    }

    public void updateLocation(String newLocation) {
        if (newLocation == null || newLocation.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be null or empty");
        }
        this.location = newLocation.trim();
        this.lastUpdateDate = LocalDateTime.now();
    }

    public void addNote(String note) {
        if (note != null && !note.trim().isEmpty()) {
            this.notes = (notes.isEmpty() ? "" : notes + "\n") + note.trim();
            this.lastUpdateDate = LocalDateTime.now();
        }
    }

    public void transitionStatus(Status.State newState) {
        if (!status.canTransitionTo(newState)) {
            throw new IllegalStateException(
                String.format("Cannot transition from %s to %s", status, newState)
            );
        }
        this.status = Status.of(newState);
        this.lastUpdateDate = LocalDateTime.now();
    }

    public boolean isHighThreat() {
        return riskLevel.isHighThreat();
    }

    public boolean isActive() {
        return status.getState() != Status.State.NEUTRALIZED &&
               status.getState() != Status.State.DECEASED;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Affected affected = (Affected) o;
        return Objects.equals(id, affected.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
