package todo.entities.level;

import java.util.List;

import todo.entities.Entity;

/**
 * This interface represents a generic belt, without specifying the direction
 * (input/output).
 */
public interface Belt extends Entity {
    /**
     * Get all the {@link ValueBox} associated with this belt.
     *
     * @return a list of {@link ValueBox} associated with the belt
     */
    List<ValueBox> getValueBoxes();
}
