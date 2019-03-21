package todo.entities.level;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import todo.entities.BaseEntity;
import todo.entities.EntityVisitor;
import todo.entities.level.builders.MemoryAreaBuilder;

/**
 * This class represents an implementation of the {@link MemoryArea} interface.
 */
public final class MemoryAreaImpl extends BaseEntity implements MemoryArea {

    private final List<List<Optional<ValueBox>>> matrix;
    private final int rowsCount;
    private final int colsCount;

    private MemoryAreaImpl(final int rows, final int cols) {
        super();
        this.rowsCount = rows;
        this.colsCount = cols;
        this.matrix = new ArrayList<>();
        // Fill in the list of lists with all empty Optionals
        IntStream.range(0, this.rowsCount).forEach(i -> this.matrix.add(new ArrayList<>()));
        this.matrix.forEach(l -> l
                .addAll(Stream.of(Optional.<ValueBox>empty()).limit(this.colsCount).collect(Collectors.toList())));

    }

    @Override
    public <T> T visit(final EntityVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public void update(final float deltaTime) {
        // Do nothing
    }

    @Override
    public int getHorizontalSlotsCount() {
        return this.rowsCount;
    }

    @Override
    public int getVerticalSlotsCount() {
        return this.colsCount;
    }

    @Override
    public int getSlotsCount() {
        return this.rowsCount * this.colsCount;
    }

    @Override
    public Optional<ValueBox> getValueBox(final int x, final int y) {
        return this.matrix.get(y).get(x);
    }

    @Override
    public void setValueBox(final int x, final int y, final ValueBox valueBox) {
        this.matrix.get(y).set(x, Optional.of(valueBox));
    }

    @Override
    public void removeValueBox(final int x, final int y) {
        this.matrix.get(y).set(x, Optional.empty());
    }

    /**
     * This class is responsible for building the memory area.
     */
    public static final class Builder extends BaseEntity.Builder<Builder, MemoryArea>
            implements MemoryAreaBuilder<Builder> {

        private static final int DEFAULT_ROWS = 3;
        private static final int DEFAULT_COLS = 3;

        private int rows = DEFAULT_ROWS;
        private int cols = DEFAULT_COLS;

        @Override
        public Builder rows(final int rows) {
            this.rows = rows;
            return this;
        }

        @Override
        public Builder columns(final int columns) {
            this.cols = columns;
            return this;
        }

        @Override
        protected MemoryArea callConstructor() {
            return new MemoryAreaImpl(this.rows, this.cols);
        }
    }
}
