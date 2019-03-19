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

    @Override
    public List<Value> getNewInput() {
        final List<Integer> inputs = new ArrayList<>();
        WORDS.forEach(str -> {
            str.chars().forEach(inputs::add);
            inputs.add(0);
        });
        return inputs.stream()
                     .map(elem -> {
                         if (elem == 0) {
                             return Value.number(elem);
                         }
                         final char value = (char) elem.intValue();
                         return Value.ascii(value);
                     })
                     .collect(Collectors.toList());
    }
}
