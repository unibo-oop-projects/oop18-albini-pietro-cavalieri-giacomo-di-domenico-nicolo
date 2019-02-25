package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

/**
 * This functional interface models an input generator. It has different
 * implementations for different input cases, collected in the {@link InputType}
 * enumeration.
 */
@FunctionalInterface
public interface InputGenerator {
    /**
     * @return a new list of inputs.
     */
    List<Value> getNewInput();
}
