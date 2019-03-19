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
public class RandomIntegersGenerator implements InputGenerator {

    private int size;
    private int minValue;
    private int maxValue;

    @Override
    public List<Value> getNewInput() {
        require(this.maxValue > this.minValue, new IllegalStateException());
        return IntStream.generate(() -> new Random().nextInt(this.maxValue - this.minValue + 1) + this.minValue)
                        .limit(this.size)
                        .mapToObj(Value::number)
                        .collect(Collectors.toList());
    }

    /**
     * @param size set the number of {@link Value} to be generated
     */
    public void setSize(final int size) {
        require(size > 0, new IllegalStateException());
        this.size = size;
    }

    /**
     * Set the minimum {@link Value} to be generated
     *
     * @param min the minimum valid {@link Value}
     */
    public void setMin(final int min) {
        this.minValue = min;
    }

    /**
     * Set the maximum {@link Value} to be generated
     *
     * @param max the maximum valid {@link Value}
     */
    public void setMax(final int max) {
        this.maxValue = max;
    }

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }
}
