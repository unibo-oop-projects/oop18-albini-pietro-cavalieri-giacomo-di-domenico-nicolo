package todo.model.level.inputs;

import java.util.List;

import todo.utils.Checks;
import todo.vm.Value;

public abstract class AbstractModifierWithCount extends AbstractInputModifier implements ModifierWithCount {
    private int minCount;

    @Override
    public void setCount(final int minCount) {
        Checks.require(minCount > 0, IllegalArgumentException.class);
        this.minCount = minCount;
    }

    @Override
    protected abstract List<Value> modify(List<Value> input);

    protected int getCount() {
        return this.minCount;
    }
}
