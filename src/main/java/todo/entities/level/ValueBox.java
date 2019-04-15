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
     * @param other the box to copy
     * @return a copy of this box
     */
    ValueBox cpy();
}
