package todo.level.inputs;

import java.util.List;
import java.util.Optional;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * IMPORTANT! You must always call this {@link InputModifier} after
 * {@link ShuffleInput}, otherwise it would be useless. This modifier adds zeros
 * at the end of the input.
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
