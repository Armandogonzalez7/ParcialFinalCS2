package domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class Status {
    public enum State {
        REGISTERED("Individual registered, awaiting verification"),
        MONITORED("Under active monitoring"),
        CONTAINED("Currently contained"),
        NEUTRALIZED("Threat neutralized"),
        DECEASED("Individual deceased");

        private final String description;

        State(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    private final State state;

    private Status(State state) {
        if (state == null) {
            throw new IllegalArgumentException("Status state cannot be null");
        }
        this.state = state;
    }

    public static Status of(State state) {
        return new Status(state);
    }

    public static Status of(String stateString) {
        try {
            return new Status(State.valueOf(stateString.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status state: " + stateString);
        }
    }

    public boolean canTransitionTo(State newState) {
        return switch (state) {
            case REGISTERED -> newState == State.MONITORED || newState == State.DECEASED;
            case MONITORED -> newState == State.CONTAINED || newState == State.NEUTRALIZED || newState == State.DECEASED;
            case CONTAINED -> newState == State.NEUTRALIZED || newState == State.DECEASED;
            case NEUTRALIZED, DECEASED -> false;
        };
    }

    @Override
    public String toString() {
        return state.name();
    }
}
