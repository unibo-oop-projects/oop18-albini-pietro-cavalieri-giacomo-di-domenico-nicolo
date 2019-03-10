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

    private int size;
    private int minValue;
    private int maxValue;

    @Override
    public List<Value> getNewInput() {
        require(this.size > 0, new IllegalStateException());
        require(this.maxValue > this.minValue, new IllegalStateException());
        return IntStream.generate(() -> new Random().nextInt(this.maxValue - this.minValue + 1) + this.minValue)
                .limit(this.size).mapToObj(Value::number).collect(Collectors.toList());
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

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }
}
