package todo.entities.level;

import java.util.Objects;

import todo.entities.BaseEntity;
import todo.entities.EntityVisitor;
import todo.entities.level.builders.ValueBoxBuilder;
import todo.vm.Value;

/**
 * This class is an implementation of the {@link ValueBox} interface.
 */
public final class ValueBoxImpl extends BaseEntity implements ValueBox {

    private final Value value;

    private ValueBoxImpl(final Value value) {
        this.value = value;
    }

    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void update(final float deltaTime) {
        // Do nothing
    }

    @Override
    public Value getValue() {
        return this.value;
    }

    /**
     * This class is responsible for building the value box.
     */
    public static final class Builder extends BaseEntity.Builder<Builder, ValueBox>
            implements ValueBoxBuilder<Builder> {
        private Value value;

        @Override
        public Builder value(final Value value) {
            this.value = Objects.requireNonNull(value);
            return this;
        }

        @Override
        protected ValueBox callConstructor() {
            if (this.value == null) {
                throw new IllegalArgumentException("A value must be set");
            } else if (!this.value.isPresent()) {
                throw new IllegalArgumentException("The value must not be empty");
            }
            return new ValueBoxImpl(this.value);
        }
    }
}
