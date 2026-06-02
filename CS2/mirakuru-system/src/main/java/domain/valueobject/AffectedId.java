package domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class AffectedId {
    private final String value;

    private AffectedId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("AffectedId cannot be null or empty");
        }
        this.value = value;
    }

    public static AffectedId of(String value) {
        return new AffectedId(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
