package todo.level.inputs;

import java.util.Collections;
import java.util.List;

import todo.vm.Value;

public class EnsureZero extends AbstractInputModifier {

    public EnsureZero(final int minCount) {
        super(minCount);
    }

    @Override
    public List<Value> modify(final List<Value> input, final int minCount) {
        input.sort(new ValueComparator());
        for (int i = 0; i < minCount; i++) {
            input.set(i, Value.number(0));
        }
        Collections.shuffle(input);
        return input;
    }

}
