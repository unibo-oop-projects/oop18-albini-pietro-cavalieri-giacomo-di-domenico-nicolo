package todo.level.inputs;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import todo.vm.Value;

public class ZeroTerminatedStringsGenerator implements InputGenerator {

    private static final List<String> WORDS = Collections
            .unmodifiableList(Arrays.asList("hi", "how", "are", "you", "doing", "thanks", "for", "playing", "todo"));
    private int size;

    @Override
    public List<Value> getNewInput() {
        require(this.size > 0 && this.size < WORDS.size(), new IllegalStateException());
        final IntStream chars = IntStream.empty();
        WORDS.stream().limit(this.size).forEach(str -> {
            IntStream.concat(chars, str.chars());
            IntStream.concat(chars, IntStream.of(0));
        });
        return chars.mapToObj(elem -> {
            if (elem == 0) {
                return Value.number(elem);
            }
            final char value = (char) elem;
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
