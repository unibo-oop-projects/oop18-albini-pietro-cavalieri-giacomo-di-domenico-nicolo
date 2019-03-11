package todo.entities.level;

import java.util.Optional;

import com.badlogic.gdx.math.Vector2;

import todo.entities.TaskAcceptingEntity;
import todo.entities.tasks.SequentialLoopableTaskManager;

/**
 * This interface represents a player that has a
 * {@link SequentialLoopableTaskManager} that can accept a
 * {@link todo.entities.tasks.LoopableTask}. The player has a hand, that can
 * hold a {@link todo.entities.ValueBox}.
 */
public interface Player extends TaskAcceptingEntity<SequentialLoopableTaskManager> {
    /**
     * @return the {@link ValueBox} in the player's hand, if present
     */
    Optional<ValueBox> getHand();

    /**
     * Set the player's hand to hold the specified {@link ValueBox}.
     *
     * @param valueBox is the {@link ValueBox} to be held by the player's hand
     */
    void setHand(ValueBox valueBox);

    /**
     * Move the player to the specified location by adding a job to its manager.
     *
     * @param position is the target position
     * @param duration is the duration of the animation in seconds
     */
    void moveTo(Vector2 position, float duration);

    /**
     * Discard the player's hand. If the hand is empty, this method does nothing.
     */
    void discardHand();

    /**
     * @return the player's current height
     */
    float getHeight();

    /**
     * Set the player's height above ground. The player's shadow will remain still,
     * while the player will go up and down. This method will add a task to the
     * player's manager.
     *
     * @param height   is the new height of the player
     * @param duration is the duration of the animation in seconds
     */
    void setHeight(float height, float duration);
}
