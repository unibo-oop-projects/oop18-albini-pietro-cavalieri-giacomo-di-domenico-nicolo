package todo.entities.level;

import java.util.List;

import com.badlogic.gdx.math.Vector2;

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

    /**
     * @return the end position of the belt, where the {@link ValueBox} will stop
     */
    Vector2 getEndPosition();

    /**
     * Set the end position of the belt, where the {@link ValueBox} will stop.
     *
     * @param end is the end position of the belt
     */
    void setEndPosition(Vector2 end);
}
