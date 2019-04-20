package todo.level.inputs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import todo.vm.Value;

public class ZeroTerminatedStringsGenerator implements InputGenerator {
    private static final List<String> WORDS = Arrays.asList("HI", "HOW", "ARE", "YOU", "THANKS", "FOR", "PLAYING",
            "TODO");

    @Override
    public List<Value> getNewInput() {
        final List<Integer> inputs = new ArrayList<>();
        Collections.shuffle(WORDS);
        WORDS.forEach(str -> {
            str.chars().forEach(inputs::add);
            inputs.add(0);
        });
        return inputs.stream().map(elem -> {
            if (elem == 0) {
                return Value.number(elem);
            }
            return Value.ascii((char) elem.intValue());
        }).collect(Collectors.toList());
    }

    @Override
    public void setInitialValues(final List<Value> values) {
        // There is no setting of initial values for this generator
    }
}
