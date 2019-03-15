package todo.entities.level;

import todo.entities.BaseEntity;
import todo.entities.EntityVisitor;
import todo.vm.Value;

/**
 * This class is an implementation of the {@link ValueBox} interface.
 */
public class ValueBoxImpl extends BaseEntity implements ValueBox {

    private final Value value;

    public ValueBoxImpl(final Value value) {
        this.value = value;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final float deltaTime) {
        // Do nothing
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Value getValue() {
        return this.value;
    }
}
