/**
 *
 */
package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.vm.Value;

/**
 * This version of the InputGenerator creates a list of random {@link Value}
 * ranging from 0 to 100;
 */
public class RandomNaturalsGenerator extends AbstractInputGenerator implements InputGenerator {

    private static final int MAX = 101;
    private static final int SIZE = 100;

    public RandomNaturalsGenerator() {
        super();
    }

    @Override
    protected List<Value> createNewInput() {
        return IntStream.range(0, SIZE).map(i -> new Random().nextInt(MAX)).mapToObj(Value::number)
                .collect(Collectors.toList());
    }
}
