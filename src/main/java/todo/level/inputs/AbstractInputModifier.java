package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

public abstract class AbstractInputModifier implements InputModifier {
    private List<Value> input;
    private final int minCount;

    public AbstractInputModifier(final int minCount) {
        this.minCount = minCount;
    }

    @Override
    public InputModifier setInitialValues(final List<Value> values) {
        this.input = values;
        return this;
    }

    @Override
    public void update() {
        this.input = modify(this.input, this.minCount);
    }

    protected abstract List<Value> modify(final List<Value> input, final int minCount);

}
