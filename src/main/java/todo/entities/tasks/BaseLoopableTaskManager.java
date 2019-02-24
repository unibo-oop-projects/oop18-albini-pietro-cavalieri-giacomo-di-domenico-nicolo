package todo.entities.tasks;

import java.util.Collection;

/**
 * This abstract class represents the base skeleton for a loopable task manager,
 * that takes a generic collection of loopable tasks. The getter/setter methods
 * are already implemented; the other methods must be implemented by the class
 * that extends this one.
 *
 * This class also offers a protected {@link #getContainer()} method that allows
 * the subclasses to get the container that has been created as a constructor
 * parameter.
 *
 * @param <T> is the {@link java.util.Collection} of
 *        {@link todo.entities.tasks.LoopableTask} that will hold the tasks.
 */
public abstract class BaseLoopableTaskManager<T extends Collection<LoopableTask>> implements LoopableTaskManager {

    private final T container;

    /**
     * Create a new base loopable task manager with the given task container
     * 
     * @param container is a collection of tasks
     */
    public BaseLoopableTaskManager(final T container) {
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void add(final LoopableTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        this.container.add(task);
        task.onInit();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void remove(final LoopableTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        task.onDestroy();
        this.container.remove(task);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeAll() {
        this.container.stream().forEach(LoopableTask::onDestroy);
        this.container.clear();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getTasksCount() {
        return this.container.size();
    }

    /**
     * Get the container used for storing the tasks.
     * 
     * @return the task container
     */
    protected T getContainer() {
        return this.container;
    }
}
