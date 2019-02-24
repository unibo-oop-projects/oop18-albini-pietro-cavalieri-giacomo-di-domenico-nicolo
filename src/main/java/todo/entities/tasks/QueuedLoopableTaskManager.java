package todo.entities.tasks;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Optional;

/**
 * This is a loopable task manager with a queued task policy. That means that
 * only one task is run each frame, i.e. the first not-yet-done task inserted.
 * When that task has done, the next one gets run.
 */
public final class QueuedLoopableTaskManager extends BaseLoopableTaskManager<Deque<LoopableTask>>
        implements SequentialLoopableTaskManager {

    /**
     * Create a new queued loopable task manager.
     */
    public QueuedLoopableTaskManager() {
        super(new LinkedList<>());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void tick(final double deltaTime) {
        // Get the task at the top of the queue
        final Optional<LoopableTask> toBeRun = getCurrentTask();
        if (toBeRun.isPresent()) {
            if (!toBeRun.get().isDone()) {
                // It hasn't done yet, run it
                toBeRun.get().onTick(deltaTime);
            } else {
                // It's done, dequeue it
                getContainer().poll();
            }
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void switchToTask(final LoopableTask task) {
        // Remove the currently running task
        abortCurrentTask();
        // Force the insertion/move of the specified task to the head
        getContainer().remove(task);
        getContainer().addFirst(task);
        task.onInit();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void abortCurrentTask() {
        // Remove the currently running task
        final Optional<LoopableTask> currentTask = getCurrentTask();
        if (currentTask.isPresent()) {
            currentTask.get().onDestroy();
            getContainer().remove(currentTask.get());
        }
    }

    private Optional<LoopableTask> getCurrentTask() {
        return Optional.ofNullable(getContainer().peek());
    }
}
