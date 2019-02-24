package todo.entities.tasks;

/**
 * This interface is the base skeleton for a loopable task, which is a piece of
 * code that runs every frame until it's done.
 */
public interface LoopableTask {
    /**
     * This method gets called when the task is added to the task manager.
     */
    void onInit();

    /**
     * This method gets called every frame update.
     *
     * @param deltaTime represents the time in seconds since the last frame
     */
    void onTick(double deltaTime);

    /**
     * This method gets called when the task has done or gets manually removed by
     * the task manager.
     */
    void onDestroy();

    /**
     * This method gets called right before the onTick method by the manager.
     *
     * @return true if the task has done (the manager will then remove it),
     *         otherwise false
     */
    boolean isDone();
}
