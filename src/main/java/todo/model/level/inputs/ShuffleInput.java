package todo.model.level.inputs;

import java.util.Collections;
import java.util.List;

import todo.vm.Value;

/**
 * This modifier shuffles the input.
 */
public class ShuffleInput extends AbstractInputModifier {

    @Override
    protected List<Value> modify(final List<Value> input) {
        Collections.shuffle(input);
        return input;
    }

}
