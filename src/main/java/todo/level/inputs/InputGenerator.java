package todo.level.inputs;

import java.util.List;

import todo.vm.Value;

/**
 * This interface models an input generator. It has different implementations
 * for different input cases.
 */
public interface InputGenerator {
    /**
     * @return a new input as a list of {@link Value}
     */
    List<Value> getNewInput();

    /**
     * @param size set the number of {@link Value} to be generated
     */
    void setSize(int size);

    /**
     * Set the range of {@link Value} to be generated, could be both ASCII chars or
     * Integers
     *
     * @param min the minimum valid {@link Value}
     * @param max the maximum valid {@link Value}
     */
    void setRange(int min, int max);
}
