package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.utils.Checks;
import todo.vm.Value;

public class RandomIntegersAndCharsGenerator extends RandomIntegersGenerator implements InputGenerator {
    private static final double CHAR_CHANCE = 0.7;
    private static final int FIRST_ASCII_LETTER = 65;

    @Override
    public List<Value> getNewInput() {
        Checks.require(super.getMax() > super.getMin(), IllegalStateException.class);
        return IntStream.generate(() -> new Random().nextInt(super.getMax() - super.getMin() + 1) + super.getMin())
                        .limit(super.getSize())
                        .mapToObj(i -> new Random().nextInt() < CHAR_CHANCE ? Value.number(i)
                                : Value.ascii((char) (i + FIRST_ASCII_LETTER)))
                        .collect(Collectors.toList());
    }

}
