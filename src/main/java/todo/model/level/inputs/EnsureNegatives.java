package todo.model.level.inputs;

import java.util.List;
import java.util.Random;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This modifier inserts a specific number of negative {@link Value} in the
 * input. Right now it places them at the beginning, if {@link ShuffleInput} is
 * called after they will be in random positions.
 */
public class EnsureNegatives extends AbstractModifierWithCount implements ModifierWithBound {
    private int bound;

    @Override
    protected List<Value> modify(final List<Value> input) {
        input.sort(new EmptyValueComparator());
        for (int i = 0; i < getCount(); i++) {
            input.set(i, Value.number(new Random().nextInt(this.bound) - this.bound));
        }
        return input;
    }

    @Override
    public void setBound(final int bound) {
        Checks.require(bound < 0, IllegalArgumentException.class);
        this.bound = -bound;
    }

}
