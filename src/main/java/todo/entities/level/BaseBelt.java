package todo.entities.level;

import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import todo.entities.BaseTaskAcceptingEntity;
import todo.entities.tasks.LoopableTaskManager;
import todo.entities.tasks.ParallelLoopableTaskManager;

/**
 * This abstract class represents a generic belt implementation.
 *
 */
public abstract class BaseBelt extends BaseTaskAcceptingEntity<LoopableTaskManager> implements Belt {
    private final LoopableTaskManager manager;
    private final Deque<ValueBox> boxes;

    protected BaseBelt() {
        super();
        this.manager = new ParallelLoopableTaskManager();
        this.boxes = new LinkedList<>();
    }

    @Override
    public final LoopableTaskManager getLoopableTaskManager() {
        return this.manager;
    }

    @Override
    public final List<ValueBox> getValueBoxes() {
        return this.boxes.stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
    }

    /**
     * Get a reference to the modifiable collection for internal use
     *
     * @return the {@link Deque} that holds the {@link ValueBox}.
     */
    protected Deque<ValueBox> getModifiableCollection() {
        return this.boxes;
    }
}
