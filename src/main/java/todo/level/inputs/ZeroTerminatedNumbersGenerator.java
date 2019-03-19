package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.vm.Value;

/**
 * This version of the {@link InputGenerator} creates a series of number
 * {@link Value} with zeros scattered inside.
 */
public class ZeroTerminatedNumbersGenerator implements InputGenerator {

    private static final double ZERO_CHANCE = 0.3;
    private int size;
    private int minValue;
    private int maxValue;

    @Override
    public List<Value> getNewInput() {
        require(this.maxValue > this.minValue, new IllegalStateException());
        return IntStream.generate(() -> new Random().nextInt(this.maxValue - this.minValue + 1) + this.minValue)
                        .limit(this.size).map(i -> {
                            if (new Random().nextDouble() <= ZERO_CHANCE) {
                                return 0;
                            }
                            return i;
                        })
                        .mapToObj(Value::number)
                        .collect(Collectors.toList());
    }

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }

    /**
     * See {@link RandomIntegersGenerator}
     */
    public void setSize(final int size) {
        require(size > 0, new IllegalStateException());
        this.size = size;
    }

    /**
     * See {@link RandomIntegersGenerator}
     */
    public void setMin(final int min) {
        this.minValue = min;
    }

    /**
     * See {@link RandomIntegersGenerator}
     */
    public void setMax(final int max) {
        this.maxValue = max;
    }
}
