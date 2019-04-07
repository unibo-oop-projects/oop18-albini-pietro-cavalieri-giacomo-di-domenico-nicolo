package todo.drawables.level.ui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class LabelsGeneratorImpl implements LabelsGenerator {
    private List<Integer> firstElements;
    private Iterator<Integer> firstElementsIterator;
    private int current;

    public LabelsGeneratorImpl() {
        this.firstElements = new ArrayList<>();
        this.firstElementsIterator = Collections.emptyIterator();
        this.current = 0;
    }

    @Override
    public boolean hasNext() {
        return true;
    }

    @Override
    public Integer next() {
        if (this.firstElementsIterator.hasNext()) {
            return this.firstElementsIterator.next();
        } else {
            // Find the first gap in the first elements and reuse it
            while (this.firstElements.contains(this.current)) {
                this.current++;
            }
            return this.current;
        }
    }

    @Override
    public void reset() {
        this.current = 0;
        this.firstElementsIterator = this.firstElements.iterator();
    }

    @Override
    public void setFirstElements(final List<Integer> elements) {
        this.firstElements = new ArrayList<>(Objects.requireNonNull(elements));
        this.firstElementsIterator = this.firstElements.iterator();
    }
}
