package todo.entities.level;

import java.util.List;

import todo.entities.TaskAcceptingEntity;
import todo.entities.tasks.LoopableTaskManager;

/**
 * This interface represents a generic belt, without specifying the direction
 * (input/output).
 */
public interface Belt extends TaskAcceptingEntity<LoopableTaskManager> {
    /**
     * Get all the {@link ValueBox} associated with this belt.
     *
     * @return an immutable list of {@link ValueBox} associated with the belt
     */
    List<ValueBox> getValueBoxes();
}
