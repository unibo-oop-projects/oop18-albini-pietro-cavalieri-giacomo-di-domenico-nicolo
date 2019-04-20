package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import todo.vm.Value;

public class GeneratorWithChars extends GeneratorDecorator implements InputGenerator {
    private static final double CHAR_CHANCE = 0.7;
    private static final int ASCII_FIRST_LETTER = 65;

    public GeneratorWithChars(final InputGenerator generator) {
        super(generator);
    }

    @Override
    public List<Value> getNewInput() {
        List<Value> values = super.getNewInput();
        values = values.stream().map(val -> {
            if (new Random().nextInt() > CHAR_CHANCE) {
                return Value.ascii((char) (val.asNumber() + ASCII_FIRST_LETTER));
            }
            return val;
        }).collect(Collectors.toList());
        return values;
    }

}
