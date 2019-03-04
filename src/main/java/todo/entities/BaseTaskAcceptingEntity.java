package todo.entities;

import todo.entities.tasks.LoopableTaskManager;

public abstract class BaseTaskAcceptingEntity<M extends LoopableTaskManager> extends BaseEntity
        implements TaskAcceptingEntity<M> {

    protected BaseTaskAcceptingEntity() {
        super();
    }

    @Override
    public void update(final double deltaTime) {
        final LoopableTaskManager manager = getLoopableTaskManager();
        if (manager.getTasksCount() == 0) {
            fallbackUpdate(deltaTime);
        } else {
            manager.tick(deltaTime);
        }
    }
}
