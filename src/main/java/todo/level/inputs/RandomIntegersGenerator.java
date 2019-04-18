package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.utils.Checks;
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
        Checks.require(this.maxValue > this.minValue, IllegalStateException.class);
        return IntStream.generate(() -> new Random().nextInt(this.maxValue - this.minValue + 1) + this.minValue)
                        .limit(this.size)
                        .mapToObj(Value::number)
                        .collect(Collectors.toList());
    }

    /**
     * @param size set the number of {@link Value} to be generated
     * @return this allowing for fluent construction
     */
    public RandomIntegersGenerator setSize(final int size) {
        Checks.require(size > 0, IllegalArgumentException.class);
        this.size = size;
        return this;
    }

    /**
     * Set the minimum {@link Value} to be generated
     *
     * @param min the minimum valid {@link Value}
     * @return this allowing for fluent construction
     */
    public RandomIntegersGenerator setMin(final int min) {
        this.minValue = min;
        return this;
    }

    /**
     * Set the maximum {@link Value} to be generated
     *
     * @param max the maximum valid {@link Value}
     * @return this allowing for fluent construction
     */
    public RandomIntegersGenerator setMax(final int max) {
        this.maxValue = max;
        return this;
    }

    protected int getMax() {
        return this.maxValue;
    }

    protected int getMin() {
        return this.minValue;
    }

    protected int getSize() {
        return this.size;
    }
}
