package todo.model.level.inputs;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This modifier inserts a specific number of char {@link Value} in the input.
 * Right now it places them at the beginning, if {@link ShuffleInput} is called
 * after they will be in random positions.
 */
public class EnsureChars extends AbstractInputModifier {
    private static final int A = 65;
    private static final int Z = 90;

    public EnsureChars(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final Optional<Integer> minCount) {
        Checks.require(minCount.isPresent(), IllegalArgumentException.class);
        input.sort(new EmptyValueComparator());
        for (int i = 0; i < minCount.get(); i++) {
            input.set(i, Value.ascii((char) (new Random().nextInt(Z - A) + A)));
        }
        return input;
    }

}
