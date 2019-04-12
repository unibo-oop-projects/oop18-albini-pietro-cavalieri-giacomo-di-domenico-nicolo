package todo.rooms.tasks;

import todo.controller.ExecutionController;
import todo.rooms.Room;

public class StepTask extends AbstractRoomTask {
    private boolean hasStepped;

    public StepTask(final Room room, final ExecutionController execution) {
        super(room, execution);
    }

    @Override
    public boolean isDone() {
        return this.hasStepped && areAllPendingTasksDone();
    }

    @Override
    public boolean canGo() {
        return !this.hasStepped;
    }
}
