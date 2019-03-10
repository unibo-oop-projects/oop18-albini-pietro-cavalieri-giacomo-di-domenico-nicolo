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
public class ZeroTerminatedStringsGenerator implements InputGenerator {

    private static final double ZERO_CHANCE = 0.2;
    private int size;
    private int minValue;
    private int maxValue;

    @Override
    public List<Value> getNewInput() {
        require(this.size > 0, new IllegalStateException());
        require(this.maxValue > this.minValue, new IllegalStateException());
        return IntStream.generate(() -> new Random().nextInt(this.maxValue - this.minValue + 1) + this.minValue)
                .limit(this.size).map(i -> {
                    if (new Random().nextDouble() <= ZERO_CHANCE) {
                        return 0;
                    }
                    return i;
                }).mapToObj(Value::number).collect(Collectors.toList());
    }

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }

    @Override
    public void setSize(final int size) {
        this.size = size;
    }

    @Override
    public void setRange(final int min, final int max) {
        this.minValue = min;
        this.maxValue = max;
    }
}
