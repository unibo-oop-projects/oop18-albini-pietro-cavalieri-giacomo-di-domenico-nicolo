package todo.entities.level;

import todo.entities.Entity;
import todo.vm.Value;

/**
 * This interface represents a {@link Value} as a box.
 */
public interface ValueBox extends Entity {
    /**
     * @return the value represented by the box
     */
    Value getValue();

    /**
     * Update the content of this box.
     *
     * @param value the new value of this box
     */
    void setValue(Value value);

    /**
     * @param other the box to copy
     * @return a copy of this box
     */
    ValueBox cpy();
}
