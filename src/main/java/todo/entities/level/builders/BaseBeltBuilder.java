package todo.entities.level.builders;

import java.util.Objects;

import com.badlogic.gdx.math.Vector2;

import todo.entities.BaseEntity;
import todo.entities.level.Belt;

/**
 * This abstract class is used to simplify the creation of the builders that
 * create the belts.
 *
 * @param <S> is the self type
 * @param <E> is the type of belt that will be built
 */
public abstract class BaseBeltBuilder<S extends BaseBeltBuilder<? extends S, E>, E extends Belt>
        extends BaseEntity.Builder<S, E> implements BeltBuilder<S, E> {

    private Vector2 endPos = Vector2.Zero;

    @SuppressWarnings("unchecked")
    @Override
    public S endPosition(final Vector2 endPosition) {
        this.endPos = Objects.requireNonNull(endPosition);
        return (S) this;
    }

    @Override
    protected E additionalBuild(final E entity) {
        entity.setEndPosition(this.endPos);
        return entity;
    }
}
