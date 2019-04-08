package todo.drawables.level.ui;

import java.util.Iterator;
import java.util.List;

/**
 * This interface represents an infinite iterator that produces a sequence of
 * integers. It can be reset and forced to output a series of elements as first
 * ones.
 */
interface LabelsGenerator extends Iterator<Integer> {
    /**
     * Reset the labels generator.
     */
    void reset();

    /**
     * Set the first elements that should be produced by the labels generator.
     * 
     * @param elements is the list of elements to be produced first
     */
    void setFirstElements(List<Integer> elements);
}
