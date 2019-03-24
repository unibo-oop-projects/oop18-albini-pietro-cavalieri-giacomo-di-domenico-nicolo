package todo.entities.level;

import todo.entities.EntityVisitor;
import todo.entities.level.builders.BaseBeltBuilder;

/**
 * This class represents an implementation of the {@link OutputBelt} interface.
 */
public final class OutputBeltImpl extends BaseBelt implements OutputBelt {

    private OutputBeltImpl() {
        super();
    }

    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void enqueue(final ValueBox valueBox) {
        super.getModifiableCollection().add(valueBox);
    }

    /**
     * This class is responsible for building the output belt.
     */
    public static final class Builder extends BaseBeltBuilder<Builder, OutputBelt> {
        @Override
        protected OutputBelt callConstructor() {
            return new OutputBeltImpl();
        }
    }
}
