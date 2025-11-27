package co.my.ed.space.domain.model.shared;

import java.util.UUID;

public abstract class DomainId {
    private final UUID value;

    protected DomainId(UUID value) {
        if (value == null) throw new IllegalArgumentException("Id cannot be null");
        this.value = value;
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        DomainId id = (DomainId) other;
        return value.equals(id.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
