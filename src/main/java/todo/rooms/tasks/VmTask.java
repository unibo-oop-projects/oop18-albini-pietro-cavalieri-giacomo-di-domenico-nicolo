package todo.rooms.tasks;

import java.util.ArrayList;
import java.util.List;

import todo.controller.ExecutionController;
import todo.entities.tasks.LoopableTask;
import todo.rooms.Room;
import todo.vm.Action;

public class VmTask extends AbstractRoomTask {
    private final List<LoopableTask> executedTasks;

    public VmTask(final Room room, final ExecutionController execution) {
        super(room, execution);
        this.executedTasks = new ArrayList<>();
    }

    @Override
    public void onTick(final float deltaTime) {
        // If the previous action has been completely renderized proceed on to the next
        // one
        if (areAllPendingTasksDone()) {
            final Action action = this.execution.step();
            // Metti tutti i task collegati
        }
    }

    private boolean areAllPendingTasksDone() {
        return this.executedTasks.stream().allMatch(task -> task.isDone());
    }

    @Override
    public boolean isDone() {
        return this.execution.hasFinished() && areAllPendingTasksDone();
    }

}
