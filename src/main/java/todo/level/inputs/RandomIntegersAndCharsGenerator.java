package todo.level.inputs;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.utils.Checks;
import todo.vm.Value;

public class RandomIntegersAndCharsGenerator extends RandomIntegersGenerator implements InputGenerator {

    @Override
    public List<Value> getNewInput() {
        Checks.require(super.getMax() > super.getMin(), IllegalStateException.class);
        return IntStream.generate(() -> new Random().nextInt(super.getMax() - super.getMin() + 1) + super.getMin())
                        .limit(super.getSize())
                        .mapToObj(i -> new Random().nextInt() < 0.7 ? Value.number(i) : Value.ascii((char) (i + 65)))
                        .collect(Collectors.toList());
    }

}
