package todo.entities.level.builders;

import com.badlogic.gdx.math.Vector2;

import todo.entities.EntityBuilder;
import todo.entities.level.Belt;

/**
 * This interface represents a builder to create {@link Belt} objects.
 *
 * @param <S> is the self type
 * @param <E> is the type of belt to be built
 */
public interface BeltBuilder<S extends BeltBuilder<? extends S, E>, E extends Belt> extends EntityBuilder<S, E> {
    /**
     * Set the end position of the belt, where the value boxes will stop.
     * 
     * @param endPosition is the end position of the belt
     * @return the builder
     */
    S endPosition(Vector2 endPosition);
}
