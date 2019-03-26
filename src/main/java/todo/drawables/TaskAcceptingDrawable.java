package todo.drawables;

import todo.entities.Entity;
import todo.entities.tasks.LoopableTaskAcceptor;
import todo.entities.tasks.LoopableTaskManager;

/**
 * This interface represents a drawable which can accept tasks via a task
 * manager.
 *
 * @param <E> is the entity associated with the drawable
 * @param <M> is the loopable task manager interface that the drawable will have
 */
public interface TaskAcceptingDrawable<E extends Entity, M extends LoopableTaskManager>
        extends Drawable<E>, LoopableTaskAcceptor<M> {
    /**
     * This method is called each frame when a task accepting drawable has no tasks
     * in its manager.
     */
    void fallbackDraw();
}
