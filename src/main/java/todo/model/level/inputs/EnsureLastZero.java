package todo.model.level.inputs;

import java.util.List;
import java.util.Optional;

import todo.vm.Value;

/**
 * This modifier adds a zero at the end of the input.
 */
public class EnsureLastZero extends AbstractInputModifier {

    @Override
    protected List<Value> modify(final List<Value> input, final Optional<Integer> minCount) {
        // EnsureLastZero doesn't use minCount
        input.set(input.size() - 1, Value.number(0));
        return input;
    }
}
