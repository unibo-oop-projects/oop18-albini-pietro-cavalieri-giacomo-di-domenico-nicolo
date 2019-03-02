package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

/**
 * This functional interface models an input generator. It has different
 * implementations for different input cases.
 */
@FunctionalInterface
public interface InputGenerator {
    /**
     * @param limit how many series of {@link Value} the new input is going to
     *              contain
     * @return a new input as a list of {@link Value}
     */
    List<Value> getNewInput(int limit);
}
