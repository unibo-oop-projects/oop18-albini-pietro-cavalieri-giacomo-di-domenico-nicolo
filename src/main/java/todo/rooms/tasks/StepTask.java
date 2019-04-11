package todo.rooms.tasks;

import java.util.ArrayList;
import java.util.List;

import todo.controller.ExecutionController;
import todo.entities.tasks.LoopableTask;
import todo.rooms.Room;
import todo.vm.Action;

public class StepTask extends AbstractRoomTask {
    private final List<LoopableTask> executedTasks;
    private boolean hasStepped;

    public StepTask(final Room room, final ExecutionController execution) {
        super(room, execution);
        this.executedTasks = new ArrayList<>();
    }

    @Override
    public void onTick(final float deltaTime) {
        if (!this.hasStepped) {
            this.hasStepped = true;
            final Action action = this.execution.step();
            // Metti tutti i task relativi nella lista dei task eseguiti
        }
    }

    private boolean areAllPendingTasksDone() {
        return this.executedTasks.stream().allMatch(task -> task.isDone());
    }

    @Override
    public boolean isDone() {
        return this.hasStepped && areAllPendingTasksDone();
    }

}
