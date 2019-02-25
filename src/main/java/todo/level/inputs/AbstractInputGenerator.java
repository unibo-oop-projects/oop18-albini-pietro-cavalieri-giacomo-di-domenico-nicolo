package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

public abstract class AbstractInputGenerator implements InputGenerator {

    private List<Value> input;

    public AbstractInputGenerator() {
        this.input = createNewInput();
    }

    @Override
    public List<Value> getNewInput() {
        final List<Value> temp = this.input;
        this.input = createNewInput();
        return temp;
    }

    protected abstract List<Value> createNewInput();
}
