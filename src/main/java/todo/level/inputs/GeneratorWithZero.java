package todo.level.inputs;

import java.util.List;
import java.util.Random;

import todo.vm.Value;

public class GeneratorWithZero extends GeneratorDecorator implements InputGenerator {

    public GeneratorWithZero(final InputGenerator generator) {
        super(generator);
    }

    @Override
    public List<Value> getNewInput() {
        final List<Value> values = super.getNewInput();
        values.set(new Random().nextInt(values.size()), Value.number(0));
        return values;
    }

}
