package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

/**
 * This functional interface models an input generator. It has different
 * implementations for different input cases.
 */
public interface InputGenerator {
    /**
     * @return a new input as a list of {@link Value}
     */
    List<Value> getNewInput();

    /**
     * @param values set the initial values for this generator
     */
    public void setInitialValues(List<Value> values);
}
