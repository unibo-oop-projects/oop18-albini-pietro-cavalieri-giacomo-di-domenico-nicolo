/**
 *
 */
package todo.entities;

import java.util.Objects;
import java.util.Optional;

import com.badlogic.gdx.math.Vector2;

/**
 * This class represents the base skeleton for an entity.
 */
public abstract class BaseEntity implements Entity {
    private Vector2 position;
    private double rotation;
    private Vector2 scale;
    private Optional<Entity> parent;

    protected BaseEntity() {

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final Vector2 getPosition() {
        return this.position.cpy();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setPosition(final Vector2 position) {
        this.position = Objects.requireNonNull(position).cpy();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final double getRotation() {
        return this.rotation;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setRotation(final double radians) {
        this.rotation = radians;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final Vector2 getScale() {
        return this.scale.cpy();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setScale(final Vector2 scale) {
        this.scale = Objects.requireNonNull(scale).cpy();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final Vector2 getRelativePosition() {
        return this.parent.isPresent() ? this.position.cpy().sub(this.parent.get().getPosition()) : getPosition();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setRelativePosition(final Vector2 relativePosition) {
        if (this.parent.isPresent()) {
            setPosition(this.parent.get().getPosition().add(relativePosition));
        } else {
            setPosition(relativePosition);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final double getRelativeRotation() {
        return this.parent.isPresent() ? this.rotation - this.parent.get().getRotation() : getRotation();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setRelativeRotation(final double relativeRadians) {
        if (this.parent.isPresent()) {
            this.rotation = this.parent.get().getRotation() + relativeRadians;
        } else {
            setRotation(relativeRadians);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final Vector2 getRelativeScale() {
        if (this.parent.isPresent()) {
            final Vector2 parentScale = this.parent.get().getScale();
            return !parentScale.isZero() ? new Vector2(this.scale.x / parentScale.x, this.scale.y / parentScale.y)
                    : Vector2.Zero;
        } else {
            return getScale();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setRelativeScale(final Vector2 relativeScale) {
        if (this.parent.isPresent()) {
            this.scale = this.parent.get().getScale().scl(relativeScale);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final Optional<Entity> getParent() {
        return this.parent;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void setParent(final Entity parentEntity) {
        // Null-checking is done by Optional.of
        this.parent = Optional.of(parentEntity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public final void removeParent() {
        this.parent = Optional.empty();
    }

    public static abstract class Builder<B extends Builder<B, T>, T extends BaseEntity> {
        private static Vector2 ONE = new Vector2(1, 1);

        private Vector2 position = Vector2.Zero;
        private boolean isPositionRelative = false;
        private double rotation = 0d;
        private boolean isRotationRelative = false;
        private Vector2 scale = ONE;
        private boolean isScaleRelative = false;
        private Optional<Entity> parent = Optional.empty();

        public final B position(final Vector2 position) {
            this.position = position;
            this.isPositionRelative = false;
            return (B) this;
        }

        public final B rotation(final double radians) {
            this.rotation = radians;
            this.isRotationRelative = false;
            return (B) this;
        }

        public final B scale(final Vector2 scale) {
            this.scale = scale;
            this.isScaleRelative = false;
            return (B) this;
        }

        public final B relativePosition(final Vector2 position) {
            this.position = position;
            this.isPositionRelative = true;
            return (B) this;
        }

        public final B relativeRotation(final double radians) {
            this.rotation = radians;
            this.isRotationRelative = true;
            return (B) this;
        }

        public final B relativeScale(final Vector2 scale) {
            this.scale = scale;
            this.isScaleRelative = true;
            return (B) this;
        }

        public final B parent(final Entity parent) {
            this.parent = Optional.of(parent);
            return (B) this;
        }

        protected abstract T callConstructor();

        public T build() {
            final T built = callConstructor();
            if (this.parent.isPresent()) {
                built.setParent(this.parent.get());
            }
            if (this.isPositionRelative) {
                built.setRelativePosition(this.position);
            } else {
                built.setPosition(this.position);
            }
            if (this.isRotationRelative) {
                built.setRelativeRotation(this.rotation);
            } else {
                built.setRotation(this.rotation);
            }
            if (this.isScaleRelative) {
                built.setRelativeScale(this.scale);
            } else {
                built.setScale(this.scale);
            }
            return built;
        }
    }
}
