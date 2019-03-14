package todo.level.inputs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import todo.vm.Value;

public class ZeroTerminatedStringsGenerator implements InputGenerator {

    private static final List<String> WORDS = Collections
            .unmodifiableList(Arrays.asList("HI", "HOW", "ARE", "YOU", "THANKS", "FOR", "PLAYING", "TODO"));
    private int size;

    @Override
    public List<Value> getNewInput() {
        require(this.size > 0 && this.size < WORDS.size(), new IllegalStateException());
        final List<Integer> inputs = new ArrayList<>();
        WORDS.stream().limit(this.size).forEach(str -> {
            str.chars().forEach(inputs::add);
            inputs.add(0);
        });
        return inputs.stream().map(elem -> {
            if (elem == 0) {
                return Value.number(elem);
            }
            final char value = (char) elem.intValue();
            return Value.ascii(value);
        }).collect(Collectors.toList());
    }

    /**
     * See {@link RandomNaturalsGenerator}
     */
    public void setSize(final int size) {
        this.size = size;
    }

    private void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }

}
