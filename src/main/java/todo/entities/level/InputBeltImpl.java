package todo.entities.level;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import todo.entities.BaseEntity;
import todo.entities.EntityVisitor;
import todo.entities.level.builders.InputBeltBuilder;

/**
 * This class represents an implementation of the {@link InputBelt} interface.
 */
public final class InputBeltImpl extends BaseBelt implements InputBelt {

    private InputBeltImpl(final List<ValueBox> initialBoxes) {
        super();
        super.getModifiableCollection().addAll(Objects.requireNonNull(initialBoxes));
    }

    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public Optional<ValueBox> poll() {
        return Optional.ofNullable(super.getModifiableCollection().poll());
    }

    @Override
    public Optional<ValueBox> peek() {
        return Optional.ofNullable(super.getModifiableCollection().peek());
    }

    /**
     * This class is responsible for building the input belt.
     */
    public static final class Builder extends BaseEntity.Builder<Builder, InputBelt>
            implements InputBeltBuilder<Builder> {
        private final List<ValueBox> initialBoxes = new LinkedList<>();

        @Override
        public Builder valueBoxes(final ValueBox... boxes) {
            this.initialBoxes.addAll(Arrays.asList(boxes));
            return this;
        }

        @Override
        public Builder valueBoxes(final List<ValueBox> boxes) {
            this.initialBoxes.addAll(Objects.requireNonNull(boxes));
            return this;
        }

        @Override
        protected InputBelt callConstructor() {
            return new InputBeltImpl(this.initialBoxes);
        }
    }
}
