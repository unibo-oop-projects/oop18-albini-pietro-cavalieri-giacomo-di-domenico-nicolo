package todo.entities.level;

import java.util.Optional;

import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Vector2;

import todo.drawables.screens.ResolutionManagerImpl;
import todo.entities.BaseEntity;
import todo.entities.BaseTaskAcceptingEntity;
import todo.entities.EntityVisitor;
import todo.entities.level.builders.PlayerBuilder;
import todo.entities.tasks.QueuedLoopableTaskManager;
import todo.entities.tasks.SequentialLoopableTaskManager;
import todo.entities.tasks.common.FloatInterpolateTask;
import todo.entities.tasks.common.Vector2InterpolateTask;

/**
 * This class represents a {@link Player} in the game.
 */
public final class PlayerImpl extends BaseTaskAcceptingEntity<SequentialLoopableTaskManager> implements Player {
    private static final float DEFAULT_HEIGHT = 128f;

    private final QueuedLoopableTaskManager taskManager;
    private Optional<ValueBox> hand;
    private float height;
    private final float valueBoxSize;

    private PlayerImpl() {
        super();
        this.taskManager = new QueuedLoopableTaskManager();
        this.hand = Optional.empty();
        this.height = DEFAULT_HEIGHT;
        this.valueBoxSize = ResolutionManagerImpl.getInstance()
                                                 .getCurrentAspectRatio()
                                                 .getManifest()
                                                 .getScaledValueBoxSize();
    }

    @Override
    public void fallbackUpdate(final float deltaTime) {
        // Do nothing
    }

    @Override
    public SequentialLoopableTaskManager getLoopableTaskManager() {
        return this.taskManager;
    }

    @Override
    public Optional<ValueBox> getHand() {
        return this.hand;
    }

    @Override
    public void setHand(final ValueBox valueBox) {
        this.hand = Optional.of(valueBox);
        valueBox.setParent(this);
        valueBox.setRelativePosition(new Vector2(0f, -this.valueBoxSize + getHeight()));
    }

    @Override
    public void discardHand() {
        this.hand = Optional.empty();
    }

    @Override
    public void moveTo(final Vector2 position, final float duration) {
        getLoopableTaskManager().add(new Vector2InterpolateTask(getPosition(), position, p -> setPosition(p), duration,
                Interpolation.linear));
    }

    @Override
    public float getHeight() {
        return this.height;
    }

    @Override
    public void setHeight(final float height, final float duration) {
        final Optional<Vector2> handRelativePosition = this.hand.map(h -> h.getRelativePosition());
        getLoopableTaskManager().add(new FloatInterpolateTask(this.height, height, h -> {
            this.height = h;
            this.hand.ifPresent(hand -> hand.setRelativePosition(handRelativePosition.get()));
        }, duration, Interpolation.linear));
    }

    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    /**
     * This class is responsible for building the player.
     */
    public static final class Builder extends BaseEntity.Builder<Builder, Player> implements PlayerBuilder<Builder> {
        private Optional<ValueBox> hand = Optional.empty();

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
