package todo.model.level.inputs;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import todo.utils.Checks;
import todo.vm.Value;

public class EnsurePositives extends AbstractInputModifier {
    private static final int POSITIVE_BOUND = 10;

    public EnsurePositives(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final Optional<Integer> minCount) {
        Checks.require(minCount.isPresent(), IllegalArgumentException.class);
        input.sort(new EmptyValueComparator());
        for (int i = 0; i < minCount.get(); i++) {
            input.set(i, Value.number(new Random().nextInt(POSITIVE_BOUND)));
        }
        return input;
    }

}
