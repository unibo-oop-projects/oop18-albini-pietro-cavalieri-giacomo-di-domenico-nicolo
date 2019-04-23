package todo.model.level.inputs;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This abstract class provides a basic implementation of an
 * {@link InputModifier}. It uses a template method to specify how to update the
 * input.
 */
public abstract class AbstractInputModifier implements InputModifier {
    private List<Value> input;
    private final Optional<Integer> minCount;

    public AbstractInputModifier(final int minCount) {
        Checks.require(minCount > 0, IllegalArgumentException.class);
        this.minCount = Optional.of(minCount);
    }

    public AbstractInputModifier() {
        this.minCount = Optional.empty();
    }

    @Override
    public final InputModifier setInitialValues(final List<Value> values) {
        this.input = Objects.requireNonNull(values);
        Checks.require(!values.isEmpty(), IllegalStateException.class);
        return this;
    }

    @Override
    public final List<Value> update() {
        this.input = modify(this.input, this.minCount);
        return this.input;
    }

    protected abstract List<Value> modify(final List<Value> input, final Optional<Integer> minCount);
}
