package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.vm.Value;

/**
 * This version of the InputGenerator creates a list of random integer
 * {@link Value}.
 */
public class RandomNaturalsGenerator implements InputGenerator {

    private final static int RANGE = 12;

    @Override
    public List<Value> getNewInput(final int limit) {
        return IntStream.range(0, RANGE).map(i -> new Random().nextInt(limit)).mapToObj(Value::number)
                .collect(Collectors.toList());
    }

}
