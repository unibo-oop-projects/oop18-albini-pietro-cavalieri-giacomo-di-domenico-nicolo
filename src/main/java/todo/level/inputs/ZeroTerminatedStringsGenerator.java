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

    private final int range;

    public ZeroTerminatedStringsGenerator(final int range) {
        this.range = range;
    }

    @Override
    public List<Value> getNewInput(final int limit) {
        IntStream stream = IntStream.empty();
        for (int i = 0; i < limit; i++) {
            stream = IntStream.concat(stream,
                    IntStream.generate(() -> new Random().nextInt(this.range)).filter(j -> j != 0).limit(limit));
            stream = IntStream.concat(stream, IntStream.of(0));
        }
        return stream.mapToObj(Value::number).collect(Collectors.toList());
    }
}
