package todo.entities.level;

import todo.entities.BaseEntity;
import todo.entities.EntityVisitor;
import todo.entities.level.builders.FloorBuilder;

public final class FloorImpl extends BaseEntity implements Floor {

    private final float width;
    private final float height;

    private FloorImpl(final float width, final float height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public float getWidth() {
        return this.width;
    }

    @Override
    public float getHeight() {
        return this.height;
    }

    public static final class Builder extends BaseEntity.Builder<Builder, Floor> implements FloorBuilder<Builder> {
        private float width;
        private float height;

        @Override
        public Builder size(final float width, final float height) {
            this.width = width;
            this.height = height;
            return this;
        }

        @Override
        protected Floor callConstructor() {
            if (this.width <= 0) {
                throw new IllegalArgumentException("Width can't be negative");
            }
            if (this.height <= 0) {
                throw new IllegalArgumentException("Height can't be negative");
            }
            return new FloorImpl(this.width, this.height);
        }
    }
}
