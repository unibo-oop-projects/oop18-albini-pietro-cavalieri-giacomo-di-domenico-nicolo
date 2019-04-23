package todo.model.level.inputs;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This version of the InputGenerator takes a {@link List} of initial
 * {@link Value} and if there are still empty {@link Value} it fills them with
 * random integers.
 */
public class RandomIntegersGenerator implements InputGenerator {
    private final List<Value> values;
    private int minValue;
    private int maxValue;

    public RandomIntegersGenerator(final List<Value> values) {
        Checks.require(!values.isEmpty(), IllegalArgumentException.class);
        this.values = Objects.requireNonNull(values);
    }

    @Override
    public List<Value> getNewInput() {
        Checks.require(this.maxValue >= this.minValue, IllegalStateException.class);
        return this.values.stream().map(val -> {
            if (!val.isPresent()) {
                return Value.number(new Random().nextInt(this.maxValue - this.minValue) + this.minValue);
            }
            return val;
        }).collect(Collectors.toList());
    }

    @Override
    public InputGenerator setMin(final int min) {
        this.minValue = min;
        return this;
    }

    @Override
    public InputGenerator setMax(final int max) {
        this.maxValue = max;
        return this;
    }
}
