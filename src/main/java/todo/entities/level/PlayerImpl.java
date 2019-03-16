package todo.entities.level;

import java.util.Optional;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Vector2;

import todo.entities.BaseEntity;
import todo.entities.BaseTaskAcceptingEntity;
import todo.entities.EntityVisitor;
import todo.entities.level.builders.PlayerBuilder;
import todo.entities.tasks.QueuedLoopableTaskManager;
import todo.entities.tasks.SequentialLoopableTaskManager;
import todo.entities.tasks.common.InterpolateTask;
import todo.entities.tasks.common.Vector2InterpolateTask;

/**
 * This class represents a {@link Player} in the game.
 */
public final class PlayerImpl extends BaseTaskAcceptingEntity<SequentialLoopableTaskManager> implements Player {

    private static final float DEFAULT_HEIGHT = 128f;

    private final QueuedLoopableTaskManager taskManager;
    private Optional<ValueBox> hand;
    private float height;

    private PlayerImpl() {
        super();
        this.taskManager = new QueuedLoopableTaskManager();
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void fallbackUpdate(final float deltaTime) {
        setPosition(getPosition().add(100 * deltaTime, 0));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SequentialLoopableTaskManager getLoopableTaskManager() {
        return this.taskManager;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<ValueBox> getHand() {
        return this.hand;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setHand(final ValueBox valueBox) {
        this.hand = Optional.of(valueBox);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void discardHand() {
        this.hand = Optional.empty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void moveTo(final Vector2 position, final float duration) {
        getLoopableTaskManager().add(new Vector2InterpolateTask(getPosition(), position, p -> setPosition(p), duration,
                Interpolation.linear));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public float getHeight() {
        return this.height;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setHeight(final float height, final float duration) {
        getLoopableTaskManager().add(new InterpolateTask<Float>((f, t, a, i) -> i.apply(f, t, a), this.height, height,
                h -> this.height = h, duration, Interpolation.linear));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    /**
     * This class is responsible for building the player.
     */
    public static class Builder extends BaseEntity.Builder<Builder, Player> implements PlayerBuilder<Builder> {
        Optional<ValueBox> hand = Optional.empty();

        /**
         * {@inheritDoc}
         */
        @Override
        public Builder hand(final ValueBox valueBox) {
            this.hand = Optional.of(valueBox);
            return this;
        }

        @Override
        protected Player additionalBuild(final Player p) {
            this.hand.ifPresent(h -> p.setHand(this.hand.get()));
            return p;
        }

        @Override
        protected Player callConstructor() {
            return new PlayerImpl();
        }
    }
}
