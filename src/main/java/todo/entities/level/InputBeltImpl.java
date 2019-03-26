package todo.entities.level;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import todo.entities.EntityVisitor;
import todo.entities.level.builders.BaseBeltBuilder;
import todo.entities.level.builders.InputBeltBuilder;
import todo.utils.Checks;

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
    public static final class Builder extends BaseBeltBuilder<Builder, InputBelt> implements InputBeltBuilder<Builder> {
        private final List<ValueBox> initialBoxes = new LinkedList<>();

        @Override
        public Builder valueBoxes(final ValueBox... boxes) {
            final List<ValueBox> toAdd = Arrays.asList(boxes);
            if (toAdd.stream().anyMatch(b -> b == null)) {
                throw new IllegalArgumentException("One or more boxes are null");
            }
            this.initialBoxes.addAll(toAdd);
            return this;
        }

        @Override
        public Builder valueBoxes(final List<ValueBox> boxes) {
            Checks.require(Objects.requireNonNull(boxes).size() > 0, IllegalArgumentException.class,
                    "The input list must be non-empty");
            this.initialBoxes.addAll(boxes);
            return this;
        }

        @Override
        protected InputBelt callConstructor() {
            return new InputBeltImpl(this.initialBoxes);
        }
    }
}
