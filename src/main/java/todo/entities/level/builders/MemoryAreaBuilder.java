package todo.entities.level.builders;

import todo.entities.EntityBuilder;
import todo.entities.level.MemoryArea;

/**
 * This interface represents a builder to create {@link MemoryArea} objects.
 *
 * @param <S> is the self type
 */
public interface MemoryAreaBuilder<S extends MemoryAreaBuilder<? extends S>> extends EntityBuilder<S, MemoryArea> {
    /**
     * Set the number of rows that the memory area will have.
     *
     * @param rows is the number of rows
     * @return the builder
     */
    S rows(int rows);

    /**
     * Set the number of columns that the memory area will have.
     *
     * @param columns is the number of columns
     * @return the builder
     */
    S columns(int columns);
}
