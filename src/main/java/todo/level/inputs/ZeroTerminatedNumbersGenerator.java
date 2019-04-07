package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.utils.Checks;
import todo.vm.Value;

/**
 * This version of the {@link InputGenerator} creates a series of number
 * {@link Value} with zeros scattered inside.
 */
public class ZeroTerminatedNumbersGenerator extends RandomIntegersGenerator implements InputGenerator {
    private static final double ZERO_CHANCE = 0.3;

    @Override
    public List<Value> getNewInput() {
        Checks.require(this.maxValue > this.minValue, IllegalStateException.class);
        final List<Value> list = IntStream.generate(
                () -> new Random().nextInt(this.maxValue - this.minValue + 1) + this.minValue)
                                          .limit(this.size)
                                          .map(i -> {
                                              if (new Random().nextDouble() <= ZERO_CHANCE) {
                                                  return 0;
                                              }
                                              return i;
                                          })
                                          .mapToObj(Value::number)
                                          .collect(Collectors.toList());
        if (!list.contains(Value.number(0))) {
            list.set(new Random().nextInt(list.size()), Value.number(0));
        }
        return list;
    }
}