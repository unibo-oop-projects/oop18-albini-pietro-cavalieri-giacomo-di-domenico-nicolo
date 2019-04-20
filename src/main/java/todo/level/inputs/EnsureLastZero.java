package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

/**
 * IMPORTANT! You must always call this {@link InputModifier} after the ones
 * that shuffle the input, otherwise it would be useless
 */
public class EnsureLastZero extends AbstractInputModifier {

    public EnsureLastZero(final int minCount) {
        super(minCount);
    }

    @Override
    protected List<Value> modify(final List<Value> input, final int minCount) {
        for (int i = input.size() - minCount; i < input.size(); i++) {
            input.set(i, Value.number(0));
        }
        return input;
    }

}
