package todo.level.inputs;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import todo.vm.Value;

public class EnsureNegative extends AbstractInputModifier {
    private static final int NEGATIVE_BOUND = 10;

    public EnsureNegative(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final int minCount) {
        input.sort(new ValueComparator());
        for (int i = 0; i < minCount; i++) {
            input.set(i, Value.number(new Random().nextInt(NEGATIVE_BOUND) - NEGATIVE_BOUND));
        }
        Collections.shuffle(input);
        return input;
    }

}
