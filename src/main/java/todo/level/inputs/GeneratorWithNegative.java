package todo.level.inputs;

import java.util.List;
import java.util.Random;

import todo.vm.Value;

public class GeneratorWithNegative extends GeneratorDecorator implements InputGenerator {
    private static final int NEGATIVE_BOUND = 10;

    public GeneratorWithNegative(final InputGenerator generator) {
        super(generator);
    }

    @Override
    public List<Value> getNewInput() {
        final List<Value> values = super.getNewInput();
        values.set(new Random().nextInt(values.size()),
                Value.number(new Random().nextInt(NEGATIVE_BOUND) - NEGATIVE_BOUND));
        return values;
    }

}
