package todo.level.inputs;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This version of the InputGenerator creates a list of random integer
 * {@link Value}.
 */
public class RandomIntegersGenerator implements InputGenerator {
    private List<Value> values;
    private int minValue;
    private int maxValue;

    @Override
    public void setInitialValues(final List<Value> values) {
        this.values = Objects.requireNonNull(values);
    }

    @Override
    public List<Value> getNewInput() {
        Checks.require(this.maxValue > this.minValue, IllegalStateException.class);
        return this.values.stream().map(val -> {
            if (!val.isPresent()) {
                return Value.number(new Random().nextInt(this.maxValue - this.minValue) + this.minValue);
            }
            return val;
        }).collect(Collectors.toList());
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
}
