package todo.model.level.inputs;

import java.util.List;
import java.util.Optional;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This modifier inserts a specific number of zero {@link Value} in the input.
 * Right now it places them at the beginning, if {@link ShuffleInput} is called
 * after they will be in random positions.
 */
public class EnsureZeros extends AbstractInputModifier {

    public EnsureZeros(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final Optional<Integer> minCount) {
        Checks.require(minCount.isPresent(), IllegalArgumentException.class);
        input.sort(new EmptyValueComparator());
        for (int i = 0; i < minCount.get(); i++) {
            input.set(i, Value.number(0));
        }
        return input;
    }
}
