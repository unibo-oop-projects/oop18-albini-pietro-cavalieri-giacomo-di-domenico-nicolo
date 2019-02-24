package todo.entities.tasks;

/**
 * This interface, if implemented, allows an entity to have a loopable task
 * manager.
 */
public interface LoopableTaskAcceptor {
    /**
     * Get an instance of a loopable task manager.
     * 
     * @return the loopable task manager
     */
    LoopableTaskManager getLoopableTaskManager();
}
