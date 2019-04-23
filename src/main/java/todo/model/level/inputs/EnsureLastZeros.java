package todo.model.level.inputs;

import java.util.List;
import java.util.Optional;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This modifier adds zeros at the end of the input.
 */
public class EnsureLastZeros extends AbstractInputModifier {

    public EnsureLastZeros(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final Optional<Integer> minCount) {
        Checks.require(minCount.isPresent(), IllegalArgumentException.class);
        for (int i = input.size() - minCount.get(); i < input.size(); i++) {
            input.set(i, Value.number(0));
        }
        return input;
    }
}
