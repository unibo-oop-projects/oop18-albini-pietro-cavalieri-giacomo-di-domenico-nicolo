package todo.level.inputs;

import java.util.List;
import java.util.Objects;

import todo.vm.Value;

public class GeneratorDecorator implements InputGenerator {
    protected InputGenerator generator;

    public GeneratorDecorator(final InputGenerator generator) {
        this.generator = Objects.requireNonNull(generator);
    }

    @Override
    public List<Value> getNewInput() {
        return this.generator.getNewInput();
    }

}
