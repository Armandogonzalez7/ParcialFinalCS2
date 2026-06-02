package domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Getter
@EqualsAndHashCode
public class EnhancedCapabilities {
    private final Set<String> capabilities;

    private EnhancedCapabilities(Set<String> capabilities) {
        if (capabilities == null || capabilities.isEmpty()) {
            throw new IllegalArgumentException("Capabilities cannot be null or empty");
        }
        this.capabilities = Collections.unmodifiableSet(new HashSet<>(capabilities));
    }

    public static EnhancedCapabilities of(Set<String> capabilities) {
        return new EnhancedCapabilities(capabilities);
    }

    public boolean hasCapability(String capability) {
        return capabilities.contains(capability);
    }

    public int getCapabilityCount() {
        return capabilities.size();
    }

    @Override
    public String toString() {
        return String.join(", ", capabilities);
    }
}
