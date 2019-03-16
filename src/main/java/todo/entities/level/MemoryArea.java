package todo.entities.level;

import java.util.Optional;

import todo.entities.Entity;

/**
 * This interface represents a memory area: in this rectangle-shaped zone the
 * player can read and write a {@link ValueBox}.
 */
public interface MemoryArea extends Entity {
    /**
     * @return the number of horizontal slots
     */
    int getHorizontalSlotsCount();

    /**
     * @return the number of vertical slots
     */
    int getVerticalSlotsCount();

    /**
     * @return the total number of slots
     */
    int getSlotsCount();

    /**
     * Get the {@link ValueBox} stored in the specified cell, if present.
     *
     * @param x is the X coordinate of the cell, with 0 on the left
     * @param y is the Y coordinate of the cell, with 0 on the top
     * @return the {@link ValueBox} in the specified cell, if present
     */
    Optional<ValueBox> getValueBox(int x, int y);

    /**
     * Set the specified cell to the specified {@link ValueBox}.
     *
     * @param x        is the X coordinate of the cell, with 0 on the left
     * @param y        is the Y coordinate of the cell, with 0 on the top
     * @param valueBox is the {@link ValueBox} that will be put in the specified
     *                 cell
     */
    void setValueBox(int x, int y, ValueBox valueBox);

    /**
     * Empty the specified cell.
     * 
     * @param x is the X coordinate of the cell, with 0 on the left
     * @param y is the Y coordinate of the cell, with 0 on the top
     */
    void removeValueBox(int x, int y);
}
