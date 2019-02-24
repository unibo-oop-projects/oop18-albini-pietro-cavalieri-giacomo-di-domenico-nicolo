package todo.entities.tasks;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * This is a loopable task manager with a parallel task policy. Every task that
 * is in this manager will be run in sequence with all the others until they've
 * done.
 */
public final class ParallelLoopableTaskManager extends BaseLoopableTaskManager<List<LoopableTask>> {

    /**
     * Create a new parallel loopable task manager.
     */
    public ParallelLoopableTaskManager() {
        super(new LinkedList<>());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void tick(final double deltaTime) {
        // Using iterator so we can remove tasks on the go
        final Iterator<LoopableTask> iter = getContainer().iterator();
        while (iter.hasNext()) {
            final LoopableTask task = iter.next();
            if (!task.isDone()) {
                // Task can still run
                task.onTick(deltaTime);
            } else {
                // Task has done, remove it
                task.onDestroy();
                iter.remove();
            }
        }
    }
}
