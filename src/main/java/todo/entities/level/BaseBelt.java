package todo.entities.level;

import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.badlogic.gdx.math.Vector2;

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
    private Vector2 endPos;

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

    @Override
    public final Vector2 getEndPosition() {
        return this.endPos;
    }

    @Override
    public final void setEndPosition(final Vector2 end) {
        this.endPos = end;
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
