package todo.model.level.inputs;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import todo.vm.Value;

/**
 * This modifier shuffles the input.
 */
public class ShuffleInput extends AbstractInputModifier {

    @Override
    protected List<Value> modify(final List<Value> input, final Optional<Integer> minCount) {
        // Shuffle doesn't use minCount
        Collections.shuffle(input);
        return input;
    }

}
